package com.giovanna.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.giovanna.br.entities.Setor;
import com.giovanna.br.repositories.SetorRepository;

@Service
public class SetorService {
	
	private final SetorRepository setorRepository;
	
	@Autowired
	public SetorService(SetorRepository setorRepository) {
		this.setorRepository = setorRepository;
	}
	
	public Setor saveSetor(Setor setor) {
		return setorRepository.save(setor);
	}
	
	public Setor getSetorByid(Long id) {
		return setorRepository.findById(id).orElse(null);
	}
	
	public List<Setor> getAllSetores() {
		return setorRepository.findAll();
	}
	
	public void deleteSetor(Long id) {
		setorRepository.deleteById(id);
	}

}
