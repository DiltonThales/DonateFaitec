package com.donate.backend.main.main.configuration;


import com.donate.backend.main.main.dao.postgres.UserPostgresDaoImpl;
import com.donate.backend.main.main.port.dao.user.UserDao;

import com.donate.backend.main.main.security.JwtService;

//import io.swagger.v3.oas.models.OpenAPI;
//import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.sql.DataSource;
import java.sql.Connection;

@Configuration
public class AppConfiguration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }


    @Bean
    @Profile({"prod", "sec"})
    public UserDao userPostgresDao(Connection connection) {
        return new UserPostgresDaoImpl(connection);
    }



    @Bean
    @Profile("sec")
    public JwtService jwtService() {
        return new JwtService();
    }

    //@Bean
    //public OpenAPI customOpenApi() {
    //    return new OpenAPI()
    //            .info(new Info()
    //                    .title("Donate API")
    //                    .version("1.0.0")
    //                    .description("API do projeto Donate"));
    //}
}
