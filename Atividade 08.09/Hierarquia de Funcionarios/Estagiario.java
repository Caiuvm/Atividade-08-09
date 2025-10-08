public class Estagiario extends Funcionario {
    public int desconto;

    public Estagiario(String nome, String cargo, double salario, int desconto) {
        super(nome, cargo, salario);
       this.desconto = desconto;
    }
    @Override

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Sálario: R$" + (salario - desconto));
    }
    
}
