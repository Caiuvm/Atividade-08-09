public class Gerente extends Funcionario {
    public int bonus;

    public Gerente(String nome, String cargo , double salario, int bonus) {
        super(nome, cargo, salario);
        this.bonus = bonus;
    }
    @Override

    public void exibirInformacoes(){
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Sálario: R$ " + (salario + bonus));
    }
}
