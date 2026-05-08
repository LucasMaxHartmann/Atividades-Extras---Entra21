package POO.Basico.Atividades.Atividade04;

public class Carro {

    private String marca;
    private String modelo;
    private int ano;
    private double velocidadeMaxima;

    // Construtor
    public Carro(String marca, String modelo, int ano, double velocidadeMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public int calcularIdadeCarro() {
        return 2026 - ano;
    }

    public void exibirDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Velocidade máxima: " + velocidadeMaxima);
        System.out.println("Idade do carro: " + calcularIdadeCarro() + " anos");
        System.out.println();
    }
}