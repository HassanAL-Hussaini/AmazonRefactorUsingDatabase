package com.example.amazonrefactorwithdatabase.Service;

import com.example.amazonrefactorwithdatabase.Model.Merchant;
import com.example.amazonrefactorwithdatabase.Repository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public List<Merchant> getAll() {
        return merchantRepository.findAll();
    }

    public void add(Merchant merchant) {
        merchantRepository.save(merchant);
    }

    public Boolean update(Integer id, Merchant newMerchant) {
        Merchant oldMerchant = merchantRepository.getById(id);
        if (oldMerchant != null) {
            oldMerchant.setName(newMerchant.getName());
            merchantRepository.save(oldMerchant);
            return true;
        }
        return false;
    }

    public Boolean delete(Integer id) {
        Merchant deletedMerchant = merchantRepository.getById(id);
        if (deletedMerchant != null) {
            merchantRepository.delete(deletedMerchant);
            return true;
        }
        return false;
    }

    public Merchant findMerchantById(Integer merchantId){
        List<Merchant> Merchants = getAll();
        for (Merchant merchant : Merchants){
            if(merchant.getId().equals(merchantId)){
                return merchant;
            }
        }
        return null;
    }
}
