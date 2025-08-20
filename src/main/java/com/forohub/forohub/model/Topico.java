package com.forohub.forohub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "topicos")
public class Topico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String titulo;
    @Column(nullable = false, columnDefinition = "TEXT") private String mensaje;
    @Column(nullable = false) private LocalDateTime fechaCreacion = LocalDateTime.now();
    @Enumerated(EnumType.STRING) private StatusTopico status = StatusTopico.ABIERTO;
    @ManyToOne(optional = false) private Usuario usuario;
    @ManyToOne(optional = false) private Curso curso;

    public Topico() {}
    public Topico(String titulo, String mensaje, Usuario usuario, Curso curso) {
        this.titulo = titulo; this.mensaje = mensaje; this.usuario = usuario; this.curso = curso;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public StatusTopico getStatus() { return status; }
    public void setStatus(StatusTopico status) { this.status = status; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
}
