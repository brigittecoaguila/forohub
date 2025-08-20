package com.forohub.forohub.controller;

import com.forohub.forohub.dto.TopicoRequest;
import com.forohub.forohub.dto.TopicoResponse;
import com.forohub.forohub.model.Curso;
import com.forohub.forohub.model.Topico;
import com.forohub.forohub.model.Usuario;
import com.forohub.forohub.repository.CursoRepository;
import com.forohub.forohub.repository.TopicoRepository;
import com.forohub.forohub.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController @RequestMapping("/topicos")
public class TopicoController {

    @Autowired private TopicoRepository topicoRepository;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private CursoRepository cursoRepository;

    @GetMapping
    public ResponseEntity<List<TopicoResponse>> listar() {
        List<TopicoResponse> res = topicoRepository.findAll().stream()
                .map(t -> new TopicoResponse(
                        t.getId(), t.getTitulo(), t.getMensaje(),
                        t.getCurso().getNombre(), t.getUsuario().getNombre(),
                        t.getFechaCreacion(), t.getStatus().name()))
                .toList();
        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<TopicoResponse> crear(@Valid @RequestBody TopicoRequest req) {
        Usuario usuario = usuarioRepository.findById(req.getUsuarioId())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        Curso curso = cursoRepository.findById(req.getCursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        Topico topico = new Topico(req.getTitulo(), req.getMensaje(), usuario, curso);
        topicoRepository.save(topico);

        TopicoResponse resp = new TopicoResponse(topico.getId(), topico.getTitulo(), topico.getMensaje(),
                curso.getNombre(), usuario.getNombre(), topico.getFechaCreacion(), topico.getStatus().name());

        return ResponseEntity.created(URI.create("/topicos/" + topico.getId())).body(resp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!topicoRepository.existsById(id)) return ResponseEntity.notFound().build();
        topicoRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
