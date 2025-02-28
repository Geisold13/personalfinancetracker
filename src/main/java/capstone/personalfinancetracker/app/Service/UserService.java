package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.Entities.User;

public interface UserService {

    public boolean validateUserCreation(User user);

    public void saveUser(User user);

    public void updateUser(User user);

    public void deleteUser(User user);
}
