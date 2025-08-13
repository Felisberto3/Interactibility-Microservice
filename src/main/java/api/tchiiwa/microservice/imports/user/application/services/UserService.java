package api.tchiiwa.microservice.imports.user.application.services;

import java.util.List;
import java.util.UUID;

import api.tchiiwa.microservice.imports.user.application.dtos.PaginatedUsersResponseDTO;
import api.tchiiwa.microservice.imports.user.application.dtos.PaginationUserRequestDTO;
import api.tchiiwa.microservice.imports.user.application.dtos.UserCreateRequestDto;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;
import api.tchiiwa.microservice.imports.user.application.ports.in.UserServiceInPort;
import api.tchiiwa.microservice.imports.user.domain.exceptions.UserIdNotValidException;
import api.tchiiwa.microservice.imports.user.domain.exceptions.UserNotFoundException;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;
import api.tchiiwa.microservice.imports.user.infrastructure.repository.UserRepository;
import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UserService implements UserServiceInPort {
    private UserRepository userRepository;
    private UserMapper userMapper;

    @Inject
    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    @Override
    public void create(UserCreateRequestDto dto) {
        UserModel userModel = userMapper.fromDtoToModel(dto);

        this.userRepository.create(userModel);

    }

    @Transactional
    @Override
    public PaginatedUsersResponseDTO getAll(PaginationUserRequestDTO dto) {
        PaginatedUsersResponseDTO response = new PaginatedUsersResponseDTO();

        long allUsers = this.userRepository.findAll().size();

        // Fetch all users for total count (no pagination)
        List<UserModel> filteredList = this.userRepository.findAll(
                0,
                Integer.MAX_VALUE);

        // Fetch paginated users
        List<UserResponseDto> users = this.userRepository
                .findAll(dto.getPage(), dto.getSize())
                .stream()
                .map(userMapper::fromModelToDto)
                .toList();

        // Calculate pagination details
        int totalItems = filteredList.size();
        int totalPages = (int) Math.ceil((double) totalItems / dto.getSize());
        Integer nextPage = (dto.getPage() + 1 >= totalPages) ? null : dto.getPage() + 1;

        // Build pagination response
        PaginationResponseDTO pagination = new PaginationResponseDTO();
        pagination.setCurrentPage(dto.getPage());
        pagination.setTotalItems(totalItems);
        pagination.setTotalCurrentItems(users.size());
        pagination.setTotalPages(totalPages);
        pagination.setNextPage(nextPage);
        pagination.setAllItems(allUsers);

        // Set response data
        response.setUsers(users);
        response.setPaginationResponseDTO(pagination);

        return response;
    }

    @Transactional
    @Override
    public UserResponseDto getUserById(String id) {
        try {
            UUID uuid = UUID.fromString(id);

            return this.userRepository
                    .findByUuid(uuid)
                    .map(userMapper::fromModelToDto)
                    .orElseThrow(() -> new UserNotFoundException("User not found exception with uuid " + uuid));

        } catch (IllegalArgumentException e) {

            try {

                Long longId = Long.parseLong(id);

                return this.userRepository
                        .findById(longId)
                        .map(userMapper::fromModelToDto)
                        .orElseThrow(() -> new UserNotFoundException("User not found exception with uuid " + longId));

            } catch (NumberFormatException ex) {
                throw new UserIdNotValidException("User id is not valid");
            }
        }
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        this.userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));

        this.userRepository.deleteUser(id);
    }

}
