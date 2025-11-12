package br.com.exemplo.eleicao.entidades;

import br.com.exemplo.eleicao.interfacs.Candidato;

public class Prefeito extends Candidato {
    public Prefeito(String nome, int numero, Partido partido) {
        super(nome, numero, partido);
    }

    @Override
    public void exibirDados() {
        System.out.printf("[Prefeito] %d - %s - %s - %d votos%n", getNumero(), getNome(), getPartido(), getVotos());
    }
}
