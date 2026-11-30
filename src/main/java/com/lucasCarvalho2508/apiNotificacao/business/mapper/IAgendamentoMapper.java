package com.lucasCarvalho2508.apiNotificacao.business.mapper;
import com.lucasCarvalho2508.apiNotificacao.controller.dto.in.AgendamentoRequest;
import com.lucasCarvalho2508.apiNotificacao.controller.dto.out.AgendamentoReponse;
import com.lucasCarvalho2508.apiNotificacao.infraestructure.entity.Agendamento;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface IAgendamentoMapper {
    Agendamento toEntity(AgendamentoRequest agendamentoRequest);
    AgendamentoReponse toResponse(Agendamento agendamento);
}
