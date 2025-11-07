package com.israel.noticias.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.israel.noticias.model.Noticias;

public interface NoticiasRepository extends JpaRepository <Noticias, Long> {

}
