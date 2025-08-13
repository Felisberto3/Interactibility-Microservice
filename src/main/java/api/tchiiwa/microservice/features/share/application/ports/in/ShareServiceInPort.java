package api.tchiiwa.microservice.features.share.application.ports.in;

import api.tchiiwa.microservice.features.share.application.dtos.ShareCreateRequestDto;
import api.tchiiwa.microservice.features.share.application.dtos.SharePaginatedResposeDto;
import api.tchiiwa.microservice.features.share.application.dtos.SharePaginationRequestDto;
import api.tchiiwa.microservice.features.share.application.dtos.ShareResponseDto;

public interface ShareServiceInPort {
    void create(ShareCreateRequestDto dto);

    void delete(Long id);

    SharePaginatedResposeDto getAll(SharePaginationRequestDto dto);

    ShareResponseDto getShareById(String id);

}
