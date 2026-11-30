package com.lucasCarvalho2508.apiNotificacao.infraestructure.repository;

import com.lucasCarvalho2508.apiNotificacao.infraestructure.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}
