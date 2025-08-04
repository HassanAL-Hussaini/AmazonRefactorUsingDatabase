package com.example.amazonrefactorwithdatabase.Service;

import com.example.amazonrefactorwithdatabase.Model.Merchant;
import com.example.amazonrefactorwithdatabase.Model.MerchantStock;
import com.example.amazonrefactorwithdatabase.Model.Product;
import com.example.amazonrefactorwithdatabase.Model.User;
import com.example.amazonrefactorwithdatabase.Repository.MerchantRepository;
import com.example.amazonrefactorwithdatabase.Repository.MerchantStockRepository;
import com.example.amazonrefactorwithdatabase.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final MerchantService merchantService;
    private final ProductService productService;
    private final UserService userService;
    private final UserRepository userRepository;

    public List<MerchantStock> getAll() {
        return merchantStockRepository.findAll();
    }

    public void add(MerchantStock merchantStock) {
        merchantStockRepository.save(merchantStock);
    }

    public Boolean update(Integer id, MerchantStock newMerchantStock) {
        MerchantStock oldMerchantStock = merchantStockRepository.getById(id);
        if (oldMerchantStock!= null) {
            oldMerchantStock.setProductId(newMerchantStock.getProductId());
            oldMerchantStock.setMerchantId(newMerchantStock.getMerchantId());
            oldMerchantStock.setStock(newMerchantStock.getStock());
            oldMerchantStock.setQuantityForContentCreator(newMerchantStock.getQuantityForContentCreator());
            merchantStockRepository.save(oldMerchantStock);
            return true;
        }
        return false;
    }

    public Boolean delete(Integer id) {
        MerchantStock oldMerchantStock = merchantStockRepository.getById(id);
        if (oldMerchantStock!= null) {
            merchantStockRepository.delete(oldMerchantStock);
            return true;
        }
        return false;
    }

    public MerchantStock findMerchantStockById(Integer id){
        List<MerchantStock> allMerchantStock = getAll();
        for (MerchantStock merchantStock : allMerchantStock){
            if(merchantStock.getMerchantId().equals(id)){
                return merchantStock;
            }
        }
        return null;
    }

    public MerchantStock findMerchantStockByProductId(Integer id){
        List<MerchantStock> allMerchantStock = getAll();
        for (MerchantStock merchantStock : allMerchantStock){
            if(merchantStock.getProductId().equals(id)){
                return merchantStock;
            }
        }
        return null;
    }

    public Boolean increaseStock(Integer merchant_id , Integer product_id , Integer stock){
        Merchant merchant = merchantService.findMerchantById(merchant_id);
        Product product = productService.findProductById(product_id);
        if(merchant != null && product != null){
            List<MerchantStock> allMerchantStock = getAll();
            for (MerchantStock oldMerchantStock : allMerchantStock){
                if(oldMerchantStock.getMerchantId().equals(merchant.getId()) &&
                   oldMerchantStock.getProductId().equals(product.getId())){
                    oldMerchantStock.setStock(oldMerchantStock.getStock()+stock);
                    merchantStockRepository.save(oldMerchantStock);
                    return true;
                }
            }
        }
        return false;
    }

    public String payment(Integer userId, Integer merchantId, Integer productId) {
        User user = userService.findUserById(userId);
        Merchant merchant = merchantService.findMerchantById(merchantId);
        Product product = productService.findProductById(productId);

        if (user == null || merchant == null || product == null) {
            return "You have to add (User / Merchant / Product) before payment";
        }


        List<MerchantStock> allMerchantStock = getAll();
        for (MerchantStock oldMerchantStock : allMerchantStock) {
            if (oldMerchantStock.getMerchantId().equals(merchant.getId()) &&
                    oldMerchantStock.getProductId().equals(product.getId())) {

                // تحقق من وجود كمية كافية في المخزون
                if (oldMerchantStock.getStock() <= 0) {
                    return "Out of stock";
                }

                // تحقق من رصيد المستخدم
                if (user.getBalance() >= product.getPrice()) {
                    // خصم المبلغ من المستخدم
                    user.setBalance(user.getBalance() - product.getPrice());
                    userRepository.save(user);//make sure it's saved in DB

                    // تقليل المخزون
                    oldMerchantStock.setStock(oldMerchantStock.getStock() - 1);
                    merchantStockRepository.save(oldMerchantStock); // حفظ التحديث

                    return "Payment Done Successfully";
                } else {
                    return "Payment Rejected, Money Not Enough";
                }
            }
        }

        return "Product not found in merchant stock";
    }

    //return back >= 1000 stock
    //Extra services
    //ترجع boolean بناء على الstock اذا فيه امكانية للشراء ولا لا
    public boolean checkStockQuantity(Integer productId){
        List<MerchantStock> merchantsStock = getAll();
        for (MerchantStock merchantStock: merchantsStock){
            if(merchantStock.getProductId().equals(productId)){
                if(merchantStock.getStock() > 0 ){
                    return true;
                }
            }
        }
        return false;
    }
    public MerchantStock  findAvailableStockByMerchantStockId(Integer MerchantStockId){
        List<MerchantStock> merchantsStock = getAll();
        for (MerchantStock merchantStock: merchantsStock){
            if(merchantStock.getProductId().equals(MerchantStockId)){
                if(merchantStock.getStock() > 0 ){
                    return merchantStock;
                }
            }
        }
        return null;
    }

    public List<?> getStockMoreThan1000(){//Basic Endpoint Not from the 5 Extra it's only for clarification.
        List<MerchantStock> stockMoreThan1000 = new ArrayList<>();
        List<MerchantStock> merchantsStock = getAll();
        for (MerchantStock merchantStock : merchantsStock){
            if(merchantStock.getStock() >= 1000){
                stockMoreThan1000.add(merchantStock);
            }
        }
        return stockMoreThan1000;
    }

    public String wholeSaleBuyerPayment(Integer wholesaleBuyerId, Integer productId, Integer numberOfProduct) {

        // 1. جلب المستخدم والمخزون والمنتج
        User user = userService.findUserById(wholesaleBuyerId);
        MerchantStock merchantStock = findMerchantStockByProductId(productId);
        Product product = productService.findProductById(productId);

//        // 2. التحقق من صحة البيانات
        if (user == null || merchantStock == null || product == null) {
            return "Invalid user ID or product ID";
        }

        if (!"Wholesale buyer".equalsIgnoreCase(user.getRole())) {
            return "Access Denied: Only Wholesale Buyers are allowed";
        }

        if (numberOfProduct < 500) {
            return "Minimum order quantity is 500";
        }

        if (numberOfProduct > merchantStock.getStock()) {
            return "Insufficient stock: Only " + merchantStock.getStock() + " items available";
        }

        // 3. حساب السعر مع الخصم
        Double total = numberOfProduct * product.getPrice();
        if (numberOfProduct > 2000) {
            total *= 0.9; // خصم 10%
        } else {
            total *= 0.95; // خصم 5%
        }

        // 4. التحقق من رصيد المستخدم
        if (user.getBalance() < total) {
            return "Insufficient funds: Total = " + total + " | Balance = " + user.getBalance();
        }

        // 5. خصم المبلغ وتحديث المخزون
        user.setBalance(user.getBalance() - total);
        userRepository.save(user);

        merchantStock.setStock(merchantStock.getStock() - numberOfProduct);
        merchantStockRepository.save(merchantStock);

        return "Order completed successfully. Total paid: " + total;
    }

    public String permissionToContentCreator(Integer contentCreatorId, Integer productId) {
        User user = userService.findUserById(contentCreatorId);
        MerchantStock merchantStock = findMerchantStockByProductId(productId);
        Product product = productService.findProductById(productId);

        if (user == null || !user.getRole().equalsIgnoreCase("content creator")) {
            return ("You are not Content Creator");
        }

        if (merchantStock == null || merchantStock.getQuantityForContentCreator() <= 0) {
            return ("The items for content creators are no longer available. We apologize — the stock has run out.");
        }

        if (product == null || !product.isContentCreatorProduct()) {
            return ("This product is no longer available yet for Content Creator, the Merchant stopped the service");
        }

        if (user.isTakingTheContentCreatorGift()) {
            return ("You already took one, you can't take 2 pieces");
        }

        // خصم قطعة واحدة من كمية الهدايا للمحتوى
        merchantStock.setQuantityForContentCreator(merchantStock.getQuantityForContentCreator() - 1);
        merchantStockRepository.save(merchantStock); // لا تنسى تحفظ التحديث

        // تحديث حالة المستخدم ليمنع طلب أكثر من مرة
        user.setTakingTheContentCreatorGift(true);
        userRepository.save(user);

        return ("The Limited Edition for Content Creator arriving you soon at your Current Location");
    }


}

