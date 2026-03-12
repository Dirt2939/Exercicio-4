package exer2;

public class Carro extends Veiculo {
    private int portas;

    public Carro() {
    }

    public Carro(int portas) {
        this.portas = portas;
    }

    public Carro(String marca, String modelo, int ano, double preco, int portas) {
        super(marca, modelo, ano, preco);
        this.portas = portas;
    }

    public int getPortas() {
        return portas;
    }

    public void setPortas(int portas) {
        this.portas = portas;
    }

    public double calcularSeguro() {
        return (preco * 5) / 100;
    }

    public void exibirDetalhes() {
        System.out.println("\n\n========== VEICULO ==========");
        System.out.printf("Marca: %s\nModelo: %s\nAno: %d\nPreco: %f" +
                        "\nNumero de portas: %d\nValor seguro: %f\n\n",
                marca, modelo, ano, preco, portas, calcularSeguro());
    }

}
