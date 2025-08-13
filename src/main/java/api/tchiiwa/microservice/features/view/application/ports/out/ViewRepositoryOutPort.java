package api.tchiiwa.microservice.features.view.application.ports.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.features.view.domain.models.ViewModel;

public interface ViewRepositoryOutPort {
    void create(ViewModel model);

    Optional<ViewModel> findById(Long id);

    Optional<ViewModel> findByUuid(UUID uuid);

    List<ViewModel> findAll();

    List<ViewModel> findAll(int page, int size);

    void delete(Long id);
}
