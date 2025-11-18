package com.sarvika.erpmanagement.service;

import com.sarvika.erpmanagement.dto.request.PagesRequest;
import com.sarvika.erpmanagement.dto.request.ProductRequest;
import com.sarvika.erpmanagement.dto.response.ApiResponse;
import com.sarvika.erpmanagement.dto.response.PageableResponse;
import com.sarvika.erpmanagement.dto.response.ProductResponse;

public interface IProductService {

    ApiResponse createOrUpdateProduct(ProductRequest productRequest);
    ApiResponse getProductById(Long productId);
    PageableResponse<ProductResponse>  getProducts(PagesRequest pagesRequest);
    ApiResponse deleteProductById(Long productId);
}
