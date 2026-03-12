package exer2;

import java.util.Scanner;

public class Concessionaria {
    static void main() {
        Carro c = new Carro();
        Moto m = new Moto();
        Scanner sc = new Scanner(System.in);

        System.out.println("Marca do carro: ");
        c.setMarca(sc.nextLine());

        System.out.println("Modelo do carro: ");
        c.setModelo(sc.nextLine());

        System.out.println("Ano do carro: ");
        c.setAno(sc.nextInt());
        sc.nextLine();

        System.out.println("Preco do carro: ");
        c.setPreco(sc.nextDouble());
        sc.nextLine();

        System.out.println("Numero de portas: ");
        c.setPortas(sc.nextInt());
        sc.nextLine();

        c.exibirDetalhes();

        System.out.println("Marca da moto: ");
        m.setMarca(sc.nextLine());

        System.out.println("Modelo da moto: ");
        m.setModelo(sc.nextLine());

        System.out.println("Ano da moto: ");
        m.setAno(sc.nextInt());
        sc.nextLine();

        System.out.println("Preco da moto: ");
        m.setPreco(sc.nextDouble());
        sc.nextLine();

        System.out.println("Cilindradas da moto: ");
        m.setCilindradas(sc.nextInt());
        sc.nextLine();

        m.exibirDetalhes();
    }
}
