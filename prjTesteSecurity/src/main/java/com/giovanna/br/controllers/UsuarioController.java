package com.giovanna.br.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.giovanna.br.dto.UsuarioDTO;
import com.giovanna.br.entities.Usuario;
import com.giovanna.br.services.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
	
   private final UsuarioService usuarioService;
   
   @Autowired
   public UsuarioController(UsuarioService usuarioservice) {
	   this.usuarioService = usuarioservice;
   }
   
   @PostMapping 
   public Usuario criarUsuario(@RequestBody UsuarioDTO dto) {
	   return usuarioService.salvar(dto);
   }

}
