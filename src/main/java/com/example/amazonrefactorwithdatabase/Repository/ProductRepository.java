package com.example.amazonrefactorwithdatabase.Repository;

import com.example.amazonrefactorwithdatabase.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product ,Integer> {
}
