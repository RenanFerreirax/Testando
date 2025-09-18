package com.senac.projeto1.repository;

import com.senac.projeto1.entity.Lembrete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LembreteRepository extends JpaRepository<Lembrete, Long> {

    /**
     * Busca todos os lembretes associados a um determinado usuário.
     * O Spring Data JPA cria a query automaticamente a partir do nome do método.
     * @param usuarioId O ID do usuário.
     * @return Uma lista de lembretes.
     */
    List<Lembrete> findByUsuarioId(Long usuarioId);
}
