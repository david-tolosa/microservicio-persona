package co.com.pragma.config;

import co.com.pragma.model.persona.gateways.PersonaRepository;
import co.com.pragma.usecase.persona.PersonaUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public PersonaUseCase personaUseCase(PersonaRepository personaRepository) {
        return new PersonaUseCase(personaRepository);
    }
}
