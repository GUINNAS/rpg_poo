package com.jogo.rpg.model;

public class ResumoTurno {
    private int numeroTurno;
    private RegistroAcao acaoJogador;
    private RegistroAcao acaoInimigo;

    public ResumoTurno() {}

    public ResumoTurno(int numeroTurno, RegistroAcao acaoJogador, RegistroAcao acaoInimigo) {
        this.numeroTurno = numeroTurno;
        this.acaoJogador = acaoJogador;
        this.acaoInimigo = acaoInimigo;
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public void setNumeroTurno(int numeroTurno) {
        this.numeroTurno = numeroTurno;
    }

    public RegistroAcao getAcaoJogador() {
        return acaoJogador;
    }

    public void setAcaoJogador(RegistroAcao acaoJogador) {
        this.acaoJogador = acaoJogador;
    }

    public RegistroAcao getAcaoInimigo() {
        return acaoInimigo;
    }

    public void setAcaoInimigo(RegistroAcao acaoInimigo) {
        this.acaoInimigo = acaoInimigo;
    }
}
