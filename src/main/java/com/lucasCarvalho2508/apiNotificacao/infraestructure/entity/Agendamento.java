package com.lucasCarvalho2508.apiNotificacao.infraestructure.entity;

import com.lucasCarvalho2508.apiNotificacao.infraestructure.enums.StatusNotificacaoEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "agendamento")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String emailDestinatario;
    private String telefoneDestinatario;
    private LocalDateTime dataHoraEnvio;
    private LocalDateTime dataHoraAgendamento;
    private LocalDateTime dataHoraModificacao;
    private String mensagem;
    private StatusNotificacaoEnum statusNotificacao;

    @PrePersist
    public void prePersist() {
        this.dataHoraAgendamento = LocalDateTime.now();
        this.statusNotificacao = StatusNotificacaoEnum.AGENDADO;
    }
}
