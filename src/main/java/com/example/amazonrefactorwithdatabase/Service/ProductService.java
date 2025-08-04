package com.example.amazonrefactorwithdatabase.Service;


import com.example.amazonrefactorwithdatabase.Model.Merchant;
import com.example.amazonrefactorwithdatabase.Model.Product;
import com.example.amazonrefactorwithdatabase.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public void add(Product product) {
        productRepository.save(product);
    }

    public Boolean update(Integer id, Product updatedProduct) {
        Product oldProduct = productRepository.getById((id));
        if(oldProduct != null){
            oldProduct.setName(updatedProduct.getName());
            oldProduct.setPrice(updatedProduct.getPrice());
            oldProduct.setContentCreatorProduct(updatedProduct.isContentCreatorProduct());
            //oldCategory Foreign Key
            return true;

        }
        return false;
    }

    public Boolean delete(Integer id) {
        Product deletedProduct = productRepository.getById((id));
        if(deletedProduct != null){
            productRepository.delete(deletedProduct);
            return true;
        }
        return false;
    }

    public Product findProductById(Integer productId){
        List<Product> products = getAll();
        for (Product product : products){
            if(product.getId().equals(productId)){
                return product;
            }
        }
        return null;
    }
}

