package exer1;

public class Produto {
    protected int codigo;
    protected String nome;
    protected double precoUnitario;

    public Produto() {
    }

    public Produto(int codigo, String nome, double precoUnitario) {
        this.codigo = codigo;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public double descontarBlackFriday(double preco) {
        return preco - ((20 / 100) * preco);
    }

    public void exibirDetalhes() {
        System.out.println("\n========== PRODUTO ==========");
        System.out.printf("ID: %d\nNome: %s\nPreco unitario: %f\n\n",
                codigo, nome, precoUnitario);
    }

}
