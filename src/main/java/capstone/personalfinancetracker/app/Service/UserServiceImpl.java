package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Exception.EmailAlreadyExistsException;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * This method is responsible for creating a user and calling createPasswordHash method to create bcrypt password before saving user
     * @param user - current user being created
     */
    public void createUser(User user) {

        String password = user.getUserPassword();
        String hashedPassword = createUserPasswordHash(password);
        user.setUserPassword(hashedPassword);

        userRepository.save(user);
    }

    public void saveUser(User user) {
        userRepository.save(user);
    }

    public void updateUser(User user) {
        userRepository.save(user);
    }

    public void deleteUser(User user) {
        userRepository.delete(user);
    }

    public void deleteAllUsers() {
        userRepository.deleteAll();
    }

    public int getUserCount() {
        return (int) userRepository.count();
    }

    public boolean isEmailUnique(String email) {
        // returns the negation, because we want
        // true if email is unique, and false if its a duplicate
        return !userRepository.existsByUserEmail(email);
    }

    /**
     * This method is responsible for creating a bcrypt password from a user entered password
     * @param password - password provided by user
     * @return - returns encrypted password
     */
    public String createUserPasswordHash(String password) {
        return bCryptPasswordEncoder.encode(password);
    }

    public boolean isPasswordValid(String password, String hashedPassword) {
        return bCryptPasswordEncoder.matches(password, hashedPassword);

    }

    /**
     *
     * @param user current user being validated
     * @return true, if user provided email is unique, false if otherwise.
     */
    @Override
    public boolean validateUserCreation(User user) {

        // Saves current user email into a String
        // Uses a getter to retrieve the email
        String userEmail = user.getUserEmail();

        // Conditional checks if email is unique by calling isEmailUnique helper method
        if (isEmailUnique(userEmail)) {
            // if true, saves user using saveUser method, and return true
            createUser(user);
            return true;
        } else {
            // if email already exists, returns false
            return false;
        }
    }

    @Override
    public boolean validateUserLogin(User user) {

        String userEmail = user.getUserEmail();
        String userPassword = user.getUserPassword();

        try {
            User foundUser = userRepository.findByUserEmail(userEmail);

            String hashedPassword = foundUser.getUserPassword();

            return isPasswordValid(userPassword, hashedPassword);

        } catch (Exception e) {
            System.out.println("No user found with user email " + userEmail);
            return false;
        }





    }
}
