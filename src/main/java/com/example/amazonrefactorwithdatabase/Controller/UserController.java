package com.example.amazonrefactorwithdatabase.Controller;

import com.example.amazonrefactorwithdatabase.Api.ApiResponse;
import com.example.amazonrefactorwithdatabase.Model.Product;
import com.example.amazonrefactorwithdatabase.Model.User;
import com.example.amazonrefactorwithdatabase.Service.ProductService;
import com.example.amazonrefactorwithdatabase.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v2/amazon/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
private final ProductService productService;
    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(userService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.add(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        Boolean isUpdated = userService.update(id, user);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        Boolean isDeleted = userService.delete(id);
        if (isDeleted) {
            return ResponseEntity.ok().body(new ApiResponse("User deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User ID not found"));
    }
    @GetMapping("/preference/{userId}")
    public ResponseEntity<?> getPreferenceProducts(@PathVariable Integer userId) {
        List<Product> preferenceProducts = userService.getPreferenceProductsForUser(userId);

        if(preferenceProducts.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No products found for the user preference or user not found"));
        }

        return ResponseEntity.ok(preferenceProducts);
    }

    @GetMapping("/friends/{userId}")
    public ResponseEntity<?> getFriends(@PathVariable Integer userId) {
        List<User> friends = userService.getFriends(userId);
        if (friends.isEmpty()) {
            return ResponseEntity.status(404).body("User not found or no friends matching criteria.");
        }
        return ResponseEntity.ok(friends);
    }
}

