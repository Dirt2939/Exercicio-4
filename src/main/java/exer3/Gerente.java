package exer3;

public class Gerente extends Funcionario {
    private String departamento;

    public Gerente() {
    }

    public Gerente(String departamento, String nome, String cpf, double salario) {
        super(nome, cpf, salario);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double calcularBonus() {
        return (salario * 10) / 100;
    }

    public void exibirDetalhes() {
        System.out.println("\n========== FUNCIONARIO ==========");
        System.out.printf("Nome: %s\nCpf: %s\nSalario: %f\nDepartamento: %s\nBonus: %f\n\n",
                nome, cpf, salario, departamento, calcularBonus());
    }

}
