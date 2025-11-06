package co.com.pragma.application.handler.impl;

import co.com.pragma.application.dto.request.OwnerRequestDto;
import co.com.pragma.application.dto.response.UserResponseDto;
import co.com.pragma.application.handler.IUserHandler;
import co.com.pragma.application.mapper.IUserRequestMapper;
import co.com.pragma.application.mapper.IUserResponseMapper;
import co.com.pragma.domain.api.IUserServicePort;
import co.com.pragma.domain.model.Role;
import co.com.pragma.domain.model.UserModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional
public class UserHandler implements IUserHandler {

    private final IUserServicePort userServicePort;
    private final IUserRequestMapper userRequestMapper;
    private final IUserResponseMapper userResponseMapper;

    @Override
    public UserResponseDto saveOwner(OwnerRequestDto ownerRequestDto) {
        UserModel userModel = userRequestMapper.toUserModel(ownerRequestDto);
        userModel.setRole(Role.PROPIETARIO.name());
        UserModel savedModel = userServicePort.saveUser(userModel);

        return userResponseMapper.toResponse(savedModel);
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        UserModel userFound = userServicePort.getUserById(id);
        return userResponseMapper.toResponse(userFound);
    }

}
