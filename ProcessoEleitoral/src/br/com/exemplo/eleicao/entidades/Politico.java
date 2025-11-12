package br.com.exemplo.eleicao.entidades;

import br.com.exemplo.eleicao.interfacs.Candidato;

public abstract class Politico extends Candidato {
    protected String nome;
    protected int numero;
    protected Partido partido;
    protected int votos;

    public Politico(String nome, int numero, Partido partido) {
        super(nome, numero, partido);
    }

    public int getNumero() {
        return numero;
    }

    public void receberVoto() {
        votos++;
    }

    public int getTotalVotos() {
        return votos;
    }

    public String getNome() {
        return nome;
    }

    public Partido getPartido() {
        return partido;
    }

    public abstract void exibirDados();
}