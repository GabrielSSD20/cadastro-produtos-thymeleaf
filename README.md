# Cadastro de Produtos

Aplicação web para cadastrar, consultar, pesquisar e remover produtos. Desenvolvida com Java 17, Spring Boot, Thymeleaf, Spring Data JPA e banco H2.

## Funcionalidades

- Cadastro com nome, preço, categoria e estoque.
- Categorias fixas: Eletrônico, Vestuário, Alimento e Outros.
- Validação para impedir preço e estoque negativos.
- Listagem e total de produtos cadastrados.
- Busca por nome ou categoria.
- Remoção de produtos.
- Persistência em banco H2.
- Layout responsivo com CSS.

## Tecnologias

Java 17, Spring Boot 3, Spring Web, Thymeleaf, Spring Data JPA, H2 e Maven.

## Como executar

Tenha JDK 17 ou superior e Maven instalados. Na pasta do projeto, execute:

```bash
mvn spring-boot:run
```

Acesse `http://localhost:8080`. A página inicial redireciona para o cadastro. A listagem está em `http://localhost:8080/lista`.

O banco H2 fica salvo em arquivo na pasta `data`. O console pode ser acessado em `http://localhost:8080/h2-console`, usando JDBC URL `jdbc:h2:file:./data/produtos`, usuário `sa` e senha vazia.

## Estrutura

```text
src/main/java/com/example/cadastroprodutos/
├── CadastroProdutosApplication.java
├── controller/ProdutoController.java
├── model/Produto.java
├── repository/ProdutoRepository.java
└── service/ProdutoService.java

src/main/resources/
├── application.properties
├── static/css/style.css
└── templates/
    ├── cadastrar.html
    └── lista.html
```

## Como funciona a aplicação

O projeto usa MVC. O Model é a entidade `Produto`, que representa os dados. A View é formada pelos templates HTML com Thymeleaf. O Controller recebe as requisições HTTP e escolhe a página que será exibida. A camada Service concentra as regras e operações do sistema. O Repository faz o acesso ao banco H2 usando Spring Data JPA.

## Como o Thymeleaf recupera e envia dados ao backend

O Thymeleaf não acessa o banco diretamente. O backend Java consulta ou grava os dados e entrega ao template por meio do objeto `Model`.

### Cadastro

1. O navegador acessa `GET /cadastrar`.
2. O Controller cria um `Produto` vazio e o disponibiliza com `model.addAttribute("produto", new Produto())`.
3. No formulário, `th:object="${produto}"` vincula os campos ao objeto. Os atributos `th:field="*{nome}"`, `*{preco}`, `*{categoria}` e `*{estoque}` ligam cada campo à propriedade Java.
4. Ao enviar, `th:action="@{/cadastrar}"` direciona o formulário para `POST /cadastrar`.
5. O Spring preenche o objeto `Produto` com os valores recebidos. `@Valid` executa as validações. Se houver erro, o Controller retorna o formulário e as mensagens.
6. Se os dados forem válidos, o Controller chama `ProdutoService.salvar`. O Service chama `repository.save`, que grava o produto no H2.
7. O usuário é redirecionado para `/lista`.

### Listagem e busca

O navegador acessa `GET /lista`, podendo enviar o parâmetro `busca`. O Controller chama `produtoService.buscar`. O Service usa `findAll()` quando a busca está vazia ou a consulta do Repository quando há um termo. O Controller disponibiliza a lista e o total no Model. No template, `th:each` percorre os produtos e `th:text` exibe os valores na tabela.

### Remoção

O link Remover chama `/remover/{id}`. O Controller recebe o identificador, chama o Service e o Repository remove o registro do banco. Depois, a aplicação retorna à listagem.

## Rotas

| Método | Rota | Finalidade |
|---|---|---|
| GET | `/` | Redireciona para o cadastro |
| GET | `/cadastrar` | Exibe o formulário |
| POST | `/cadastrar` | Valida e salva o produto |
| GET | `/lista` | Lista e pesquisa produtos |
| GET | `/remover/{id}` | Remove um produto |

## Exercícios implementados

| Item | Implementação |
|---|---|
| 10 | Atributo adicional `estoque` |
| 11 | CSS nas páginas |
| 12 | Total de produtos na listagem |
| 13 | Select com as quatro categorias |
| 14 | Validação para impedir preço negativo |
| 15 | Botão para remover produtos |
| 16 | Camada `ProdutoService` separada do Controller |
| 17 | Busca por nome ou categoria |
| 18 | Banco H2 com Spring Data JPA no lugar da lista em memória |

Os dados permanecem salvos no banco H2 mesmo depois de reiniciar a aplicação.
