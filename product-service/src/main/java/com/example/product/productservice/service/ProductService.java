package com.example.product.productservice.service;

import com.example.product.productservice.dto.ProductRequest;
import com.example.product.productservice.dto.ProductResponse;
import com.example.product.productservice.model.Product;
import com.example.product.productservice.productRepository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public void createProduct(ProductRequest productRequest) {

        Product product = Product.builder()
                .price(productRequest.getPrice())
                .description(productRequest.getDescription())
                .name(productRequest.getName())
                .build();

        productRepository.save(product);
        log.info("Product {} is saved",product.getDescription());

    }

    public List<ProductResponse> getProducts() {

       return productRepository.findAll().stream().map(this::mapToProductResponse).toList();
    }

    private ProductResponse mapToProductResponse(Product product) {

        ProductResponse productResponse = ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription()).build();

        return  productResponse;
    }
}
