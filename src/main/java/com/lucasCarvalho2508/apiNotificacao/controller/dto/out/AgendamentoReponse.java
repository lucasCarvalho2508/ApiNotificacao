package com.lucasCarvalho2508.apiNotificacao.controller.dto.out;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lucasCarvalho2508.apiNotificacao.infraestructure.enums.StatusNotificacaoEnum;

public record AgendamentoReponse(Long id,
                                 String emailDestinatario,
                                 String telefoneDestinatario,
                                 String mensagem,
                                 @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
                                 String dataHoraEnvio,
                                 StatusNotificacaoEnum statusNotificacao) {
}
