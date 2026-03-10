package com.projetoGerenciamentodeTarefas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoGerenciamentodeTarefas.Entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
