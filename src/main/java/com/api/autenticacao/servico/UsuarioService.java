package com.api.autenticacao.servico;

import com.api.autenticacao.dto.Credenciais;
import com.api.autenticacao.model.Usuario;
import com.api.autenticacao.repositorio.UsuarioRepositorio;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepositorio usuarioRepositorio,
                          PasswordEncoder passwordEncoder) {

        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    public void cadastrarUsuario(Credenciais credenciais) {

        String senhaCriptografada = passwordEncoder.encode(
                credenciais.getSenha()
        );

        Usuario usuario = new Usuario(
                credenciais.getUsuario(),
                senhaCriptografada
        );

        usuarioRepositorio.save(usuario);
    }

    public String autenticarUsuario(Credenciais credenciais) {

        Optional<Usuario> usuarioEncontrado =
                usuarioRepositorio.findByUsuario(
                        credenciais.getUsuario()
                );

        if (usuarioEncontrado.isEmpty()) {
            return "Usuário não encontrado!";
        }

        Usuario usuario = usuarioEncontrado.get();

        if (!passwordEncoder.matches(
                credenciais.getSenha(),
                usuario.getSenha())) {

            return "Senha incorreta!";
        }

        return "Acesso autorizado!";
    }
}
