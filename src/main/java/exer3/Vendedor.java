package exer3;

public class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor() {
    }

    public Vendedor(double comissao) {
        this.comissao = comissao;
    }

    public Vendedor(String nome, String cpf, double salario, double comissao) {
        super(nome, cpf, salario);
        this.comissao = comissao;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    public double calcularSalarioComComissao() {
        return salario + ((comissao / 100) * salario);
    }

    public void exibirDetalhes() {
        System.out.println("\n========== FUNCIONARIO ==========");
        System.out.printf("Nome: %s\nCpf: %s\nSalario: %f\nComissao: %f\nSalario com comissao: %f",
                nome, cpf, salario, comissao, calcularSalarioComComissao());
    }

}
