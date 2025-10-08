import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> animais = new ArrayList<>();
        
        animais.add(new Cachorro("Mel", 2));
        animais.add(new Gato("Snow", 5));
        animais.add(new Papagaio("Chico", 1));

        for (Animal animal : animais) {
            animal.exibirInformacoes();
            animal.fazerSom();
            System.out.println();
        }
    }

}