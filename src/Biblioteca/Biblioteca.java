package Biblioteca;
//Biblioteca- estoque os livros
import java.util.ArrayList;
import java.util.List;


public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();


    public void cadastrar(String titulo, String autor, int ano){
        Livro novolivro = new Livro(
                titulo,
                autor,
                ano);
        livros.add(novolivro);
    }
    public List<Livro> listarLivros(){
        return List.copyOf(livros);
    }
    public Livro buscarId(int id){
        for (Livro livro : livros){
            if (livro.getId() == id){
                return livro;
            }
        }
        return null;
    }


    public void consultarDisponibilidade(int id) {
        Livro livro = buscarId(id);
        if (livro == null){
            System.out.println("livro nao foi encontrado.");
        }else {
            System.out.println(livro);
        }
    }
    public void emprestarLivro(int id){
        Livro livro = buscarId(id);
        if (livro == null){
            System.out.println("Livro com ID " + id + " não encontrado.");
        }else if (!livro.isDisponivel()) {
            System.out.println("esse livro já está emprestado. ");
        }else {
            livro.emprestar();
            System.out.println("livro: " + livro.getTitulo() + " emprestado com sucesso. ");


        }
    }
    public void devolverLivro(int id) {
        Livro livro = buscarId(id);
        if (livro == null) {
            System.out.println("Livro com ID " + id + " não encontrado.");
        } else if (livro.isDisponivel()) {
            System.out.println("livro já está disponível e não precisa ser devolvido");
        }else {
            livro.devolver();
            System.out.println("Livro devolvido com sucesso!");
        }
    }
    public void removerLivro(int id){
        Livro livro = buscarId(id);
        if (livro == null){
            System.out.println("Livro com ID " + id + " não encontrado.");
        }else if (!livro.isDisponivel()) {
            System.out.println("Não é possível remover: este livro está emprestado.");
        }else {
            livros.remove(livro);
            System.out.println("Livro removido com sucesso!");
        }


    }
    public void gerarRelatorio() {
        int disponiveis = 0;
        int emprestados = 0;


        for (Livro livro : livros) {
            if (livro.isDisponivel()){
                disponiveis++;
            }else {
                emprestados++;
            }
        }
        System.out.println("Total de livros: "+ livros.size() + " total de livros disponíveis: " + disponiveis + " | livros emprestados:"+emprestados );
    }


}
