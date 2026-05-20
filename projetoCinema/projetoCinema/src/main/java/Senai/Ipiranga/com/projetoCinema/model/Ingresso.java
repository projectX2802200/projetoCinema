package Senai.Ipiranga.com.projetoCinema.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Ingresso")
public class Ingresso {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long Id;
	private String Assentos;
	private String Alimentos;
	private String Pagamentos;
	
	@ManyToOne
	@JsonIgnoreProperties("Ingresso")
	private Filmes filmes;
	
	@ManyToOne
	@JsonIgnoreProperties("Ingresso")
	private  Usuario usuario;

	public long getId() {
		return Id;
	}

	public void setId(long id) {
		Id = id;
	}

	public String getAcentos() {
		return Assentos;
	}

	public void setAcentos(String acentos) {
		Assentos = acentos;
	}

	public String getAlimentos() {
		return Alimentos;
	}

	public void setAlimentos(String alimentos) {
		Alimentos = alimentos;
	}

	public String getPagamentos() {
		return Pagamentos;
	}

	public void setPagamentos(String pagamentos) {
		Pagamentos = pagamentos;
	}

	public Filmes getFilmes() {
		return filmes;
	}

	public void setFilmes(Filmes filmes) {
		this.filmes = filmes;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
	
	
}
