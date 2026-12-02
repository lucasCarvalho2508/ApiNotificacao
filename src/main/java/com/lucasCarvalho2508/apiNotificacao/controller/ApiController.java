package com.lucasCarvalho2508.apiNotificacao.controller;

import com.lucasCarvalho2508.apiNotificacao.business.service.AgendamentoService;
import com.lucasCarvalho2508.apiNotificacao.controller.dto.in.AgendamentoRequest;
import com.lucasCarvalho2508.apiNotificacao.controller.dto.out.AgendamentoReponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agendamento")
public class ApiController {
    private final AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<AgendamentoReponse> agendar(@RequestBody AgendamentoRequest agendamentoRequest){
        AgendamentoReponse response = agendamentoService.salvar(agendamentoRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoReponse> buscar(@PathVariable Long id){
        AgendamentoReponse response = agendamentoService.buscar(id);
        return ResponseEntity.ok(response);
    }
}
