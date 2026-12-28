package Biblioteca;
//Aplicacao- contato com o usuário (scanner, while)
import java.util.Scanner;


public class Aplicacao {
    private static Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca = new Biblioteca();// conexão com a aplicação




    public static void cadastrarLivros(){
        System.out.println("Digite o título do livro: ");
        String nomeLivro = scanner.nextLine();


        System.out.println("Digite o nome do autor do livro: ");
        String autorLivro = scanner.nextLine();


        System.out.println("Digite o ano de publicação do livro: ");
        int anoLivro =scanner.nextInt();
        scanner.nextLine();
        biblioteca.cadastrar(nomeLivro, autorLivro, anoLivro);
        System.out.println("Livro cadastrado com sucesso!");


    }


    public static void main(String[] args) {
        int opcao = 0;
        while (opcao != 9){
            System.out.println("1 - Cadastrar livros:");
            System.out.println("2 - Listar todos os livros");
            System.out.println("3 - Buscar livro por ID");
            System.out.println("4 - Consultar disponibilidade de um livro");
            System.out.println("5 - Emprestar livro");
            System.out.println("6 - Devolver livro");
            System.out.println("7 - Remover livro");
            System.out.println("8 -  Exibir relatório da biblioteca ");
            System.out.println("9 - Sair");


            System.out.println("digite a opção desejada: ");
            opcao = scanner.nextInt();
            scanner.nextLine();


            switch (opcao){
                case 1: {
                    cadastrarLivros();
                    break;
                }
                case 2:{
                    if (biblioteca.listarLivros().isEmpty()){
                        System.out.println("a lista está vazia. ");
                        return;
                    }else {
                        for (Livro livro : biblioteca.listarLivros()){
                            System.out.println(livro);
                        }
                    }
                    break;
                }
                case 3:{
                    System.out.println("digite o ID do livro que deseja buscar: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Livro livroEncontrado = biblioteca.buscarId(id);
                    if (livroEncontrado == null){
                        System.out.println("livro com o ID: "+ id + " não encontrado.");
                    }else {
                        System.out.println(livroEncontrado);
                    }
                    break;
                }
                case 4:{
                    System.out.println("digite o ID do livro que deseja: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    biblioteca.consultarDisponibilidade(id);


                    break;
                }
                case 5:{
                    System.out.println("digite o ID do livro que deseja: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    biblioteca.emprestarLivro(id);
                    break;
                }
                case 6:{
                    System.out.println("digite o ID do livro que deseja: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    biblioteca.devolverLivro(id);
                    break;
                }
                case 7:{
                    System.out.println("digite o ID do livro que deseja: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    biblioteca.removerLivro(id);
                    break;
                }
                case 8:{
                    biblioteca.gerarRelatorio();
                    break;
                }
                case 9: {
                    System.out.println("Programa encerrado");
                    break;
                }
                default:
                    System.out.println("Opção inválida. ");






            }




        }


    }


}
