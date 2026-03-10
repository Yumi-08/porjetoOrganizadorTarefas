package com.projetoGerenciamentodeTarefas.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoGerenciamentodeTarefas.Entity.ItemExecucao;
import com.projetoGerenciamentodeTarefas.Repository.ItemExecucaoRepository;

@Service
public class ItemExecucaoService {
	final private ItemExecucaoRepository itemExecucaoRepository;

	public ItemExecucaoService(ItemExecucaoRepository itemExecucaoRepository) {
		this.itemExecucaoRepository = itemExecucaoRepository;
	}

	public List<ItemExecucao> buscarTodosItemExecucaos() {
		return itemExecucaoRepository.findAll();
	}

	public ItemExecucao buscarItemExecucaoPorId(Long id) {
		Optional<ItemExecucao> itemExecucao = itemExecucaoRepository.findById(id);
		return itemExecucao.orElse(null);
	}

	public ItemExecucao salvarItemExecucao(ItemExecucao atItemExecucao) {
		return itemExecucaoRepository.save(atItemExecucao);
	}

	public ItemExecucao atualizarItemExecucao(Long id, ItemExecucao atItemExecucao) {
		Optional<ItemExecucao> exeItemExecucao = itemExecucaoRepository.findById(id);
		if (exeItemExecucao.isPresent()) {
			atItemExecucao.setId(id);
			return itemExecucaoRepository.save(atItemExecucao);
		} else {
			return null;
		}
	}

	public Boolean apagarItemExecucao(Long id) {
		Optional<ItemExecucao> exeItemExecucao = itemExecucaoRepository.findById(id);
		if (exeItemExecucao.isPresent()) {
			itemExecucaoRepository.deleteById(id);
			return true;
		}
		return false;
	}


}
