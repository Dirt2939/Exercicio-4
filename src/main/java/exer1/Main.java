package exer1;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Produto p = new Produto();
        Eletronico e = new Eletronico();
        Livro l = new Livro();
        Scanner sc = new Scanner(System.in);

        p.setCodigo(1);
        System.out.println("Nome do produto: ");
        p.setNome(sc.nextLine());

        System.out.println("Preco do produto: ");
        p.setPrecoUnitario(sc.nextDouble());
        sc.nextLine();

        p.setPrecoUnitario(p.descontarBlackFriday(p.getPrecoUnitario()));
        p.exibirDetalhes();

        l.setCodigo(2);
        System.out.println("Nome do livro: ");
        l.setNome(sc.nextLine());

        System.out.println("Preco do livro: ");
        l.setPrecoUnitario(sc.nextDouble());
        sc.nextLine();

        System.out.println("Nome do autor: ");
        l.setAutor(sc.nextLine());

        l.exibirDetalhes();
        l.exibirAutor();

        System.out.println("Nome do eletronico: ");
        e.setNome(sc.nextLine());

        System.out.println("Preco do eletronico");
        e.setPrecoUnitario(sc.nextDouble());
        sc.nextLine();

        System.out.println("Garantia em meses: ");
        e.setGarantiaMeses(sc.nextInt());
        sc.nextLine();

        e.exibirDetalhes();
        e.calcularGarantiaEstendida();

    }
}
