package com.sarvika.erpmanagement.dto.request;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagesRequest {

    /**
     * The page number.
     */
    private Integer pageNo;

    /**
     * The page size.
     */
    private Integer pageSize;

    /**
     * The field to sort by.
     */
    private String sortBy;

    /**
     * The direction of sorting.
     */
    private String sortDirection;

    /**
     * The search query.
     */
    private String search;
}
