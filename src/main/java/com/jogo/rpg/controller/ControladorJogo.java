package com.jogo.rpg.controller;

import com.jogo.rpg.model.*;
import com.jogo.rpg.service.ServicoJogo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ControladorJogo {

    private final ServicoJogo servicoJogo;

    public ControladorJogo(ServicoJogo servicoJogo) {
        this.servicoJogo = servicoJogo;
    }

    @PostMapping("/turn")
    public ResponseEntity<?> turno(@RequestBody Map<String, Object> body) {
        try {
            if (body.containsKey("playerClass") && !body.containsKey("gameState")) {
                String cls = String.valueOf(body.get("playerClass"));
                EstadoJogo estado = servicoJogo.iniciarNovoJogo(cls);
                return ResponseEntity.ok(estado);
            }

            Object gsObj = body.get("gameState");
            Object actionObj = body.get("userAction");
            if (gsObj == null || actionObj == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "gameState e userAction são necessários para jogar um turno"));
            }

            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            EstadoJogo estado = mapper.convertValue(gsObj, EstadoJogo.class);
            Acao acaoJogador = mapper.convertValue(actionObj, Acao.class);

            EstadoJogo resultado = servicoJogo.processarTurno(estado, acaoJogador);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", e.getMessage()));
        }
    }
}
