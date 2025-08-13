package api.tchiiwa.microservice.imports.course.application.dtos;

import java.util.List;

import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;

public class PaginatedCourseDto {
    private PaginationResponseDTO paginationResponseDTO;
    private List<CourseResponseDto> courses;

    public PaginatedCourseDto() {
    }

    public PaginatedCourseDto(PaginationResponseDTO paginationResponseDTO, List<CourseResponseDto> courses) {
        this.paginationResponseDTO = paginationResponseDTO;
        this.courses = courses;
    }

    public PaginationResponseDTO getPaginationResponseDTO() {
        return paginationResponseDTO;
    }

    public void setPaginationResponseDTO(PaginationResponseDTO paginationResponseDTO) {
        this.paginationResponseDTO = paginationResponseDTO;
    }

    public List<CourseResponseDto> getCourses() {
        return courses;
    }

    public void setCourses(List<CourseResponseDto> courses) {
        this.courses = courses;
    }

}
