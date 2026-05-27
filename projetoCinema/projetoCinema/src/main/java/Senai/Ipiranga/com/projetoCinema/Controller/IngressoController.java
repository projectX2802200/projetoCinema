package Senai.Ipiranga.com.projetoCinema.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Senai.Ipiranga.com.projetoCinema.Repository.IngressoRepository;
import Senai.Ipiranga.com.projetoCinema.model.Ingresso;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/Ingresso")
public class IngressoController {
	@Autowired
	private IngressoRepository repository;
	
	@GetMapping
	public ResponseEntity<List<Ingresso>> getAll(){
		return ResponseEntity.ok(repository.findAll());
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Ingresso>> getById (@PathVariable Long id){
		return ResponseEntity.ok(repository.findById(id));
	}
	@GetMapping("/pagamento/{pagamentos}")
	public ResponseEntity<Optional<Ingresso>> getByPagamento(@PathVariable String pagamentos){
		return ResponseEntity.ok(repository.findByPagamentos(pagamentos));
	}
	@PostMapping
	public ResponseEntity<Ingresso> post(@RequestBody Ingresso ingresso ){
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(ingresso));
	}
	@PutMapping
	public ResponseEntity<Ingresso> put(@RequestBody Ingresso ingresso){
		return ResponseEntity.ok(repository.save(ingresso));
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		repository.deleteById (id);
	}
}
