package com.giovanna.br.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.giovanna.br.entities.Usuario;
import com.giovanna.br.repositories.UsuarioRepository;

@Service
public class UsuarioDetailsService implements UserDetailsService {

	private final UsuarioRepository usuariorepository;
	
	@Autowired
	public UsuarioDetailsService (UsuarioRepository usuariorepository) {
		this.usuariorepository = usuariorepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 
		Usuario usuario = usuariorepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Usuario não encontrado"));
		
		return User.builder()
				.username(usuario.getUsername())
				.password(usuario.getPassword())
				.roles(usuario.getRole())
				.build();
	} 
}
