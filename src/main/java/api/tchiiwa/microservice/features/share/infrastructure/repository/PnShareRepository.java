package api.tchiiwa.microservice.features.share.infrastructure.repository;

import api.tchiiwa.microservice.features.share.infrastructure.entity.ShareEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PnShareRepository implements PanacheRepository<ShareEntity> {

}
