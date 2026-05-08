package POO.Basico.Atividades.Atividade03;

public class Cachorro {

    private String nome;
    private String raca;
    private int idade;
    private double peso;

    // Construtor
    public Cachorro(String nome, String raca, int idade, double peso) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
        this.peso = peso;
    }

    public String classificarTamanho() {

        if (peso < 15) {
            return "Pequeno";
        } else if (peso <= 30) {
            return "Médio";
        } else {
            return "Grande";
        }
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
        System.out.println("Tamanho: " + classificarTamanho());
        System.out.println();
    }
}