package exer3;

import java.util.Scanner;

public class Empresa {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Gerente g = new Gerente();
        Vendedor v = new Vendedor();

        System.out.print("Digite o nome: ");
        g.setNome(sc.nextLine());

        System.out.print("Digite o CPF: ");
        g.setCpf(sc.nextLine());

        System.out.print("Digite o salário: ");
        g.setSalario(sc.nextDouble());
        sc.nextLine();

        System.out.print("Digite o departamento: ");
        g.setDepartamento(sc.nextLine());

        g.exibirDetalhes();

        System.out.print("Digite o nome: ");
        v.setNome(sc.nextLine());

        System.out.print("Digite o CPF: ");
        v.setCpf(sc.nextLine());

        System.out.print("Digite o salário: ");
        v.setSalario(sc.nextDouble());
        sc.nextLine();

        System.out.print("Digite a comissao: ");
        v.setComissao(sc.nextDouble());
        sc.nextLine();

        v.exibirDetalhes();

    }
}
