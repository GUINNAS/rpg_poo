package com.jogo.rpg.model;

import java.util.ArrayList;
import java.util.List;

public class EstadoJogo {
    private EstadoJogador jogador;
    private EstadoJogador inimigo;
    private List<ResumoTurno> historico = new ArrayList<>();
    private int numeroTurno = 0;
    private boolean finalizado = false;
    private String vencedor; // "jogador" or "inimigo"

    public EstadoJogo() {}

    public EstadoJogador getJogador() {
        return jogador;
    }

    public void setJogador(EstadoJogador jogador) {
        this.jogador = jogador;
    }

    public EstadoJogador getInimigo() {
        return inimigo;
    }

    public void setInimigo(EstadoJogador inimigo) {
        this.inimigo = inimigo;
    }

    public List<ResumoTurno> getHistorico() {
        return historico;
    }

    public void setHistorico(List<ResumoTurno> historico) {
        this.historico = historico;
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public void setNumeroTurno(int numeroTurno) {
        this.numeroTurno = numeroTurno;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }

    public String getVencedor() {
        return vencedor;
    }

    public void setVencedor(String vencedor) {
        this.vencedor = vencedor;
    }
}
