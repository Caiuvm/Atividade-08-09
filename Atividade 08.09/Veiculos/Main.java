public class Main {
    public static void main(String[] args) {
        Carro myCarro = new Carro("Mitsubish", "Lancer GT", 4, 2015);
        Moto myMoto = new Moto("Honda", "CB300", 2013, 300);
        Caminhao myCaminhao = new Caminhao("Iveco", "Vertis", 2013, 5.880);

        System.out.println("Informações do Carro");
        myCarro.exibirInformacoes();
        myCarro.acelerar();
        myCarro.frear();

        System.out.println("Informações da Moto");
        myMoto.exibirInformacoes();
        myMoto.acelerar();
        myMoto.frear();
        
        System.out.println("Informações do Caminhão");
        myCaminhao.exibirInformacoes();
        myCaminhao.acelerar();
        myCaminhao.frear();        
    }
}