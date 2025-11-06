package com.example.apilogin.controller;

import com.example.apilogin.dto.UserCreateDTO;
import com.example.apilogin.dto.UserDTO;
import com.example.apilogin.model.UserRole;
import com.example.apilogin.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.apilogin.model.User;
import com.example.apilogin.repository.UserRepository;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioService usuarioService;






    //usar esse endpoint
    @PostMapping
    @Operation(summary = "Cria um novo usuário com a senha criptografada", description = "Cria um usuário com nome, email, senha e role(ADMIN ou USER).")
    public ResponseEntity<User> create(@RequestBody @Valid UserCreateDTO dto) {
        User user = User.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();
        User savedUser = repository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }


    //metodos de crud para usuario
    @GetMapping
    public ResponseEntity<List<UserDTO>> findAll() {
        List<UserDTO> usuarios = usuarioService.findAll();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> findById(@PathVariable Long id) {
        UserDTO usuario = usuarioService.findById(id);
        return ResponseEntity.ok(usuario);
    }



}