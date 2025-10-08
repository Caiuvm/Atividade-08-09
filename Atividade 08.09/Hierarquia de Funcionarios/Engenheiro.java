public class Engenheiro extends Funcionario {
    public Engenheiro(String nome, String cargo, double salario){
        super(nome, cargo, salario);
    }

    @Override

    public void exibirInformacoes(){
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Sálario: R$" + salario);
    }
}
