package com.hdhl.config;


import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                // 允许所有请求
//                .authorizeHttpRequests(auth -> auth
//                        .anyRequest().permitAll() // **核心修改：所有请求都允许访问**
//                )
//                // 禁用 CSRF
//                .csrf(csrf -> csrf.disable())
//                // 禁用表单登录
//                .formLogin(form -> form.disable())
//                // 禁用 HTTP Basic 登录
//                .httpBasic(basic -> basic.disable());
//        return http.build();
//    }
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
}
