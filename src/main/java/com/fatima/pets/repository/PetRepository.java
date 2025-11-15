package com.fatima.pets.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatima.pets.model.Pet;

public interface PetRepository extends JpaRepository<Pet, Long>{
	
	public List<Pet> findAllByNomeContainingIgnoreCase(String nome);
}
