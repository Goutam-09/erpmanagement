package com.sarvika.erpmanagement.dto.response;

import lombok.*;

import java.util.List;

/**
 * Payload class representing a pageable response.
 * @param <T> The type of content in the response.
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageableResponse <T>{

    /**
     * The content of the response.
     */
    private List<T> content;

    /**
     * The page number.
     */
    private int pageNumber;

    /**
     * The page size.
     */
    private int pageSize;

    /**
     * The total number of elements.
     */
    private Long totalElements;

    /**
     * The total number of pages.
     */
    private int totalPages;

    /**
     * Indicates whether it is the last page.
     */
    private Boolean lastPage;

    /**
     * The total number of elements in the current page.
     */
    private int totalElementInCurrentPage;
}
