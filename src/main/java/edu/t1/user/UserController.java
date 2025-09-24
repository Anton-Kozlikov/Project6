package edu.t1.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public void createUser (@RequestParam String username) {
        userService.createUser(username);
    }

    @PatchMapping
    public User updateUser (@RequestParam String oldName, @RequestParam String newName) {
        return userService.updateUser(oldName, newName);
    }

    @GetMapping
    public User findByUsername(@RequestParam String username) {
        return userService.findByUsername(username);
    }

    @GetMapping("/findAll")
    public List<User> findAll() {
        return userService.findAll();
    }

    @DeleteMapping
    public void deleteUser(Long id) {
        userService.deleteUser(id);
    }
}
