package com.fatima.pets.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.fatima.pets.model.Dono;
import com.fatima.pets.repository.DonoRepository;
import com.fatima.pets.repository.PetRepository;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/donos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class DonoController {

	@Autowired
	private DonoRepository donoRepository;
	
	@Autowired
	private PetRepository petRepository;
	
	
	@GetMapping
	public ResponseEntity<List<Dono>> getAll(){
		return ResponseEntity.ok(donoRepository.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Dono> getById(@PathVariable Long id) {
		return donoRepository.findById(id)
				.map(resposta -> ResponseEntity.ok(resposta))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}
	
	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Dono>> getByNome(@PathVariable String nome) {
		return ResponseEntity.ok(donoRepository.findAllByNomeContainingIgnoreCase(nome));
	}
	
	@PostMapping
	public ResponseEntity<Dono> post(@Valid @RequestBody Dono dono) {

	    dono.setId(null);
	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(donoRepository.save(dono));
	}

	
	@PutMapping
	public ResponseEntity<Dono> put(@Valid @RequestBody Dono dono) {

	    if (!donoRepository.existsById(dono.getId()))
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Dono não existe");

	    return ResponseEntity.status(HttpStatus.OK)
	            .body(donoRepository.save(dono));
	}

	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		Optional<Dono> dono = donoRepository.findById(id);
		
		if(dono.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		
		donoRepository.deleteById(id);
	}
	
	
	
	
}

