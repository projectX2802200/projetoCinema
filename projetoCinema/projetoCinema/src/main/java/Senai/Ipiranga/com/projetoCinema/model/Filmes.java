package Senai.Ipiranga.com.projetoCinema.model;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="Filmes")
public class Filmes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long Id;
	private String Emcartaz;
	private String Prevenda;
	private String Embreve;
	private String Sessao;
	private String Horarios;
	private String Salas;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date data = new java.sql.Date(System.currentTimeMillis());
	
	@ManyToOne
	@JsonIgnoreProperties("Ingresso")
	private Ingresso ingresso;
	
	@ManyToOne
	@JsonIgnoreProperties("Ingresso")
	private Usuario usuario;

	public long getId() {
		return Id;
	}

	public void setId(long id) {
		this.Id = id;
	}

	public String getEmcartaz() {
		return Emcartaz;
	}

	public void setEmcartaz(String emcartaz) {
		Emcartaz = emcartaz;
	}

	public String getPrevenda() {
		return Prevenda;
	}

	public void setPrevenda(String prevenda) {
		Prevenda = prevenda;
	}

	public String getEmbreve() {
		return Embreve;
	}

	public void setEmbreve(String embreve) {
		Embreve = embreve;
	}

	public String getSessao() {
		return Sessao;
	}

	public void setSessao(String sessao) {
		Sessao = sessao;
	}

	public String getHorarios() {
		return Horarios;
	}

	public void setHorarios(String horarios) {
		Horarios = horarios;
	}

	public String getSalas() {
		return Salas;
	}

	public void setSalas(String salas) {
		Salas = salas;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public Ingresso getIngresso() {
		return ingresso;
	}

	public void setIngresso(Ingresso ingresso) {
		this.ingresso = ingresso;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
	
	
}
