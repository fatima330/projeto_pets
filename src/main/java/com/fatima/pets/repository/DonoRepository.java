package com.fatima.pets.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.fatima.pets.model.Dono;

public interface DonoRepository extends JpaRepository<Dono, Long> {
	
	public List <Dono> findAllByNomeContainingIgnoreCase(@Param("nome") String nome);

}
