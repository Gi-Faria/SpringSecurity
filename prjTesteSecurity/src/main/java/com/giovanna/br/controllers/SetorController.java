package com.giovanna.br.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.giovanna.br.entities.Setor;
import com.giovanna.br.services.SetorService;

@RestController
@RequestMapping("/setores")
public class SetorController {
	
	private final SetorService setorService;
	
	public SetorController(SetorService setorService) {
		this.setorService = setorService;
	}
	
	@PostMapping
	public Setor salvarSetor(@RequestBody Setor setor) {
		return setorService.saveSetor(setor);
	}
	
	@GetMapping("/{id}")
	public Setor getSetorByid(@PathVariable Long id) {
		return setorService.getSetorByid(id);
	}
	
	@GetMapping
	public List<Setor>getAllSetor(){
		return setorService.getAllSetores();
	}
	@DeleteMapping
	public void deleteSetor(@PathVariable Long id) {
		setorService.deleteSetor(id);
	}
}
