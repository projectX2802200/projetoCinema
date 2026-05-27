package Senai.Ipiranga.com.projetoCinema.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import Senai.Ipiranga.com.projetoCinema.model.Ingresso;

public interface IngressoRepository extends JpaRepository<Ingresso, Long> {
	public List<Ingresso> findByAssentosContainingIgnoreCase(String Assentos);
	public List<Ingresso> findByAlimentosContainingIgnoreCase(String Alimentos);
	public Optional<Ingresso>findByPagamentos(String Pagamentos );
	
}
