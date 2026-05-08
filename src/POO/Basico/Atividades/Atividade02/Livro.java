package POO.Basico.Atividades.Atividade02;

public class Livro {

    private String titulo;
    private String autor;
    private int numeroPaginas;
    private int anoPublicacao;

    // Construtor
    public Livro(String titulo, String autor, int numeroPaginas, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.anoPublicacao = anoPublicacao;
    }

    public boolean ehLivroAntigo() {
        return (2026 - anoPublicacao) > 20;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("Ano de publicação: " + anoPublicacao);
        System.out.println("Livro antigo? " + ehLivroAntigo());
        System.out.println();
    }
}