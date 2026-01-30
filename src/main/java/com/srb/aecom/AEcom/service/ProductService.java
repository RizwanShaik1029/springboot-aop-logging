package com.srb.aecom.AEcom.service;

import com.srb.aecom.AEcom.model.Product;
import com.srb.aecom.AEcom.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo prorepo;

    public List<Product> getAllProducts() {
        return prorepo.findAll();
    }

    public void addProduct(Product product, MultipartFile image) throws Exception{

        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        prorepo.save(product);

    }

    public Product getProductById(int id) {
        return prorepo.findById(id).orElse(new Product(-1));
    }

    public void deleteProduct(int id) {
        prorepo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return prorepo.searchProductByKeyword(keyword);
    }
}
