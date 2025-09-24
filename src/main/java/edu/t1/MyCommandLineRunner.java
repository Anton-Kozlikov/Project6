package edu.t1;

import edu.t1.product.Product;
import edu.t1.product.ProductService;
import edu.t1.user.User;
import edu.t1.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MyCommandLineRunner implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Override
    public void run (String... args) throws Exception {
        userService.createUser("Testov Test");

        // Получение всех пользователей
        System.out.println("All users: " + userService.findAll());

        // Получение одного пользователя
        User user = userService.findByUsername("Testov Test");
        if (user != null) {
            System.out.println("Found user: " + user.getUsername());
        }

        //Update
        assert user != null;
        User updateUser = userService.updateUser(user.getUsername(), "Testov Test2");
        System.out.println("Update user: " + user.getUsername() + " --> " + "Testov Test2");
        System.out.println("All users: " + userService.findAll());

        // Удаление пользователя
        userService.deleteUser(updateUser.getId());
        System.out.println("User with name " + updateUser.getUsername() + " deleted.");

        System.out.println("All users: " + userService.findAll());

        System.out.println("******************************");

        productService.createProduct("42301", 111.0, "ACC", userService.findByUsername("Ivanov Ivan"));

        System.out.println("All products: " + productService.findAll().toString());

        // Поиск продукта по userId
        List<Product> products = productService.findProductByUserId(userService.findByUsername("Ivanov Ivan").getId());
        System.out.println("Product by userId " + userService.findByUsername("Ivanov Ivan").getId() + ": " + products);

        // Поиск продукта по productId
        System.out.println("Product by ID " + productService.findProductById(products.getFirst().getId()));

    }
}
