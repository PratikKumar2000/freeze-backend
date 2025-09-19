package com.dating.freeze.models;

import java.util.Collection;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

public class JwtAuthenticationToken extends AbstractAuthenticationToken {

	private static final long serialVersionUID = 2L;
	private final Object principal;
	    private final String credentials;

	    public JwtAuthenticationToken(Object principal, String credentials, Collection<? extends GrantedAuthority> authorities) {
	        super(authorities);
	        this.principal = principal;
	        this.credentials = credentials;
	        super.setAuthenticated(true); 
	    }

	    @Override
	    public Object getCredentials() {
	        return credentials;
	    }

	    @Override
	    public Object getPrincipal() {
	        return principal;
	    }
}
