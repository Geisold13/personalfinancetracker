package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.Entities.User;

public interface UserService {

    public int getUserCount();

    public void saveUser(User user);

    public String createUserPasswordHash(String password);

}
