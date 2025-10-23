package api.tchiiwa.microservice.imports.user.application.ports.in;

import java.util.UUID;

import api.tchiiwa.microservice.imports.user.application.dtos.PaginatedUsersResponseDTO;
import api.tchiiwa.microservice.imports.user.application.dtos.PaginationUserRequestDTO;
import api.tchiiwa.microservice.imports.user.application.dtos.UserCreateRequestDto;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;

public interface UserServiceInPort {
    void create(UUID uuid);

    PaginatedUsersResponseDTO getAll(PaginationUserRequestDTO dto);

    UserResponseDto getUserById(String id);

    void deleteUser(UUID id);
}
