package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // this abstract method will help check whether an email a user provides when signing up
    // already exists in the database
    boolean existsByUserEmail(String email);


    User findByUserEmail(String email);
}
