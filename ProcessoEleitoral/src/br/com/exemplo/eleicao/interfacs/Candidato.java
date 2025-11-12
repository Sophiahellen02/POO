package br.com.exemplo.eleicao.interfacs;

import br.com.exemplo.eleicao.entidades.Partido;

public abstract class Candidato {
    private final String nome;
    private final int numero;
    private final Partido partido;
    private int votos;

    protected Candidato(String nome, int numero, Partido partido) {
        this.nome = nome != null ? nome : "";
        this.numero = numero;
        this.partido = partido;
        this.votos = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }

    public Partido getPartido() {
        return partido;
    }

    public int getVotos() {
        return votos;
    }

    public void incrementarVoto() {
        votos++;
    }

    public void exibirDados() {
        System.out.printf("%d - %s - %s - %d votos%n", numero, nome, partido, votos);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Candidato)) return false;
        Candidato c = (Candidato) o;
        return numero == c.numero;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(numero);
    }
}