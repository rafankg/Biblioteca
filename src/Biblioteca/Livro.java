package Biblioteca;
//Livro - dados e regras de um produto
public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;
    private final int id;
    private static int contadorId = 1;


    public Livro(String titulo, String autor, int ano){
        if (titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException("O título do livro não pode ser vazio. ");
        }
        if (autor == null || autor.isBlank()){
            throw new IllegalArgumentException("O nome do autor não pode ser vazio. ");
        }
        if (ano > java.time.Year.now().getValue()){
            throw new IllegalArgumentException("o ano de publicação não pode ser maior que o atual. ");
        } else if (ano <= 0) {
            throw new IllegalArgumentException("o ano de publicação não pode ser menor ou igual a 0. ");
        }


        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = true;
        this.id = contadorId++;
    }
    public String toString() {
        String situacao;
        if (this.disponivel == false){
            situacao = "Emprestado";
        }else {
            situacao = "Disponível";
        }
        return " ID: "+ this.id + " | Título: " + this.titulo + " | Autor: " + this.autor + "| Ano: " + this.ano + " | Disponível: "+ situacao;
    }


    public void emprestar(){
        this.disponivel = false;
    }
    public void devolver(){
        this.disponivel= true;
    }


    public int getId(){
        return this.id;
    }
    public String getTitulo(){
        return this.titulo;
    }
    public String getAutor(){
        return this.autor;
    }
    public int getAno(){
        return this.ano;
    }
    public boolean isDisponivel(){
        return this.disponivel;
    }


}
