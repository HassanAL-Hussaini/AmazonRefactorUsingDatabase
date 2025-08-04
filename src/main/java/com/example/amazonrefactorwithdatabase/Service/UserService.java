package com.example.amazonrefactorwithdatabase.Service;

import com.example.amazonrefactorwithdatabase.Model.Product;
import com.example.amazonrefactorwithdatabase.Model.User;
import com.example.amazonrefactorwithdatabase.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ProductService productService;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public void add(User user) {
        userRepository.save(user);
    }

    public Boolean update(Integer id, User updatedUser) {
        User oldUser = userRepository.getById(id);
        if (oldUser != null) {
            oldUser.setUsername(updatedUser.getUsername());
            oldUser.setPassword(updatedUser.getPassword());
            oldUser.setEmail(updatedUser.getEmail());
            oldUser.setRole(updatedUser.getRole());
            oldUser.setBalance(updatedUser.getBalance());
            oldUser.setPreference(updatedUser.getPreference());
            oldUser.setAccount(updatedUser.getAccount());
            oldUser.setTakingTheContentCreatorGift(updatedUser.isTakingTheContentCreatorGift());

            userRepository.save(oldUser);
            return true;
        }
        return false;
    }

    public Boolean delete(Integer id) {
        User user = userRepository.getById(id);
        if (user != null) {
            userRepository.delete(user);
            return true;
        }
        return false;
    }

    public User findUserById(Integer id){
        List<User> users = getAll();
        for (User user : users){
            if(user.getId().equals(id)){
                return user;
            }
        }
        return null;
    }

    public List<Product> getPreferenceProductsForUser(Integer userId) {
        User user = findUserById(userId);
        if (user == null || !user.getRole().equalsIgnoreCase("Interester")) {
            return new ArrayList<>(); // لو المستخدم غير موجود أو ليس من نوع Interester يرجع فارغ
        }

        List<Product> allProducts = productService.getAll();
        List<Product> preferenceProducts = new ArrayList<>();

        for (Product product : allProducts) {
            if (user.getBalance() >= product.getPrice() &&
                    product.getCategoryID().getName().equalsIgnoreCase(user.getPreference())) {
                preferenceProducts.add(product);
            }
        }
        return preferenceProducts;
    }


    public List<User> getFriends(Integer userId) {
        User user = findUserById(userId);
        if (user == null) {
            return new ArrayList<>();
        }

        // جلب كل المستخدمين من الريبو
        List<User> users = getAll();

        // تصفية المستخدمين حسب الشرط المطلوب
        List<User> friends = new ArrayList<>();
        for (User u : users) {
            if (!u.getId().equals(userId) &&
                    u.getPreference().equalsIgnoreCase(user.getPreference()) &&
                    u.getAccount().equalsIgnoreCase("public")) {
                friends.add(u);
            }
        }

        return getClosest3FriendsUsingSort(friends, user.getBalance());
    }

    private List<User> getClosest3FriendsUsingSort(List<User> friends, double userBalance) {
        List<User> sortedFriends = new ArrayList<>(friends);

        sortedFriends.sort((u1, u2) -> {
            double diff1 = Math.abs(u1.getBalance() - userBalance);
            double diff2 = Math.abs(u2.getBalance() - userBalance);
            return Double.compare(diff1, diff2);
        });

        return sortedFriends.stream().limit(3).toList();
    }

}
