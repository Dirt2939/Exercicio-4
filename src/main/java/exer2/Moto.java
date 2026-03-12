package exer2;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto() {
    }

    public Moto(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public Moto(String marca, String modelo, int ano, double preco, int cilindradas) {
        super(marca, modelo, ano, preco);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public void exibirCilindradas() {
        System.out.println("Cilindradas: "+cilindradas);
    }

    public void exibirDetalhes() {
        System.out.println("\n\n========== VEICULO ==========");
        System.out.printf("Marca: %s\nModelo: %s\nAno: %d\nPreco: %f\n\n",
                marca, modelo, ano, preco);
        exibirCilindradas();
    }

}
