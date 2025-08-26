package com.uninter.webapi.controller;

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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uninter.webapi.model.TarefaModel;
import com.uninter.webapi.repository.TarefaRepository;

@RestController
@RequestMapping({ "/tarefas" })
public class TarefaController {
	
	@Autowired	
	private TarefaRepository _repository;
	
	@GetMapping
	public List<?> findAll() 
	{
		return _repository.findAll();
	}
	
	@GetMapping(path = {"/{id}"})
	public ResponseEntity<?> findById(@PathVariable long id)
	{
		return _repository.findById(id).map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public TarefaModel create(@RequestBody TarefaModel tarefa)
	{
		return _repository.save(tarefa);
	}
	
	@PutMapping(value = "/{id}")
	public ResponseEntity<?> update (@PathVariable("id") long id, @RequestBody TarefaModel tarefa)
	{
		return _repository.findById(id).map(record -> {
			record.setNome(tarefa.getNome());
			record.setResponsavel(tarefa.getResponsavel());
			record.setDataEntrega(tarefa.getDataEntrega());
			TarefaModel updated = _repository.save(record);
			return ResponseEntity.ok().body(updated);
			}).orElse(ResponseEntity.notFound().build());
	}
	
	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable long id) {
	return _repository.findById(id).map(record -> {
	_repository.deleteById(id);
	return ResponseEntity.ok().build();
	}).orElse(ResponseEntity.notFound().build());
	}

	
	

}
