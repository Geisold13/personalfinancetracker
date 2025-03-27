package capstone.personalfinancetracker.app.Data;

import capstone.personalfinancetracker.app.Entities.Role;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import capstone.personalfinancetracker.app.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;

    @Autowired
    public DataInitializer(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) throws Exception {

        if (userService.getUserCount() == 0) {
            String userPassword = "13131414";
            String userPasswordHash = userService.createUserPasswordHash(userPassword);
            User user = new User("Gage", "Eisold", "joemomma123@gmail.com", userPasswordHash, Role.USER);
            userService.saveUser(user);
        }
    }
}
