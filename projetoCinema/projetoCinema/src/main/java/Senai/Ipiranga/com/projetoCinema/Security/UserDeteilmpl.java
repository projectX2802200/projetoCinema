package Senai.Ipiranga.com.projetoCinema.Security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import Senai.Ipiranga.com.projetoCinema.model.Usuario;



public class UserDeteilmpl implements UserDetails {

	private static final long serialVersionID = 1L;
	
	private String userName;
	private String passWord;
	private List<GrantedAuthority> authorities;
	
	public UserDeteilmpl(Usuario user) {
		this.userName = user.getUsuario();
		this.passWord = user.getSenha();
	}
	
	
	
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return null;
	}

}
