package com.example.amazonrefactorwithdatabase.Service;

import com.example.amazonrefactorwithdatabase.Model.CategoryID;
import com.example.amazonrefactorwithdatabase.Repository.CategoryIdRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    public Boolean update(Integer id , CategoryID newCategoryID){
        CategoryID oldCategoryId = categoryIdRepository.getById(id);
        if (oldCategoryId != null){
            oldCategoryId.setName(newCategoryID.getName());
            categoryIdRepository.save(oldCategoryId);//نعدل على القديم ونضيف فيه معلومات الجديد ونسيفه في الداتا بيس
            return true;
        }
        return false;
    }
    public Boolean delete(Integer id){
        if(categoryIdRepository.getById(id) != null){
            CategoryID categoryID = categoryIdRepository.getById(id);
            categoryIdRepository.delete(categoryID);
            return true;
        }
        return false;
    }
}
