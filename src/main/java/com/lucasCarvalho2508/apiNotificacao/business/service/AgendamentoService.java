package com.lucasCarvalho2508.apiNotificacao.business.service;

import com.lucasCarvalho2508.apiNotificacao.business.mapper.IAgendamentoMapper;
import com.lucasCarvalho2508.apiNotificacao.controller.dto.in.AgendamentoRequest;
import com.lucasCarvalho2508.apiNotificacao.controller.dto.out.AgendamentoReponse;
import com.lucasCarvalho2508.apiNotificacao.infraestructure.entity.Agendamento;
import com.lucasCarvalho2508.apiNotificacao.infraestructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final IAgendamentoMapper iAgendamentoMapper;

    public AgendamentoReponse salvar(AgendamentoRequest agendamentoRequest){

        Agendamento agendamento = iAgendamentoMapper.toEntity(agendamentoRequest);
        Agendamento entity = agendamentoRepository.save(agendamento);
        return iAgendamentoMapper.toResponse(entity);
    }

    public AgendamentoReponse buscar(@PathVariable Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id).orElse(null);
        return iAgendamentoMapper.toResponse(agendamento);
    }
}
