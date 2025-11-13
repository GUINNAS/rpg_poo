package com.jogo.rpg.model;

public class EstadoJogador {
    private String nome; // "jogador" or "inimigo"
    private ClassePersonagem classe;
    private int vidaAtual;
    private Acao ultimaAcao = Acao.NENHUMA;

    public EstadoJogador() {}

    public EstadoJogador(String nome, ClassePersonagem classe) {
        this.nome = nome;
        this.classe = classe;
        this.vidaAtual = classe.getVidaMaxima();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ClassePersonagem getClasse() {
        return classe;
    }

    public void setClasse(ClassePersonagem classe) {
        this.classe = classe;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public void setVidaAtual(int vidaAtual) {
        this.vidaAtual = vidaAtual;
    }

    public Acao getUltimaAcao() {
        return ultimaAcao;
    }

    public void setUltimaAcao(Acao ultimaAcao) {
        this.ultimaAcao = ultimaAcao;
    }
}
