package com.giovanna.br.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.giovanna.br.dto.UsuarioDTO;
import com.giovanna.br.entities.Usuario;
import com.giovanna.br.repositories.UsuarioRepository;

@Service
public class UsuarioService {

	public UsuarioRepository usuariorepository;
	
	private PasswordEncoder passwordEncoder;
	
	public UsuarioService(UsuarioRepository usuariorepository, PasswordEncoder passwordEncoder) { 
			this.usuariorepository = usuariorepository;
	        this.passwordEncoder = passwordEncoder;
	}
	public Usuario salvar(UsuarioDTO dto) {
		
		Usuario usuario = new Usuario();
		usuario.setUsername(dto.getUsername());
		usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
		usuario.setRole(dto.getRole());
		
		return usuariorepository.save(usuario);
	}

}
