package com.fatima.pets.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_pet")
public class Pet {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O nome do pet é obrigatorio")
	@Size(min = 4, max = 50, message = "o atributo nome precisa ter entre 5 e 50 caracteres ")
	private String nome;

	@NotBlank(message = "A especie é obrigatoria")
	@Size(min = 4, max = 50, message = "o atributo nome precisa ter entre 5 e 50 caracteres ")
	private String especie;
	
	@NotBlank(message = "A raça é obrigatoria")
	@Size(min = 5, max = 50, message = "o atributo raça precisa ter entre 5 e 50 caracteres ")
	private String raca;
	
	@Min(0)
	@Max(30)
	private Integer idade;
	
	@UpdateTimestamp
	private LocalDateTime dataCadastro;
	
	public Dono getDono() {
		return dono;
	}

	public void setDono(Dono dono) {
		this.dono = dono;
	}

	@ManyToOne
	@JsonIgnoreProperties("pets")
	private Dono dono;

	public Long getId() {
		return id;
	}

	public void setIdLong(Long idLong) {
		this.id = idLong;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public LocalDateTime getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(LocalDateTime dataCadastro) {
		this.dataCadastro = dataCadastro;
	}
	
	

	}

