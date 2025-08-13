package api.tchiiwa.microservice.features.share.infrastructure.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import api.tchiiwa.microservice.features.share.application.ports.out.ShareRepositoryOutPort;
import api.tchiiwa.microservice.features.share.domain.mappers.ShareMapper;
import api.tchiiwa.microservice.features.share.domain.models.ShareModel;
import api.tchiiwa.microservice.features.share.infrastructure.entity.ShareEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ShareRepository implements ShareRepositoryOutPort {
    private PnShareRepository shareRepository;
    private ShareMapper shareMapper;

    @Inject
    public ShareRepository(PnShareRepository shareRepository, ShareMapper shareMapper) {
        this.shareRepository = shareRepository;
        this.shareMapper = shareMapper;
    }

    @Override
    public void create(ShareModel model) {
        ShareEntity shareEntity = shareMapper.fromModelToEntity(model);

        this.shareRepository.persist(shareEntity);

    }

    @Override
    public void deleteShareById(Long id) {
        this.shareRepository.deleteById(id);

    }

    @Override
    public void deleteShareByUuid(UUID uuid) {
        // TODO Auto-generated method stub

    }

    @Override
    public List<ShareModel> findAll() {
        return this.shareRepository
                .findAll()
                .stream()
                .map(shareMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public List<ShareModel> findAll(int page, int size) {
        return this.shareRepository
                .findAll()
                .page(page, size)
                .stream()
                .map(shareMapper::fromEntityToModel)
                .toList();
    }

    @Override
    public Optional<ShareModel> findById(Long id) {
        return this.shareRepository
                .findByIdOptional(id)
                .map(this.shareMapper::fromEntityToModel);
    }

    @Override
    public Optional<ShareModel> findByUuid(UUID uuid) {
        return this.shareRepository
                .find("uuid", uuid)
                .firstResultOptional()
                .map(this.shareMapper::fromEntityToModel);
    }

}
