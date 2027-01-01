# 📚 Biblioteca

Sistema de gerenciamento de biblioteca em Java, executado pelo console. Permite cadastrar livros, controlar empréstimos e devoluções e acompanhar o acervo.

## Funcionalidades

- Cadastrar livros (título, autor e ano de publicação)
- Listar todos os livros
- Consultar a disponibilidade de um livro
- Emprestar e devolver livros
- Remover livros
- Exibir relatório com o total de livros, disponíveis e emprestados

Antes de consultar, emprestar, devolver ou remover, o sistema lista os livros cadastrados para facilitar a escolha do ID. Se o acervo estiver vazio, exibe um aviso e volta ao menu.

## Regras de negócio

- Cada livro recebe um ID sequencial gerado automaticamente.
- Título e autor não podem ser vazios.
- O ano de publicação deve ser maior que 0 e não pode ser posterior ao ano atual.
- Opções do menu, ano e ID aceitam apenas números inteiros maiores que zero.
- Um livro já emprestado não pode ser emprestado novamente.
- Só é possível devolver um livro que esteja emprestado.
- Um livro emprestado não pode ser removido.

## Tecnologias e conceitos

- Java
- Programação orientada a objetos (classes e encapsulamento)
- Coleções (`ArrayList` e `List`)
- Validação de entradas e tratamento de exceções
- API `java.time` para obter o ano atual

## Estrutura do projeto

```
src/Biblioteca/
├── Aplicacao.java    # Menu e interação com o usuário
├── Biblioteca.java   # Gerenciamento do acervo
└── Livro.java        # Dados e regras de um livro
```

## Menu

```
1 - Cadastrar livros
2 - Listar todos os livros
3 - Consultar disponibilidade de um livro
4 - Emprestar livro
5 - Devolver livro
6 - Remover livro
7 - Exibir relatório da biblioteca
8 - Sair
```

## Limitações e próximos passos

- Os dados ficam apenas em memória e são perdidos ao encerrar o programa.
- Adicionar testes automatizados.
