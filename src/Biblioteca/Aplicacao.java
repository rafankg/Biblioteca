package Biblioteca;
//Aplicacao- contato com o usuário (scanner, while)
import java.util.Scanner;
import java.util.List;
import java.util.InputMismatchException;


public class Aplicacao {
    private static Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca = new Biblioteca();// conexão com a aplicação

    public static int lerInt(Scanner scanner, String mensagem){
        while (true ){
            try {
                System.out.print(mensagem);
                int n1 = scanner.nextInt();
                scanner.nextLine();
                return n1;
            } catch (InputMismatchException e){
                System.out.println("Digite um número válido. ");
                scanner.nextLine();
            }
        }
    }
    public static int intPositivo (Scanner scanner, String mensagem){
        int entrada = lerInt(scanner, mensagem);
        while (entrada <= 0){
            System.out.println("O valor digitado precisa ser maior que zero. Tente novamente. ");
            entrada = lerInt(scanner,mensagem);




        } return entrada;
    }
    public static List<Livro> listarLivro(){
        if (biblioteca.listarLivros().isEmpty()){
            System.out.println("Não há livros cadastrados.");
            return null;
        } else {
            for (Livro livro : biblioteca.listarLivros()) {
                System.out.println(livro);
            }
            return biblioteca.listarLivros();
        }
    }

    public static void cadastrarLivros(){
        System.out.print("Digite o título do livro: ");
        String nomeLivro = scanner.nextLine();
        while (nomeLivro.isBlank()){
            System.out.println("O nome do livro não pode ser vazio.");
            System.out.print("Digite o título do livro: ");
            nomeLivro = scanner.nextLine();
        }


        System.out.print("Digite o nome do autor do livro: ");
        String autorLivro = scanner.nextLine();
        while (autorLivro.isBlank()){
            System.out.println("O nome do autor não pode ser vazio.");
            System.out.print("Digite o nome do autor do livro: ");
            autorLivro = scanner.nextLine();
        }

        int anoLivro =intPositivo(scanner, "Digite o ano de publicação do livro: ");
        try {
            biblioteca.cadastrar(nomeLivro, autorLivro, anoLivro);
            System.out.println("Livro cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


    }


    public static void main(String[] args) {
        int opcao = 0;
        while (opcao != 8){
            System.out.println("1 - Cadastrar livros:");
            System.out.println("2 - Listar todos os livros");
            System.out.println("3 - Consultar disponibilidade de um livro");
            System.out.println("4 - Emprestar livro");
            System.out.println("5 - Devolver livro");
            System.out.println("6 - Remover livro");
            System.out.println("7 - Exibir relatório da biblioteca ");
            System.out.println("8 - Sair");


            opcao = intPositivo(scanner, "digite a opção desejada: ");


            switch (opcao){
                case 1: {
                    cadastrarLivros();
                    break;
                }
                case 2:{
                    listarLivro();
                    break;
                }

                case 3:{
                    if (listarLivro() == null){
                        break;
                    }
                    int id = intPositivo(scanner,"digite o ID do livro que deseja consultar: " );
                    biblioteca.consultarDisponibilidade(id);
                    break;
                }
                case 4:{
                    if (listarLivro() == null){
                        break;
                    }
                    int id = intPositivo(scanner,"digite o ID do livro que deseja emprestar: " );
                    biblioteca.emprestarLivro(id);
                    break;
                }
                case 5:{
                    if (listarLivro() == null){
                        break;
                    }
                    int id = intPositivo(scanner,"digite o ID do livro que deseja devolver: " );
                    biblioteca.devolverLivro(id);
                    break;
                }
                case 6:{
                    if (listarLivro() == null){
                        break;
                    }
                    int id = intPositivo(scanner,"digite o ID do livro que deseja remover: " );
                    biblioteca.removerLivro(id);
                    break;
                }
                case 7:{
                    biblioteca.gerarRelatorio();
                    break;
                }
                case 8: {
                    System.out.println("Programa encerrado");
                    break;
                }
                default:
                    System.out.println("Opção inválida. ");






            }




        }


    }


}
