package com.example.amazonrefactorwithdatabase.Repository;

import com.example.amazonrefactorwithdatabase.Model.CategoryID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryIdRepository extends JpaRepository<CategoryID,Integer> {
}
