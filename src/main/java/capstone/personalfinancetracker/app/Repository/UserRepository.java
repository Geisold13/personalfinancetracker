package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUserEmail(String email);

}
