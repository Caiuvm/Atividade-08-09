public class Moto extends Veiculo {
    int cilindradas;

    public Moto(String marca, String modelo, int ano, int cilindradas) {
    super(marca, modelo, ano);        
    this.cilindradas = cilindradas;
    }

    @Override
    public void acelerar() {
        System.out.println("Acelerando");
    }

    public void frear() {
    System.out.println("O Freio está ruim ...");
}

    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cilindradas: " + cilindradas);
    }
}
