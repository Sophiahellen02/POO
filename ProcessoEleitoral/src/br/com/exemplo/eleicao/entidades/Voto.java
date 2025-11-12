package br.com.exemplo.eleicao.entidades;

public class Voto {
    private final Eleitor eleitor;
    private final int numeroCandidato;

    public Voto(Eleitor eleitor, int numeroCandidato) {
        this.eleitor = eleitor;
        this.numeroCandidato = numeroCandidato;
    }

    public Eleitor getEleitor() {
        return eleitor;
    }

    public int getNumeroCandidato() {
        return numeroCandidato;
    }

    @Override
    public String toString() {
        return eleitor + " -> " + numeroCandidato;
    }
}
