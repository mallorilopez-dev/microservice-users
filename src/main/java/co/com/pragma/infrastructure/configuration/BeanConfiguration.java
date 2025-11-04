package co.com.pragma.infrastructure.configuration;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final co.com.pragma.infrastructure.out.jpa.repository.IUserRepository userRepository;
    private final co.com.pragma.infrastructure.out.jpa.mapper.IUserEntityMapper userEntityMapper;
    private final co.com.pragma.infrastructure.out.jpa.adapter.BCryptPasswordEncryptor bCryptPasswordEncryptor;
    private final co.com.pragma.infrastructure.out.jpa.repository.IRoleRepository roleRepository;

    @Bean
    public co.com.pragma.domain.spi.IUserPersistencePort userPersistencePort() {
        return new co.com.pragma.infrastructure.out.jpa.adapter.UserJpaAdapter(userRepository, userEntityMapper);
    }

    @Bean
    public co.com.pragma.domain.usecase.UserValidator userValidator() {
        return new co.com.pragma.domain.usecase.UserValidator();
    }

    @Bean
    public co.com.pragma.domain.spi.IRolePersistencePort rolePersistencePort() {
        return new co.com.pragma.infrastructure.out.jpa.adapter.RoleJpaAdapter(roleRepository);
    }

    @Bean
    public co.com.pragma.domain.api.IUserServicePort userServicePort() {
        return new co.com.pragma.domain.usecase.UserUseCase(userPersistencePort(), bCryptPasswordEncryptor, userValidator(), rolePersistencePort());
    }

    @Bean
    public co.com.pragma.domain.spi.IPasswordEncryptPort passwordEncryptPort() {
        return bCryptPasswordEncryptor;
    }
}