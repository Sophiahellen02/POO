package br.com.exemplo.eleicao.sistema;

import br.com.exemplo.eleicao.entidades.*;
import br.com.exemplo.eleicao.interfacs.Candidato;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UrnaEletronica {
    private final List<Candidato> candidatos = new ArrayList<>();
    private final List<Voto> votos = new ArrayList<>();

    public void cadastrarCandidato(Candidato c) {
        if (c == null) return;
        if (numeroValido(c.getNumero())) return;
        candidatos.add(c);
    }

    public List<Candidato> getCandidatos() {
        return new ArrayList<>(candidatos);
    }

    public boolean numeroValido(int numero) {
        return candidatos.stream().anyMatch(c -> c.getNumero() == numero);
    }

    public boolean registrarVoto(Voto voto) {
        if (voto == null) return false;
        Optional<Candidato> opt = candidatos.stream()
                .filter(c -> c.getNumero() == voto.getNumeroCandidato())
                .findFirst();
        if (opt.isEmpty()) return false;
        opt.get().incrementarVoto();
        votos.add(voto);
        return true;
    }

    public void apurarResultados() {
        System.out.println("\n=== APURAÇÃO ===");
        if (candidatos.isEmpty()) {
            System.out.println("Nenhum candidato cadastrado.");
            return;
        }

        List<Candidato> prefeitos = candidatos.stream()
                .filter(c -> c instanceof Prefeito)
                .sorted(Comparator.comparingInt(Candidato::getVotos).reversed())
                .collect(Collectors.toList());

        List<Candidato> vereadores = candidatos.stream()
                .filter(c -> c instanceof Vereador)
                .sorted(Comparator.comparingInt(Candidato::getVotos).reversed())
                .collect(Collectors.toList());

        System.out.println("\n-- Prefeitos --");
        if (prefeitos.isEmpty()) {
            System.out.println("Nenhum candidato a prefeito.");
        } else {
            prefeitos.forEach(Candidato::exibirDados);
            Candidato vencedor = prefeitos.get(0);
            long empate = prefeitos.stream().filter(c -> c.getVotos() == vencedor.getVotos()).count();
            if (vencedor.getVotos() == 0) {
                System.out.println("Nenhum voto registrado para prefeito.");
            } else if (empate > 1) {
                System.out.println("Empate entre candidatos com " + vencedor.getVotos() + " votos.");
            } else {
                System.out.println("Vencedor(a) prefeito(a): " + vencedor.getNome() + " (" + vencedor.getPartido() + ")");
            }
        }

        System.out.println("\n-- Vereadores --");
        if (vereadores.isEmpty()) {
            System.out.println("Nenhum candidato a vereador.");
        } else {
            vereadores.forEach(Candidato::exibirDados);
            Candidato vencedor = vereadores.get(0);
            long empate = vereadores.stream().filter(c -> c.getVotos() == vencedor.getVotos()).count();
            if (vencedor.getVotos() == 0) {
                System.out.println("Nenhum voto registrado para vereador.");
            } else if (empate > 1) {
                System.out.println("Empate entre candidatos com " + vencedor.getVotos() + " votos.");
            } else {
                System.out.println("Vencedor(a) vereador(a): " + vencedor.getNome() + " (" + vencedor.getPartido() + ")");
            }
        }
    }

    // opcional: limpar urna
    public void reiniciar() {
        candidatos.clear();
        votos.clear();
    }
}
