package com.example.amazonrefactorwithdatabase.Repository;

import com.example.amazonrefactorwithdatabase.Model.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<Merchant , Integer> {
}
