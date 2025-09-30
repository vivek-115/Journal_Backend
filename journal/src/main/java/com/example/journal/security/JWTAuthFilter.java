package com.example.journal.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import com.example.journal.entity.User;
import com.example.journal.exceptions.NotFoundException;
import com.example.journal.repo.UserRepo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j

public class JWTAuthFilter extends OncePerRequestFilter{
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private  CustomUserDetailsService customUserDetailsService;
	
	@Autowired
	private AuthUtil authUtil;
	
	@Autowired
	private HandlerExceptionResolver handlerExceptionResolver;
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			log.info("incoming request: {}",request.getRequestURI());
			
			//extracting the headers from the request
			final String requestTokenHeader=request.getHeader("Authorization");
			// Bearer fjsfhsdfsdfsfsflsdjfsdfljsflks
			
			if(requestTokenHeader==null || !requestTokenHeader.startsWith("Bearer")) {
				filterChain.doFilter(request, response);
				return;
			}
			
			String token=requestTokenHeader.split("Bearer ")[1];
			String username=authUtil.getUsernameFromToken(token);
			
			
			if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
				
				//IS COMMENTED DUE TO THE WRONG ASSUMPTION
//				User user =userRepo.findByUsername(username)
//						.orElseThrow(()->new NotFoundException("User Not Found"));
				
				UserDetails userDetails=customUserDetailsService.loadUserByUsername(username);
				UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken=
						new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
				SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
			}
			filterChain.doFilter(request, response);
			
		}catch(Exception ex) {
			handlerExceptionResolver.resolveException(request, response, null, ex);
		}
		
	}


	
	
	

}
