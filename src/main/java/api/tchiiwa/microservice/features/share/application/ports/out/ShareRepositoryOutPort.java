package api.tchiiwa.microservice.features.share.application.ports.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.features.share.domain.models.ShareModel;

public interface ShareRepositoryOutPort {
    void create(ShareModel model);

    void deleteShareById(Long id);

    void deleteShareByUuid(UUID uuid);

    List<ShareModel> findAll();

    List<ShareModel> findAll(int page, int size);

    Optional<ShareModel> findById(Long id);

    Optional<ShareModel> findByUuid(UUID id);
}
