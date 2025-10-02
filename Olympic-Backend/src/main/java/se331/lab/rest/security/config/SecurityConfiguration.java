package se331.lab.rest.security.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

  private final JwtAuthenticationFilter jwtAuthFilter;
  private final AuthenticationProvider authenticationProvider;
  private final LogoutHandler logoutHandler;

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http.headers((headers) -> {
      headers.frameOptions((frameOptions) -> frameOptions.disable());
    });
    http
            .csrf((crsf) -> crsf.disable())
            .authorizeHttpRequests((authorize) -> {
              authorize.requestMatchers("/api/v1/auth/**").permitAll()
                      .requestMatchers(HttpMethod.GET,"/countries/**").permitAll()
                      .requestMatchers(HttpMethod.POST,"/countries/**").permitAll()
                      .requestMatchers(HttpMethod.PUT,"/countries/**").permitAll()
                      .requestMatchers(HttpMethod.DELETE,"/countries/**").permitAll()
                      .requestMatchers(HttpMethod.GET,"/countrysports/**").permitAll()
                      .requestMatchers(HttpMethod.POST,"/countrysports/**").permitAll()
                      .requestMatchers(HttpMethod.PUT,"/countrysports/**").permitAll()
                      .requestMatchers(HttpMethod.DELETE,"/countrysports/**").permitAll()
                      .requestMatchers(HttpMethod.GET,"/sports/**").permitAll()
                      .requestMatchers(HttpMethod.POST,"/sports/**").permitAll()
                      .requestMatchers(HttpMethod.PUT,"/sports/**").permitAll()
                      .requestMatchers(HttpMethod.DELETE,"/sports/**").permitAll()
                      .requestMatchers(HttpMethod.OPTIONS,"**").permitAll()
                      .anyRequest().authenticated();
            })

            .sessionManagement((session) ->{
              session.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
            })


            .authenticationProvider(authenticationProvider)
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
            .logout((logout) -> {
              logout.logoutUrl("/api/v1/auth/logout");
              logout.addLogoutHandler(logoutHandler);
              logout.logoutSuccessHandler((request, response, authentication) -> SecurityContextHolder.clearContext());
            })
    ;

    return http.build();

  }
}
