package org.example.webservice_uppgifter_lektion_4;

import org.example.webservice_uppgifter_lektion_4.model.User;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    List<User> users = new ArrayList<>();

    public UserController() {
        users.add(new User(1, "Benny", "123", true));
        users.add(new User(2, "Sara", "abc", true));
        users.add(new User(3, "Jasmin", "321", false));
    }

    @GetMapping("/user/{username}")
    public User user(@PathVariable String username) {

        return new User(0, username, "123", true);
    }

    @GetMapping("/users")
    public List<User> users() {
        return users;
    }

    @DeleteMapping("/users/{id}")
    public User delete(@PathVariable int id) {
        for (User user : users) {
            if (user.id() == id) {
                return users.remove(id);
            }
        }
        return null;
    }
}

