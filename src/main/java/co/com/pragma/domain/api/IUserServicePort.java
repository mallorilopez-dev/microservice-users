package co.com.pragma.domain.api;

import co.com.pragma.domain.model.UserModel;

public interface IUserServicePort {
    UserModel saveUser(UserModel userModel);
    UserModel getUserById(Long id);
}
