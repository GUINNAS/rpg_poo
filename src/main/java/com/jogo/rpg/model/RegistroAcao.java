package com.jogo.rpg.model;

public class RegistroAcao {
    private String ator; // "jogador" or "inimigo"
    private Acao acao;
    private boolean sucesso;
    private int quantidade; // dano ou cura
    private int vidaRestante;

    public RegistroAcao() {}

    public RegistroAcao(String ator, Acao acao, boolean sucesso, int quantidade, int vidaRestante) {
        this.ator = ator;
        this.acao = acao;
        this.sucesso = sucesso;
        this.quantidade = quantidade;
        this.vidaRestante = vidaRestante;
    }

    public String getAtor() {
        return ator;
    }

    public void setAtor(String ator) {
        this.ator = ator;
    }

    public Acao getAcao() {
        return acao;
    }

    public void setAcao(Acao acao) {
        this.acao = acao;
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public void setSucesso(boolean sucesso) {
        this.sucesso = sucesso;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getVidaRestante() {
        return vidaRestante;
    }

    public void setVidaRestante(int vidaRestante) {
        this.vidaRestante = vidaRestante;
    }
}
