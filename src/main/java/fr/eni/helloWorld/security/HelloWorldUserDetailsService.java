package fr.eni.helloWorld.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class HelloWorldUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        if(!"bob".equals(username)) {
            throw new UsernameNotFoundException("User bob not found");
        }

        UserDetails user = User.withUsername("bob").password("password").build();

        return user;
    }
}
