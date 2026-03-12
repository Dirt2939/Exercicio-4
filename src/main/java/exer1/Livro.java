package exer1;

public class Livro extends Produto {
    private String autor;

    public Livro() {
    }

    public Livro(String autor) {
        this.autor = autor;
    }

    public Livro(int codigo, String nome, double precoUnitario, String autor) {
        super(codigo, nome, precoUnitario);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void exibirAutor() {
        System.out.println("Autor: "+autor);
    }

    public void exibirDetalhes() {
        System.out.println("\n========== PRODUTO ==========");
        System.out.printf("ID: %d\nNome: %s\nPreco unitario: %f\nAutor: %s\n\n",
                codigo, nome, precoUnitario, autor);
    }

}
