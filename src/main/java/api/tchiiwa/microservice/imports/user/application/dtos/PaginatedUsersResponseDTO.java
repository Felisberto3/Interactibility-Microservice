package api.tchiiwa.microservice.imports.user.application.dtos;

import java.util.List;

import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;

public class PaginatedUsersResponseDTO {
    private PaginationResponseDTO paginationResponseDTO;

    private List<UserResponseDto> users;

    public PaginatedUsersResponseDTO() {
    }

    public PaginatedUsersResponseDTO(PaginationResponseDTO paginationResponseDTO, List<UserResponseDto> users) {
        this.paginationResponseDTO = paginationResponseDTO;
        this.users = users;
    }

    public PaginationResponseDTO getPaginationResponseDTO() {
        return paginationResponseDTO;
    }

    public void setPaginationResponseDTO(PaginationResponseDTO paginationResponseDTO) {
        this.paginationResponseDTO = paginationResponseDTO;
    }

    public List<UserResponseDto> getUsers() {
        return users;
    }

    public void setUsers(List<UserResponseDto> users) {
        this.users = users;
    }

}
