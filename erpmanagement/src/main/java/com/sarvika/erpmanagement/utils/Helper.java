package com.sarvika.erpmanagement.utils;

import com.sarvika.erpmanagement.dto.response.PageableResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class providing helper methods.
 */
public class Helper {

    /**
     * Converts a Spring Data Page object to a PageableResponse object containing DTOs.
     *
     * @param page The Spring Data Page object.
     * @param type The class type of the DTO.
     * @param <U>  The type of the entity.
     * @param <V>  The type of the DTO.
     * @return A PageableResponse object containing DTOs.
     */
    public static <U,V> PageableResponse<V> getPageableResponse(Page<U> page, Class<V> type) {
        ModelMapper mapper = new ModelMapper();

        List<V> dtoList = page.getContent()
                .stream()
                .map(entity -> mapper.map(entity, type))
                .collect(Collectors.toList());

        return PageableResponse.<V>builder()
                .content(dtoList)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .lastPage(page.isLast())
                .totalElementInCurrentPage(page.getNumberOfElements())
                .build();
    }
}
