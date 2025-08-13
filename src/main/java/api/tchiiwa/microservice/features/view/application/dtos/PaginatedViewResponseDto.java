package api.tchiiwa.microservice.features.view.application.dtos;

import java.util.List;

import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;

public class PaginatedViewResponseDto {
    private PaginationResponseDTO paginationResponseDTO;
    private List<ViewResponseDto> views;

    public PaginatedViewResponseDto() {
    }

    public PaginatedViewResponseDto(PaginationResponseDTO paginationResponseDTO, List<ViewResponseDto> views) {
        this.paginationResponseDTO = paginationResponseDTO;
        this.views = views;
    }

    public PaginationResponseDTO getPaginationResponseDTO() {
        return paginationResponseDTO;
    }

    public void setPaginationResponseDTO(PaginationResponseDTO paginationResponseDTO) {
        this.paginationResponseDTO = paginationResponseDTO;
    }

    public List<ViewResponseDto> getViews() {
        return views;
    }

    public void setViews(List<ViewResponseDto> views) {
        this.views = views;
    }

}
