package com.example.demo.service.repo;

import com.example.demo.model.ProductContent;
import com.example.demo.model.UserContent;
import com.example.demo.service.ContentHandler;
import org.springframework.stereotype.Service;

@Service
public class ProductContentHandler implements ContentHandler<ProductContent> {

    @Override
    public void save(String id, ProductContent content) {
        System.out.println("ProductContent: " + content.getProduct());
    }

    @Override
    public ProductContent get(String id) {
        return new ProductContent();
    }

}