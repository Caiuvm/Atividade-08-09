public class Funcionario {
    String nome;
    String cargo;
    double salario;

    public Funcionario (String nome, String cargo, double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Sálario: R$" + salario);

    }
}