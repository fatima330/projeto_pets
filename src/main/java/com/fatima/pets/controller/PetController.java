package com.fatima.pets.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.fatima.pets.model.Pet;
import com.fatima.pets.repository.DonoRepository;
import com.fatima.pets.repository.PetRepository;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/pets")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class PetController {
	
	@Autowired
	private PetRepository petRepository;
	
	@Autowired
	private DonoRepository donoRepository;
	
	@GetMapping
	public ResponseEntity<List<Pet>> getAll(){
		return ResponseEntity.ok(petRepository.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Pet> getById(@PathVariable Long id) {
		return petRepository.findById(id)
				.map(resposta -> ResponseEntity.ok(resposta))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Pet>> getByNome(@PathVariable String nome) {
		return ResponseEntity.ok(
				petRepository.findAllByNomeContainingIgnoreCase(nome)
		);
	}
	
	@PostMapping
	public ResponseEntity<Pet> post(@Valid @RequestBody Pet pet) {

	    if (!donoRepository.existsById(pet.getDono().getId()))
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dono não existe!");

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(petRepository.save(pet));
	}

		
	@PutMapping
	public ResponseEntity<Pet> put(@Valid @RequestBody Pet pet) {

	    if (!petRepository.existsById(pet.getId()))
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pet não existe!");

	    if (!donoRepository.existsById(pet.getDono().getId()))
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dono não existe!");

	    return ResponseEntity.status(HttpStatus.OK)
	            .body(petRepository.save(pet));
	}

	
	@DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        return petRepository.findById(id)
                .map(resposta -> {
                    petRepository.deleteById(id);
                    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

}

