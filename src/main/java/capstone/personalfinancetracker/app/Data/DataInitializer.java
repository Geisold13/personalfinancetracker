package capstone.personalfinancetracker.app.Data;

import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        userRepository.deleteAll();

        if (userRepository.count() == 0) {

            User user = new User("Gage", "Eisold", "joemomma123@gmail.com", "13131414");
            userRepository.save(user);
        }
    }
}
