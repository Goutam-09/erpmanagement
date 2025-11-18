package com.sarvika.erpmanagement.repositories;

import com.sarvika.erpmanagement.models.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByIdAndIsDeletedFalse(Long id);

    @Query("""
    SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END
    FROM Product p
    WHERE p.name = :name
      AND p.isDeleted = false
      AND (:productId IS NULL OR p.id <> :productId)
""")
    boolean existsByNameAndIdNotAndIsDeletedFalse(
            @Param("name") String name,
            @Param("productId") Long productId
    );


    /**
     * Finds product master by search query.
     * @param pageable The pagination information.
     * @param search The search query.
     * @return A page of product masters matching the search query.
     */
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')) AND p.isDeleted = false")
    Page<Product> findBySearchAndIsDeletedFalse(@Param("search") String search, Pageable pageable);

    Page<Product> findAllByIsDeletedFalse(Pageable pageable);
}
