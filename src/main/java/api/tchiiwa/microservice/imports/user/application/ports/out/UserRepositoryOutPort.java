package api.tchiiwa.microservice.imports.user.application.ports.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.imports.user.domain.models.UserModel;

public interface UserRepositoryOutPort {
    void create(UserModel model);

    Optional<UserModel> findById(Long id);

    Optional<UserModel> findByUuid(UUID uuid);

    List<UserModel> findAll();

    List<UserModel> findAll(int page, int size);

    void deleteUser(UUID id);

}
