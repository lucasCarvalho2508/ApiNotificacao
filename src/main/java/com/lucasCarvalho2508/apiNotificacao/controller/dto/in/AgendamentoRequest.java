package com.lucasCarvalho2508.apiNotificacao.controller.dto.in;

import com.fasterxml.jackson.annotation.JsonFormat;

public record AgendamentoRequest(String emailDestinatario,
                                 String telefoneDestinatario,
                                 String mensagem,
                                 @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
                             String dataHoraEnvio) {
}
