package exer1;

public class Loja {
    static void main() {
        Eletronico e = new Eletronico(1, "Mouse", 90, 4);
        Livro l = new Livro(2, "Os Miseraveis", 50, "Victor Hugo");

        e.calcularGarantiaEstendida();
        e.exibirDetalhes();

        e.calcularGarantiaEstendida();
        l.exibirDetalhes();

    }
}
