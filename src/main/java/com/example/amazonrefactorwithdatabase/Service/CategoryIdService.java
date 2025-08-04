package com.example.amazonrefactorwithdatabase.Service;

import com.example.amazonrefactorwithdatabase.Model.CategoryID;
import com.example.amazonrefactorwithdatabase.Repository.CategoryIdRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryIdService {
    private final CategoryIdRepository categoryIdRepository;

    public List<CategoryID> get(){
        return categoryIdRepository.findAll();
    }

    public void add(CategoryID categoryID){
        categoryIdRepository.save(categoryID);
    }

    public Boolean update( Integer id , CategoryID newCategoryId){
        CategoryID oldCategoryId = categoryIdRepository.getById(id);
        if(oldCategoryId != null){
            oldCategoryId.setName(newCategoryId.getName());
            //important to save data in update statement:
            categoryIdRepository.save(oldCategoryId);
            return true;
        }
        return false;
    }

    public Boolean delete(Integer id){
        CategoryID categoryID = categoryIdRepository.getById(id);
        if(categoryID != null){
             categoryIdRepository.delete(categoryID);
            return true;
        }
        return false;
    }

}
