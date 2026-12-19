package com.hari.ecommerce.repo;
import com.hari.ecommerce.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
import org.springframework.data.domain.*;
public interface ProductRepository extends JpaRepository<Product,Long>{
 @Query("select p from Product p where p.active=true and (:q is null or lower(p.name) like lower(concat('%',:q,'%')) or lower(p.description) like lower(concat('%',:q,'%'))) and (:category is null or lower(p.category)=lower(:category))")
 Page<Product> search(@Param("q") String q,@Param("category") String category,Pageable pageable);
 @Modifying @Query("update Product p set p.stock=p.stock-:quantity where p.id=:id and p.active=true and p.stock>=:quantity")
 int decrementStock(@Param("id") Long id,@Param("quantity") int quantity);
}
