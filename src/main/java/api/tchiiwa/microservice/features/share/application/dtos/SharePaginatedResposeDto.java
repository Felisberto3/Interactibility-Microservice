package api.tchiiwa.microservice.features.share.application.dtos;

import java.util.List;

import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;

public class SharePaginatedResposeDto {
    private PaginationResponseDTO paginationResponseDTO;
    private List<ShareResponseDto> shares;

    public SharePaginatedResposeDto() {
    }

    public SharePaginatedResposeDto(PaginationResponseDTO paginationResponseDTO, List<ShareResponseDto> shares) {
        this.paginationResponseDTO = paginationResponseDTO;
        this.shares = shares;
    }

    public PaginationResponseDTO getPaginationResponseDTO() {
        return paginationResponseDTO;
    }

    public void setPaginationResponseDTO(PaginationResponseDTO paginationResponseDTO) {
        this.paginationResponseDTO = paginationResponseDTO;
    }

    public List<ShareResponseDto> getShares() {
        return shares;
    }

    public void setShares(List<ShareResponseDto> shares) {
        this.shares = shares;
    }

}
