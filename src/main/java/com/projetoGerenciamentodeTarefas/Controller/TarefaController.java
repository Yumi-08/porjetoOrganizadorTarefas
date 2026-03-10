package com.projetoGerenciamentodeTarefas.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoGerenciamentodeTarefas.Entity.Tarefa;
import com.projetoGerenciamentodeTarefas.Service.TarefaService;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

	@Autowired
	private TarefaService tarefaService;

	public TarefaController(TarefaService tarefaService) {
		this.tarefaService = tarefaService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Tarefa> buscarTarefaId(@PathVariable Long id) {
		Tarefa tarefa = tarefaService.buscarTarefaPorId(id);
		if (tarefa != null) {
			return ResponseEntity.ok(tarefa);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Tarefa>> buscarTodosTarefas() {
		List<Tarefa> produtos = tarefaService.buscarTodosTarefas();
		return ResponseEntity.ok(produtos);
	}

	@PostMapping("/")
	public ResponseEntity<Tarefa> salvaProduto(@RequestBody Tarefa tarefa) {
		Tarefa savetarefa = tarefaService.salvarTarefa(tarefa);
		return ResponseEntity.status(HttpStatus.CREATED).body(savetarefa);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Tarefa> alteraProdutos(@PathVariable Long id, @RequestBody Tarefa tarefa) {
		Tarefa atualizatarefa = tarefaService.atualizarTarefa(id, tarefa);
		if (atualizatarefa != null) {
			return ResponseEntity.ok(atualizatarefa); // Retorna o produto atualizado
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Tarefa> apagatarefa(@PathVariable Long id) {
		boolean apagatarefa = tarefaService.apagarTarefa(id);
		if (apagatarefa) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // Retorna 204 No Content
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}
}