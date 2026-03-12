package exer1;

public class Eletronico extends Produto {
    private int garantiaMeses;

    public Eletronico() {
    }

    public Eletronico(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    public Eletronico(int codigo, String nome, double precoUnitario, int garantiaMeses) {
        super(codigo, nome, precoUnitario);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    public void calcularGarantiaEstendida() {
        System.out.println("Garantia estendida: "+garantiaMeses + 12);
    }

    public void exibirDetalhes() {
        System.out.println("\n========== PRODUTO ==========");
        System.out.printf("ID: %d\nNome: %s\nPreco unitario: %f\nGrantia (em meses): %d\n\n",
                codigo, nome, precoUnitario, garantiaMeses);
    }

}
