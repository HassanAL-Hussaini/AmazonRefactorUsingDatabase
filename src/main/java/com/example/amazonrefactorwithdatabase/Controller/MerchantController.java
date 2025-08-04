package com.example.amazonrefactorwithdatabase.Controller;

import com.example.amazonrefactorwithdatabase.Api.ApiResponse;
import com.example.amazonrefactorwithdatabase.Model.Merchant;
import com.example.amazonrefactorwithdatabase.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v2/amazon/merchant")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchants() {
        return ResponseEntity.status(200).body(merchantService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        merchantService.add(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("Added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        Boolean isUpdated = merchantService.update(id, merchant);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        Boolean isDeleted = merchantService.delete(id);
        if (isDeleted) {
            return ResponseEntity.ok().body(new ApiResponse("Deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }
}

