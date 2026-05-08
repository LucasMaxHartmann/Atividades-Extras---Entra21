package POO.Basico.Atividades.Atividade02;

public class Main {
    public static void main(String[] args) {

        Livro l1 = new Livro("Java Básico", "Autor A", 250, 1999);
        Livro l2 = new Livro("POO Moderna", "Autor B", 400, 2018);

        l1.exibirInformacoes();
        l2.exibirInformacoes();
    }
}
