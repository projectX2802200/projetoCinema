package Senai.Ipiranga.com.projetoCinema.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Senai.Ipiranga.com.projetoCinema.model.Filmes;

@Repository
public interface FilmesRepository extends JpaRepository<Filmes, Long> {
	public List<Filmes> findALLByEmcartazContainingIgnoreCase(String Emcartaz);
	public List<Filmes> findALLByPrevendaContainingIgnoreCase(String Prevenda);
	public List<Filmes> findALLByEmbreveContainingIgnoreCase(String Embreve);
	public List<Filmes> findALLBySessaoContainingIgnoreCase(String Sessao);
	public Optional<Filmes>findByHorarios(String Horarios);
	public Optional<Filmes>findBySalas(String Salas);
	
	
}

