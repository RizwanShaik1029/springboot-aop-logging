package com.srb.aecom.AEcom.controller;

import com.srb.aecom.AEcom.model.Product;
import com.srb.aecom.AEcom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class productController {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public List<Product> getAllProducts()
    {
        return service.getAllProducts();
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product.getId() > 0) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id)
    {
        Product product = service.getProductById(id);
        if(product!= null)
        {
            service.deleteProduct(id);
            return new ResponseEntity<>("Success deleted",HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("not deleted",HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable int productId) {
        Product product = service.getProductById(productId);
        if (product.getId() > 0) {
            return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public void addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)
    {
        try
        {
            service.addProduct(product,imageFile);
        }catch(Exception e)
        {
            System.out.println("Exception handeled " +e.getMessage());
        }

    }

    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchProd(@RequestParam String keyword)
    {
        List<Product> products = service.searchProduct(keyword);
        System.out.println("Keyword is "+ keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }



}
