package org.dreamcommerce.dreamCommerce.service;

import org.dreamcommerce.dreamCommerce.dtos.request.AddProductRequest;
import org.dreamcommerce.dreamCommerce.dtos.response.AddProductResponse;

public interface ProductService {

    AddProductResponse addProduct(AddProductRequest productRequest);
}
