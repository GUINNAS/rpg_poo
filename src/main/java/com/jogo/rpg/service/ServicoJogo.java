package com.jogo.rpg.service;

import com.jogo.rpg.model.*;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ServicoJogo {

    private final Random aleatorio = new Random();

    public EstadoJogo iniciarNovoJogo(String nomeClasseJogador) {
        ClassePersonagem classeJogador = ClassePersonagem.deNome(nomeClasseJogador);
        if (classeJogador == null) classeJogador = ClassePersonagem.GUERREIRO;
        EstadoJogador jogador = new EstadoJogador("jogador", classeJogador);
        EstadoJogador inimigo = new EstadoJogador("inimigo", ClassePersonagem.aleatoriaExceto(classeJogador));
        EstadoJogo estado = new EstadoJogo();
        estado.setJogador(jogador);
        estado.setInimigo(inimigo);
        estado.setNumeroTurno(0);
        return estado;
    }

    public EstadoJogo processarTurno(EstadoJogo estado, Acao acaoJogador) throws IllegalArgumentException {
        if (estado == null) throw new IllegalArgumentException("EstadoJogo é obrigatório");
        if (estado.isFinalizado()) return estado;

        EstadoJogador jogador = estado.getJogador();
        EstadoJogador inimigo = estado.getInimigo();

        if (acaoJogador == Acao.CURAR && jogador.getUltimaAcao() == Acao.CURAR) {
            throw new IllegalArgumentException("Não é permitido curar-se duas vezes seguidas.");
        }

        estado.setNumeroTurno(estado.getNumeroTurno() + 1);
        int turno = estado.getNumeroTurno();

        RegistroAcao registroJogador = resolverAcao(jogador, inimigo, acaoJogador, "jogador");
        jogador.setUltimaAcao(acaoJogador);

        if (inimigo.getVidaAtual() <= 0) {
            inimigo.setVidaAtual(Math.max(0, inimigo.getVidaAtual()));
            estado.getHistorico().add(new ResumoTurno(turno, registroJogador, null));
            estado.setFinalizado(true);
            estado.setVencedor("jogador");
            return estado;
        }

        Acao acaoInimigo = decidirAcaoInimiga(inimigo);
        if (acaoInimigo == Acao.CURAR && inimigo.getUltimaAcao() == Acao.CURAR) {
            acaoInimigo = Acao.ATACAR;
        }

        RegistroAcao registroInimigo = resolverAcao(inimigo, jogador, acaoInimigo, "inimigo");
        inimigo.setUltimaAcao(acaoInimigo);

        if (jogador.getVidaAtual() <= 0) {
            jogador.setVidaAtual(Math.max(0, jogador.getVidaAtual()));
            estado.getHistorico().add(new ResumoTurno(turno, registroJogador, registroInimigo));
            estado.setFinalizado(true);
            estado.setVencedor("inimigo");
            return estado;
        }

        estado.getHistorico().add(new ResumoTurno(turno, registroJogador, registroInimigo));
        return estado;
    }

    private Acao decidirAcaoInimiga(EstadoJogador inimigo) {
        double proporcaoVida = (double) inimigo.getVidaAtual() / inimigo.getClasse().getVidaMaxima();
        if (proporcaoVida <= 0.4) {
            return aleatorio.nextDouble() < 0.7 ? Acao.CURAR : Acao.ATACAR;
        }
        return aleatorio.nextDouble() < 0.6 ? Acao.ATACAR : Acao.CURAR;
    }

    private RegistroAcao resolverAcao(EstadoJogador ator, EstadoJogador alvo, Acao acao, String etiquetaAtor) {
        if (acao == Acao.ATACAR) {
            boolean sucesso = aleatorio.nextDouble() <= ator.getClasse().getTaxaSucesso();
            int dano = 0;
            if (sucesso) {
                dano = Math.max(0, ator.getClasse().getAtaque() - alvo.getClasse().getDefesa());
                alvo.setVidaAtual(alvo.getVidaAtual() - dano);
            }
            return new RegistroAcao(etiquetaAtor, acao, sucesso, dano, ator.getVidaAtual());
        } else if (acao == Acao.CURAR) {
            boolean sucesso = aleatorio.nextDouble() <= ator.getClasse().getTaxaSucesso();
            int cura = 0;
            if (sucesso) {
                cura = ator.getClasse().getCura();
                int novaVida = Math.min(ator.getVidaAtual() + cura, ator.getClasse().getVidaMaxima());
                ator.setVidaAtual(novaVida);
            }
            return new RegistroAcao(etiquetaAtor, acao, sucesso, cura, ator.getVidaAtual());
        } else {
            return new RegistroAcao(etiquetaAtor, Acao.NENHUMA, false, 0, ator.getVidaAtual());
        }
    }
}
