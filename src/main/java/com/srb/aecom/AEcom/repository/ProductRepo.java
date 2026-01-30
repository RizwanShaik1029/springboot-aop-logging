package com.srb.aecom.AEcom.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import com.srb.aecom.AEcom.model.Product;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>
{

    @Query("Select p from Product p where "+
            "LOWER(p.name) like LOWER(CONCAT('%',:keyword,'%')) OR "+
            "LOWER(p.description) like LOWER(CONCAT('%',:keyword,'%')) OR "+
            "LOWER(p.brand) like LOWER(CONCAT('%',:keyword,'%')) OR "+
            "LOWER(p.category) like LOWER(CONCAT('%',:keyword,'%'))")
    List<Product> searchProductByKeyword(String keyword);
}
