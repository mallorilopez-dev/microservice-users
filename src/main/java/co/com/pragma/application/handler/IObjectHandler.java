package co.com.pragma.application.handler;

import co.com.pragma.application.dto.request.ObjectRequestDto;
import co.com.pragma.application.dto.response.ObjectResponseDto;

import java.util.List;

public interface IObjectHandler {

    void saveObject(ObjectRequestDto objectRequestDto);

    List<ObjectResponseDto> getAllObjects();
}