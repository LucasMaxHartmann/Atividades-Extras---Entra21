package POO.Basico.Atividades.Atividade01;

public class Pessoa {

    private String nome;
    private int idade;

    // Construtor
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Método
    public boolean ehMaiorDeIdade() {
        return idade >= 18;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Maior de idade? " + ehMaiorDeIdade());
        System.out.println();
    }
}