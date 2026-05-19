package com.JWT.Security.demo.Security;

import com.JWT.Security.demo.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class Security {

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    AuthenticationProvider authProvider;

    @Autowired
    AuthenticationEntryPoint authenticationEntryPoint;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.csrf(cs -> cs.disable())
                .authorizeHttpRequests(auth -> auth.requestMatchers("/login/**").permitAll()
                        //auth.requestMatchers("/login", "/login/**").permitAll()
                                //.requestMatchers("/h2-console/**").permitAll()
                                .requestMatchers("/admin/**").hasRole("ADMIN")

                                .requestMatchers(HttpMethod.POST, "/leave/user").hasAnyAuthority("USER")
                                .requestMatchers(HttpMethod.GET, "/leave/user").hasAnyRole("USER","ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/leave/comment").hasAnyAuthority("USER")
                                .requestMatchers(HttpMethod.PUT, "/leave/status").hasAnyAuthority("ADMIN")
                                .requestMatchers(HttpMethod.DELETE,"/leave/delete/{id}").hasAnyRole("ADMIN")
                                .requestMatchers(HttpMethod.GET,"/leave/days").hasAnyRole("ADMIN")



                                .anyRequest().authenticated())
                //.headers(headers -> headers.frameOptions(frame -> frame.disable()))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class)
                .authenticationProvider(authProvider)
                .exceptionHandling(exceptionConfig -> exceptionConfig.authenticationEntryPoint(authenticationEntryPoint));

        return http.build();

    }


}


