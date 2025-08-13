package api.tchiiwa.microservice.features.view.application.ports.in;

import java.util.List;

import api.tchiiwa.microservice.features.view.application.dtos.PaginatedViewResponseDto;
import api.tchiiwa.microservice.features.view.application.dtos.PaginationViewRequestDto;
import api.tchiiwa.microservice.features.view.application.dtos.ViewCreateRequestDto;
import api.tchiiwa.microservice.features.view.application.dtos.ViewResponseDto;

public interface ViewServiceInPort {
    void create(ViewCreateRequestDto dto);

    void deleteView(Long id);

    ViewResponseDto getViewById(String id);

    PaginatedViewResponseDto getAll(PaginationViewRequestDto dto);

}
