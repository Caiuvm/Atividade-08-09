public class Main {

    public static void main(String[] args) {
        Gerente myGerente = new Gerente("Maria Joaquina", "Gerente",  4500, 50);
        Engenheiro myEngenheiro = new Engenheiro("Gaucho mineiro", "Engenheiro", 3000);
        Estagiario myEstagiario = new Estagiario("Rogerin Beira-Rio", "Estágiario", 1000, 20);

        myGerente.exibirInformacoes();
        myEngenheiro.exibirInformacoes();
        myEstagiario.exibirInformacoes();

    }
}