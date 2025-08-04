package com.example.amazonrefactorwithdatabase.Controller;

import com.example.amazonrefactorwithdatabase.Api.ApiResponse;
import com.example.amazonrefactorwithdatabase.Model.CategoryID;
import com.example.amazonrefactorwithdatabase.Service.CategoryIdService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v2/amazon")
@RequiredArgsConstructor
public class CategoryIdController {
    private final CategoryIdService categoryIdService;
    @GetMapping("/get")
    public ResponseEntity<?> getAllCategoryId(){
        return ResponseEntity.status(200).body(categoryIdService.get());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid CategoryID categoryID, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        categoryIdService.add(categoryID);
        return ResponseEntity.status(200).body(new ApiResponse("Added successfully"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id,@Valid @RequestBody CategoryID categoryID ,Errors errors){
        if(errors.hasErrors()){
            ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        Boolean isUpdated = categoryIdService.update(id, categoryID);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("updated Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Id Not Found , Something went Wrong"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        Boolean isDeleted = categoryIdService.delete(id);
        if(isDeleted){
            return ResponseEntity.ok().body(new ApiResponse("deleted Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id Not found"));
    }

}
