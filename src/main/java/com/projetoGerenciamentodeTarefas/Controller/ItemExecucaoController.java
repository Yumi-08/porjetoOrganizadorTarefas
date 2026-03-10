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

import com.projetoGerenciamentodeTarefas.Entity.ItemExecucao;
import com.projetoGerenciamentodeTarefas.Service.ItemExecucaoService;

@RestController
@RequestMapping("/ItemExecucao")
public class ItemExecucaoController {
	@Autowired
	private ItemExecucaoService itemExecucaoService;

	public ItemExecucaoController(ItemExecucaoService itemExecucaoService) {
		this.itemExecucaoService = itemExecucaoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<ItemExecucao> buscarItemExecucaoId(@PathVariable Long id) {
		ItemExecucao itemExecucao = itemExecucaoService.buscarItemExecucaoPorId(id);
		if (itemExecucao != null) {
			return ResponseEntity.ok(itemExecucao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<ItemExecucao>> buscarTodosItemExecucaos() {
		List<ItemExecucao> produtos = itemExecucaoService.buscarTodosItemExecucaos();
		return ResponseEntity.ok(produtos);
	}

	@PostMapping("/")
	public ResponseEntity<ItemExecucao> salvaProduto(@RequestBody ItemExecucao itemExecucao) {
		ItemExecucao saveitemExecucao = itemExecucaoService.salvarItemExecucao(itemExecucao);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveitemExecucao);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ItemExecucao> alteraProdutos(@PathVariable Long id, @RequestBody ItemExecucao itemExecucao) {
		ItemExecucao atualizaitemExecucao = itemExecucaoService.atualizarItemExecucao(id, itemExecucao);
		if (atualizaitemExecucao != null) {
			return ResponseEntity.ok(atualizaitemExecucao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ItemExecucao> apagaitemExecucao(@PathVariable Long id) {
		boolean apagaitemExecucao = itemExecucaoService.apagarItemExecucao(id);
		if (apagaitemExecucao) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
