package Desafio3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Animal> animais = new ArrayList<>();

        animais.add(new Cachorro("Rex"));
        animais.add(new Pomba("Pombinha"));
        animais.add(new Pato("Donald"));

        for (Animal a : animais) {
            a.comer();
            a.fazerSom();

            if (a instanceof Voador) {
                ((Voador) a).voar();
            }

            if (a instanceof Nadador) {
                ((Nadador) a).nadar();
            }

            System.out.println("-----------------------");
        }
    }
}
