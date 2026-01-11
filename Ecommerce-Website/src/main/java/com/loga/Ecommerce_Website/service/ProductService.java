package com.loga.Ecommerce_Website.service;

import com.loga.Ecommerce_Website.model.Product;
import com.loga.Ecommerce_Website.repo.ProductRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;


@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    public List<Product> getallProducts() {
        return productRepo.findAll();
    }

    public Product getProductById(int Id) {
        return productRepo.findById(Id).orElse(new Product(-1));
    }


    public Product addorupdateProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return productRepo.save(product);
    }


    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }

    public List<Product> search(String keyword) {
        return productRepo.search(keyword);
    }
}
