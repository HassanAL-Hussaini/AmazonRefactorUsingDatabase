package com.example.amazonrefactorwithdatabase.Repository;

import com.example.amazonrefactorwithdatabase.Model.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantStockRepository extends JpaRepository<MerchantStock , Integer> {
}
