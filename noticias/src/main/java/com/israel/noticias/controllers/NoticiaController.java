package com.israel.noticias.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.israel.noticias.model.Noticias;
import com.israel.noticias.repository.NoticiasRepository;

@RestController
@RequestMapping("/noticias")

public class NoticiaController {

    @Autowired
    private NoticiasRepository noticiasRepository;

    // Creacion del metodo get
    @GetMapping("/traer-noticias")
    public List<Noticias> TraerNoticias() {
        return noticiasRepository.findAll();
    }

    // metodo para eliminar
    @DeleteMapping("/eliminar-noticias/{idnoticias}")
    public void eliminarNoticias(@PathVariable Long idnoticias) {
        noticiasRepository.deleteById(idnoticias);
    }
}
