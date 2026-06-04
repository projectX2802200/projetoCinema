package Senai.Ipiranga.com.projetoCinema.Security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import Senai.Ipiranga.com.projetoCinema.Repository.UsuarioRepository;
import Senai.Ipiranga.com.projetoCinema.model.Usuario;



@Service
public class UserDetailsServiceImpl {
	@Autowired
	private UsuarioRepository userRepository;

	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Usuario> user = userRepository.findByUsuario(username);
		user.orElseThrow(() -> new UsernameNotFoundException(username + "Not Found"));
		return user.map(UserDeteilmpl::new).get();
	}
}
