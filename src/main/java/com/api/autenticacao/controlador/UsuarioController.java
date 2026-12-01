package com.api.autenticacao.controlador;

import com.api.autenticacao.dto.Credenciais;
import com.api.autenticacao.servico.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/usuarios")
    public ResponseEntity<String> cadastrar(
            @RequestBody Credenciais credenciais) {

        usuarioService.cadastrarUsuario(credenciais);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Usuário cadastrado com sucesso!");
    }

    @PostMapping("/acesso")
    public ResponseEntity<String> autenticar(
            @RequestBody Credenciais credenciais) {

        String resultado =
                usuarioService.autenticarUsuario(credenciais);

        if (resultado.equals("Acesso autorizado!")) {
            return ResponseEntity.ok(resultado);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(resultado);
    }
}
