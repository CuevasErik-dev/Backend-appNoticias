package com.israel.noticias.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Noticias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idnoticias;
    private String titulo;
    private String autor;
    @Column(name = "fechaPublicada")
    private Date fechaPublicada;
    private String contenido;
    @Column(name = "urlImagen")
    private String urlImagen;

    public Long getIdnoticias() {
        return idnoticias;
    }

    public void setIdnoticias(Long idnoticias) {
        this.idnoticias = idnoticias;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Date getFechaPublicada() {
        return fechaPublicada;
    }

    public void setFechaPublicada(Date fechaPublicada) {
        this.fechaPublicada = fechaPublicada;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }

}
