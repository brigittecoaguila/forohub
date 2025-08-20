package com.forohub.forohub.dto;

import java.time.LocalDateTime;

public class TopicoResponse {
    private Long id;
    private String titulo;
    private String mensaje;
    private String curso;
    private String autor;
    private LocalDateTime fechaCreacion;
    private String status;

    public TopicoResponse(Long id, String titulo, String mensaje, String curso, String autor, LocalDateTime fechaCreacion, String status) {
        this.id = id; this.titulo = titulo; this.mensaje = mensaje; this.curso = curso; this.autor = autor; this.fechaCreacion = fechaCreacion; this.status = status;
    }
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getMensaje() { return mensaje; }
    public String getCurso() { return curso; }
    public String getAutor() { return autor; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public String getStatus() { return status; }
}
