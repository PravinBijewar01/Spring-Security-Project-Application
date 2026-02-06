package com.bijewar.uk.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.bijewar.uk.entity.User;
import com.bijewar.uk.repository.UserRepository;

@Service
public class customUserDetailService implements UserDetailsService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	User user=userRepository.findByUsername(username)
					  .orElseThrow(()-> new UsernameNotFoundException("User Not Found"));
		return new org.springframework.security.core.userdetails.User(
				user.getUsername(),
				user.getPassword(),
				user.isEnabal(),
				true,
				true,
				true,
				Collections.singleton(new SimpleGrantedAuthority(user.getRole()))
				);
	}

}
