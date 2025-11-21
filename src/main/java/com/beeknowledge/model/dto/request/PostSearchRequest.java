package com.beeknowledge.model.dto.request;
import com.beeknowledge.model.enums.PostSortBy;
import lombok.Data;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Data
public class PostSearchRequest {
    private String keyword;
    private Integer majorId;
    private Integer subjectId;
    private PostSortBy sortBy;

    private int page = 0;
    private int size = 10;

    public Pageable getPageable() {
        // Sắp xếp mặc định là Mới nhất (NEWEST)
        PostSortBy sortOrder = this.sortBy != null ? this.sortBy : PostSortBy.NEWEST;

        Sort sort = Sort.by(
                sortOrder.getDirection().equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC,
                sortOrder.getField()
        );

        return PageRequest.of(page, size, sort);
    }
}