public class Veiculo {
    String marca;
    String modelo;
    int ano;

    public Veiculo (String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void acelerar() {
        System.out.println("O Veiculo está acelerando");
    }

    public void frear() {
        System.out.println("O Veiculo está freando");
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }
}
