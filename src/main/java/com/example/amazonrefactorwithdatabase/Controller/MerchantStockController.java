package com.example.amazonrefactorwithdatabase.Controller;

import com.example.amazonrefactorwithdatabase.Api.ApiResponse;
import com.example.amazonrefactorwithdatabase.Model.MerchantStock;
import com.example.amazonrefactorwithdatabase.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v2/amazon/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(merchantStockService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        merchantStockService.add(merchantStock);
        return ResponseEntity.status(200).body(new ApiResponse("Added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        Boolean isUpdated = merchantStockService.update(id, merchantStock);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        Boolean isDeleted = merchantStockService.delete(id);
        if (isDeleted) {
            return ResponseEntity.ok().body(new ApiResponse("Deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @PutMapping("/increase-stock/{merchantId}/{productId}/{stock}")
    public ResponseEntity<?> increaseStock(@PathVariable Integer merchantId,
                                           @PathVariable Integer productId,
                                           @PathVariable Integer stock) {
        Boolean isUpdated = merchantStockService.increaseStock(merchantId, productId, stock);
        if (isUpdated) {
            return ResponseEntity.ok("Stock increased successfully.");
        }
        return ResponseEntity.status(400).body("Merchant or Product not found, or stock record does not exist.");
    }

    @PutMapping("/payment/{userId}/{merchantId}/{productId}")
    public ResponseEntity<String> payment(@PathVariable Integer userId,
                                          @PathVariable Integer merchantId,
                                          @PathVariable Integer productId) {

        String result = merchantStockService.payment(userId, merchantId, productId);

        if (result.equals("Payment Done Successfully")) {
            return ResponseEntity.ok(result);
        } else if (result.equals("Out of stock") || result.equals("Payment Rejected, Money Not Enough")) {
            return ResponseEntity.status(400).body(result);
        } else {
            return ResponseEntity.status(404).body(result);
        }
    }

    @GetMapping("/stock/more-than-1000")
    public ResponseEntity<List<?>> getStockMoreThan1000() {
        List<?> result = merchantStockService.getStockMoreThan1000();
        return ResponseEntity.ok(result);
    }

    @PutMapping("/wholesale-payment/{buyerId}/{productId}/{quantity}")
    public ResponseEntity<String> wholeSaleBuyerPayment(
            @PathVariable Integer buyerId,
            @PathVariable Integer productId,
            @PathVariable Integer quantity
    ) {
        String result = merchantStockService.wholeSaleBuyerPayment(buyerId, productId, quantity);

        // تحديد نوع الاستجابة حسب النص
        if (result.startsWith("Order completed successfully")) {
            return ResponseEntity.ok(result);
        } else if (result.contains("Access Denied")) {
            return ResponseEntity.status(400).body(result);
        } else if (result.contains("Insufficient")) {
            return ResponseEntity.status(400).body(result);
        } else if (result.contains("Minimum order")) {
            return ResponseEntity.status(400).body(result);
        } else if (result.contains("Invalid")) {
            return ResponseEntity.status(400).body(result);
        }

        // استجابة عامة في حال لم يتم التقاط الحالات السابقة
        return ResponseEntity.status(400).body(result);
    }
    @PutMapping("/permission-content-creator")
    public ResponseEntity<String> permissionToContentCreator(
            @RequestParam Integer contentCreatorId,
            @RequestParam Integer productId) {

        String response = merchantStockService.permissionToContentCreator(contentCreatorId, productId);


        if (response.toLowerCase().contains("not") || response.toLowerCase().contains("apologize") ||
                response.toLowerCase().contains("stopped") || response.toLowerCase().contains("can't")) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }
}
