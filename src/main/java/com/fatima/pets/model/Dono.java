package com.fatima.pets.model;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_dono")
public class Dono {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "o atributo é obrigatorio")
	@Size(min = 5, max = 100, message = "o atributo nome precisa ter entre 5 e 100 caracteres ")
	private String nome;
	
	@NotBlank(message = "o atributo é obrigatorio")
	@Size(min = 10, max = 50, message = " o atributo email precisa ter entre 10 e 50 caracteres")
	private String email;
	
	@NotBlank(message = "o atributo é obrigatorio")
	@Size(min = 10, max = 20, message = "o atributo telefone é obrigatorio")
	private String telefone;
	
	@NotBlank(message = "o atributo é obrigatorio")
	@Size(min = 10, max = 50, message = "o atributo endereço é obrigatorio")
	private String cpf;
	
	@UpdateTimestamp
	private LocalDateTime data;
	

	@OneToMany(mappedBy = "dono", cascade = CascadeType.REMOVE)
	@JsonIgnoreProperties("dono")
	private List<Pet> pets;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}
	
	public List<Pet> getPets() {
	    return pets;
	}

	public void setPets(List<Pet> pets) {
	    this.pets = pets;
	}

	
	
	
	
}
