package co.com.pragma.infrastructure.out.jpa.repository;

import co.com.pragma.domain.model.UserModel;
import co.com.pragma.infrastructure.out.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);
    UserEntity findByEmail(String email);
}
