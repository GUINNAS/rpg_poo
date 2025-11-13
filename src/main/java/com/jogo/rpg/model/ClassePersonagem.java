package com.jogo.rpg.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public enum ClassePersonagem {
    GUERREIRO("Guerreiro", 120, 18, 8, 15, 0.85),
    MAGO("Mago", 80, 25, 4, 20, 0.75),
    CLERIGO("Clérigo", 100, 12, 6, 25, 0.9);

    private final String nomeExibicao;
    private final int vidaMaxima;
    private final int ataque;
    private final int defesa;
    private final int cura;
    private final double taxaSucesso;

    ClassePersonagem(String nomeExibicao, int vidaMaxima, int ataque, int defesa, int cura, double taxaSucesso) {
        this.nomeExibicao = nomeExibicao;
        this.vidaMaxima = vidaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
        this.cura = cura;
        this.taxaSucesso = taxaSucesso;
    }

    public String getNomeExibicao() {
        return nomeExibicao;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getCura() {
        return cura;
    }

    public double getTaxaSucesso() {
        return taxaSucesso;
    }

    public static ClassePersonagem deNome(String nome) {
        if (nome == null) return null;
        for (ClassePersonagem c : values()) {
            if (c.name().equalsIgnoreCase(nome) || c.nomeExibicao.equalsIgnoreCase(nome)) return c;
        }
        return null;
    }

    public static ClassePersonagem aleatoriaExceto(ClassePersonagem evitar) {
        List<ClassePersonagem> lista = new ArrayList<>();
        for (ClassePersonagem c : values()) if (c != evitar) lista.add(c);
        Random r = new Random();
        return lista.get(r.nextInt(lista.size()));
    }
}
