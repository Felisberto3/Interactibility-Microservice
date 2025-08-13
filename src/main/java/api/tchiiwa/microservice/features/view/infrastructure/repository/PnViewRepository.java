package api.tchiiwa.microservice.features.view.infrastructure.repository;

import api.tchiiwa.microservice.features.view.infrastructure.entity.ViewEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PnViewRepository implements PanacheRepository<ViewEntity> {
}
