package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.Entities.User;

public interface UserService {

    public boolean validateUserCreation(User user);

    public void createUser(User user);

    public void saveUser(User user);

    public void updateUser(User user);

    public void deleteUser(User user);

    public void deleteAllUsers();

    public int getUserCount();

    public boolean isEmailUnique(String email);

    public boolean validateUserLogin(User user);

    public String createUserPasswordHash(String password);
}
