package co.com.pragma.infrastructure.configuration;

import co.com.pragma.domain.api.IObjectServicePort;
import co.com.pragma.domain.spi.IObjectPersistencePort;
import co.com.pragma.domain.usecase.ObjectUseCase;
import co.com.pragma.infrastructure.out.jpa.adapter.ObjectJpaAdapter;
import co.com.pragma.infrastructure.out.jpa.mapper.IObjectEntityMapper;
import co.com.pragma.infrastructure.out.jpa.repository.IObjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {
    private final IObjectRepository objectRepository;
    private final IObjectEntityMapper objectEntityMapper;

    @Bean
    public IObjectPersistencePort objectPersistencePort() {
        return new ObjectJpaAdapter(objectRepository, objectEntityMapper);
    }

    @Bean
    public IObjectServicePort objectServicePort() {
        return new ObjectUseCase(objectPersistencePort());
    }
}