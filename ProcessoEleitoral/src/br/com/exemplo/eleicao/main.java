package br.com.exemplo.eleicao;

import br.com.exemplo.eleicao.entidades.*;
import br.com.exemplo.eleicao.interfacs.Candidato;
import br.com.exemplo.eleicao.sistema.UrnaEletronica;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
  
        UrnaEletronica urna = new UrnaEletronica();


        Partido partidoA = new Partido("Partido Vermelho", "PV");
        Partido partidoB = new Partido("Partido Amarelo", "PA");

        Prefeito prefeito1 = new Prefeito("Ana Caroline", 10, partidoA);
        Prefeito prefeito2 = new Prefeito("Lucas Lopes", 32, partidoB);

        Vereador vereador1 = new Vereador("Marcos Silva", 11, partidoA);
        Vereador vereador2 = new Vereador("Murilo Rodrigues", 21, partidoB);

        urna.cadastrarCandidato(prefeito1);
        urna.cadastrarCandidato(prefeito2);
        urna.cadastrarCandidato(vereador1);
        urna.cadastrarCandidato(vereador2);

        int opcao = -1;
        try (Scanner sc = new Scanner(System.in)) {
            do {
                System.out.println("\n===== URNA ELETRÔNICA =====");
                System.out.println("1 - Votar");
                System.out.println("2 - Apurar votos");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                try {
                    opcao = Integer.parseInt(line);
                } catch (NumberFormatException ex) {
                    System.out.println("Entrada inválida. Digite um número.");
                    continue;
                }

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o nome do eleitor: ");
                        String nomeEleitor = sc.nextLine().trim();
                        if (nomeEleitor.isEmpty()) {
                            System.out.println("Nome inválido.");
                            break;
                        }
                        Eleitor eleitor = new Eleitor(nomeEleitor);

                        System.out.println("\n--- Candidatos ---");
                        for (Candidato c : urna.getCandidatos()) {
                            c.exibirDados();
                        }

                        System.out.print("\nDigite o número do candidato: ");
                        String numStr = sc.nextLine().trim();
                        int numero;
                        try {
                            numero = Integer.parseInt(numStr);
                        } catch (NumberFormatException ex) {
                            System.out.println("Número inválido.");
                            break;
                        }

                        if (!urna.numeroValido(numero)) {
                            System.out.println("Candidato não encontrado.");
                            break;
                        }

                        boolean ok = urna.registrarVoto(new Voto(eleitor, numero));
                        if (ok) {
                            System.out.println("Voto registrado com sucesso!\n");
                        } else {
                            System.out.println("Falha ao registrar voto.\n");
                        }
                        break;

                    case 2:
                        urna.apurarResultados();
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } while (opcao != 0);
        }
    }
}
