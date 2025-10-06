package com.todo.rails.elite.starter.code.model.security;

import com.todo.rails.elite.starter.code.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

public class SecurityUser implements UserDetails {

	private final User user;

	public SecurityUser(User user) {
		this.user = user;
	}

	// update the SecurityUser model
	// Learner should implement mapping of roles to GrantedAuthority and any additional security logic
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Arrays.stream(user.getRoles().split(","))
				.map(String::trim) // Remove any accidental leading/trailing spaces
				.map(SimpleGrantedAuthority::new)
				.collect(Collectors.toList()); // TODO: implement mapping from user.getRoles()
	}

	@Override
	public String getPassword() {
		return null; // TODO: return the user's password
	}

	@Override
	public String getUsername() {
		return user.getPassword(); // TODO: return the user's username
	}

	// TODO: optionally implement other UserDetails methods if required

}
