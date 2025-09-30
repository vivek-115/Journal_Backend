package com.example.journal.security;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.journal.entity.User;

import lombok.Builder;
import lombok.Data;
// Spring Security Doesn't understands the User which is returned from the DB
// so we need to convert into an underStandable format i.e. 'UserDetails
@Builder
@Data
public class AuthUser implements UserDetails {
	private User user;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return Collections.singletonList(new SimpleGrantedAuthority(user.getRole().name()));
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getUsername();
	}

}


// Next we will be coverting UserDetails into UserDetails Service