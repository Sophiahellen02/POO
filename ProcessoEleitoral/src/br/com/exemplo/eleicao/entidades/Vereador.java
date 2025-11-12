package br.com.exemplo.eleicao.entidades;

import br.com.exemplo.eleicao.interfacs.Candidato;

public class Vereador extends Candidato {
    public Vereador(String nome, int numero, Partido partido) {
        super(nome, numero, partido);
    }

    @Override
    public void exibirDados() {
        System.out.printf("[Vereador] %d - %s - %s - %d votos%n", getNumero(), getNome(), getPartido(), getVotos());
    }
}
