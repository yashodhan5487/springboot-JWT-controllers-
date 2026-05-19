package com.JWT.Security.demo.Service;

import com.JWT.Security.demo.Model.User;
import com.JWT.Security.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

//    User user = userRepository.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("No user found with username: " + username));
//
//    SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("ROLE_"+user.getRole());
//
//    return new org.springframework.security.core.userdetails.User(
//            user.getUsername(),
//            user.getPassword(),
//            Collections.singleton(simpleGrantedAuthority));
////            user.getRoles().stream()
////            .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getRoleName()))
////            .toList();
//
//}
//}

        return userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException(username));
    }
}

