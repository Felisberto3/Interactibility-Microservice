package api.tchiiwa.microservice.imports.user.infrastructure.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.imports.user.application.ports.out.UserRepositoryOutPort;
import api.tchiiwa.microservice.imports.user.domain.mappers.UserMapper;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;
import api.tchiiwa.microservice.imports.user.infrastructure.entity.UserEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UserRepository implements UserRepositoryOutPort {
    private PnUserRepository userRepository;
    private UserMapper userMapper;

    @Inject
    public UserRepository(PnUserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public void create(UserModel model) {
        UserEntity entity = userMapper.fromModelToEntity(model);

        this.userRepository.persist(entity);

    }

    @Override
    public List<UserModel> findAll() {
        return this.userRepository
                .findAll()
                .stream()
                .map(userMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public List<UserModel> findAll(int page, int size) {
        return this.userRepository
                .findAll()
                .page(page, size)
                .stream()
                .map(userMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public Optional<UserModel> findById(Long id) {
        return userRepository.findByIdOptional(id)
                .map(userMapper::fromEntityToModel);
    }

    @Override
    public Optional<UserModel> findByUuid(UUID uuid) {
        return userRepository.find("refUuid", uuid)
                .firstResultOptional()
                .map(userMapper::fromEntityToModel);
    }

    @Override
    public void deleteUser(UUID id) {
        this.userRepository.delete("refUuid", id);
    }
}
