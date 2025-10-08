public class Carro extends Veiculo {
    int numeroDePortas;

    public Carro (String marca, String modelo, int numeroDePortas, int ano){
    super(marca, modelo, ano);
    this.numeroDePortas = numeroDePortas;
}

@Override

public void acelerar() {
    System.out.println("O Carro está acelerando muito rapido");
}

public void frear() {
    System.out.println("O Freio está falhando ...");
}

public void exibirInformacoes() {
    super.exibirInformacoes();
    System.out.println("Número de portas: " + numeroDePortas);
}

}