package com.example.cadastroprodutos.controller;

import com.example.cadastroprodutos.model.Produto;
import com.example.cadastroprodutos.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class ProdutoController {
    private static final List<String> CATEGORIAS = List.of("Eletrônico", "Vestuário", "Alimento", "Outros");
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/cadastrar";
    }

    @GetMapping("/cadastrar")
    public String exibirFormulario(Model model) {
        if (!model.containsAttribute("produto")) model.addAttribute("produto", new Produto());
        model.addAttribute("categorias", CATEGORIAS);
        return "cadastrar";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(@Valid @ModelAttribute("produto") Produto produto, BindingResult resultado, Model model, RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            model.addAttribute("categorias", CATEGORIAS);
            return "cadastrar";
        }
        produtoService.salvar(produto);
        redirect.addFlashAttribute("mensagem", "Produto cadastrado com sucesso.");
        return "redirect:/lista";
    }

    @GetMapping("/lista")
    public String listar(@RequestParam(required = false) String busca, Model model) {
        model.addAttribute("produtos", produtoService.buscar(busca));
        model.addAttribute("totalProdutos", produtoService.contar());
        model.addAttribute("busca", busca == null ? "" : busca);
        return "lista";
    }

    @GetMapping("/remover/{id}")
    public String remover(@PathVariable Long id, RedirectAttributes redirect) {
        produtoService.remover(id);
        redirect.addFlashAttribute("mensagem", "Produto removido com sucesso.");
        return "redirect:/lista";
    }
}
