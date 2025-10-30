package co.com.pragma.application.handler.impl;

import co.com.pragma.application.dto.request.ObjectRequestDto;
import co.com.pragma.application.dto.response.ObjectResponseDto;
import co.com.pragma.application.handler.IObjectHandler;
import co.com.pragma.application.mapper.IObjectRequestMapper;
import co.com.pragma.application.mapper.IObjectResponseMapper;
import co.com.pragma.domain.api.IObjectServicePort;
import co.com.pragma.domain.model.ObjectModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ObjectHandler implements IObjectHandler {

    private final IObjectServicePort objectServicePort;
    private final IObjectRequestMapper objectRequestMapper;
    private final IObjectResponseMapper objectResponseMapper;

    @Override
    public void saveObject(ObjectRequestDto objectRequestDto) {
        ObjectModel objectModel = objectRequestMapper.toObject(objectRequestDto);
        objectServicePort.saveObject(objectModel);
    }

    @Override
    public List<ObjectResponseDto> getAllObjects() {
        return objectResponseMapper.toResponseList(objectServicePort.getAllObjects());
    }
}