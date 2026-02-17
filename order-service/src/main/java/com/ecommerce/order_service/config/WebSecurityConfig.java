package com.ecommerce.order_service.config;//package com.ecommerce.order_service.config;
//
//import jakarta.validation.groups.ConvertGroup;
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@RequiredArgsConstructor
//public class WebSecurityConfig {
//
//    private final PasswordEncoder passwordEncoder;
////    All routes will be public
////    @Bean
////    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
////        httpSecurity.
////                formLogin(Customizer.withDefaults());
////        return httpSecurity.build();
////    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
//        httpSecurity.
//                authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/public/**").permitAll()
////                        .requestMatchers("/admin/**").authenticated()
//                        .requestMatchers("/order/**").hasRole("ADMIN")
//                )
//               .formLogin(Customizer.withDefaults());
//        return httpSecurity.build();
//    }
//
//    @Bean
//    UserDetailsService userDetailsService(){
//        UserDetails user1 = User.withUsername("admin")
//                .password(passwordEncoder.encode("pass"))
//                .roles("ADMIN")
//                .build();
//
//        UserDetails user2 = User.withUsername("customer")
//                .password(passwordEncoder.encode("pass"))
//                .roles("CUSTOMER")
//                .build();
//
//        return new InMemoryUserDetailsManager(user2, user1);
//    }
//}
//
