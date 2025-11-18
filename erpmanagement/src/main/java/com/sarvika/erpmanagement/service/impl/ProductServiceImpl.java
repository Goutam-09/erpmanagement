package com.sarvika.erpmanagement.service.impl;

import com.sarvika.erpmanagement.dto.request.PagesRequest;
import com.sarvika.erpmanagement.dto.request.ProductRequest;
import com.sarvika.erpmanagement.dto.response.ApiResponse;
import com.sarvika.erpmanagement.dto.response.PageableResponse;
import com.sarvika.erpmanagement.dto.response.ProductResponse;
import com.sarvika.erpmanagement.exception.BadRequestException;
import com.sarvika.erpmanagement.exception.ResourceAlreadyExistsException;
import com.sarvika.erpmanagement.exception.ResourceNotFoundException;
import com.sarvika.erpmanagement.models.Product;
import com.sarvika.erpmanagement.repositories.ProductRepository;
import com.sarvika.erpmanagement.service.IProductService;
import com.sarvika.erpmanagement.utils.AppConstant;
import com.sarvika.erpmanagement.utils.Helper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Implementation of the IProductService interface.
 * @author Goutam Barfa
 */
@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ModelMapper mapper;

    /**
     * Creates a new class master.
     *
     * @param productRequest The request object containing product master details.
     * @return ApiResponse indicating the status of the operation.
     */
    @Override
    public ApiResponse createOrUpdateProduct(ProductRequest productRequest) {
        Long productId = productRequest!=null?productRequest.getId():null;
        Product product;
        if(productRequest==null)
            throw new BadRequestException(AppConstant.PRODUCT_BODY_MISSING);

        if(productId!=null)
            product = productRepository.findByIdAndIsDeletedFalse(productRequest.getId()).orElseThrow(
                    () -> new ResourceNotFoundException(AppConstant.PRODUCT_NOT_FOUND)
            );
        else
            product = new Product();

        boolean exists = productRepository.existsByNameAndIdNotAndIsDeletedFalse(
                productRequest.getName(),
                productId
        );

        if(exists)
            throw new ResourceAlreadyExistsException(AppConstant.PRODUCT_ALREADY_EXISTS);

        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());

        boolean isUpdate = (productId != null);

         productRepository.save(product);
        return new ApiResponse(
                isUpdate?
                        AppConstant.PRODUCT_UPDATED_SUCCESSFULLY:
                        AppConstant.PRODUCT_CREATED_SUCCESSFULLY,
                true,
                        String.valueOf(isUpdate? HttpStatus.OK:HttpStatus.CREATED),
                null);
    }

    @Override
    public ApiResponse getProductById(Long productId) {
        if (productId == null)
            throw new BadRequestException(AppConstant.PRODUCT_ID_REQUIRED);

        Product product = productRepository.findByIdAndIsDeletedFalse(productId)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.PRODUCT_NOT_FOUND));

        ProductResponse productResponse = mapper.map(product, ProductResponse.class);
        Map<String,Object>  response = new HashMap<>();
        response.put(AppConstant.PRODUCT_RESPONSE_JSON, productResponse);
        return new ApiResponse(AppConstant.PRODUCT_FETCHED_SUCCESSFULLY,true,String.valueOf(HttpStatus.OK), response);
    }

    @Override
    public PageableResponse<ProductResponse> getProducts(PagesRequest pagesRequest) {
        int pageNo = pagesRequest.getPageNo() != null ? pagesRequest.getPageNo() : 0;
        int pageSize = pagesRequest.getPageSize() != null ? pagesRequest.getPageSize() : 10;
        String sortBy = pagesRequest.getSortBy() != null ? pagesRequest.getSortBy() : "id";
        String sortDirection = pagesRequest.getSortDirection() != null ? pagesRequest.getSortDirection() : "asc";

        Sort sort = sortDirection.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Product> page;

        if(pagesRequest.getSearch()!=null && !pagesRequest.getSearch().trim().isEmpty())
            page = productRepository.findBySearchAndIsDeletedFalse(pagesRequest.getSearch(),pageable);
        else
            page = productRepository.findAllByIsDeletedFalse(pageable);
        return Helper.getPageableResponse(page, ProductResponse.class);
    }

    @Override
    public ApiResponse deleteProductById(Long productId) {
        if (productId == null)
            throw new BadRequestException(AppConstant.PRODUCT_ID_REQUIRED);

        Product product = productRepository.findByIdAndIsDeletedFalse(productId)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.PRODUCT_NOT_FOUND));

        product.setDeleted(true);
        productRepository.save(product);
        return new ApiResponse(
                AppConstant.PRODUCT_DELETED_SUCCESSFULLY,
                true,
                String.valueOf(HttpStatus.OK),
                null
        );
    }
}
