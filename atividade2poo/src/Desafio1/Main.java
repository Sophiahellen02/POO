package Desafio1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Forma> formas = new ArrayList<>();

        formas.add(new Retangulo(5, 3));
        formas.add(new Circulo(4));

        for (Forma f : formas) {
            f.exibirNome();
            System.out.printf("Área: %.2f%n", f.calcularArea());
            System.out.printf("Perímetro: %.2f%n", f.calcularPerimetro());
            System.out.println("-----------------------");
        }
    }
}
