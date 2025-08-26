package com.uninter.webapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.uninter.webapi.model.TarefaModel;

@Repository
public interface TarefaRepository extends JpaRepository <TarefaModel, Long> {
}
