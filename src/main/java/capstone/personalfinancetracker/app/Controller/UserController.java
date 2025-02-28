package capstone.personalfinancetracker.app.Controller;

import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController// marks class as a REST controller, will handle HTTP requests and return JSON data
@RequestMapping("/api") // Sets base URL for all endpoints in the controller
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/userdata")
    public void createUser(@RequestBody User user) {

        System.out.println(user.toString());

        userService.saveUser(user);

    }

}
