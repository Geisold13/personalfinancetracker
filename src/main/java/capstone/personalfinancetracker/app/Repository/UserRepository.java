package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * UserRepository is an interface that extends JpaRepository and helps perform
 * CRUD operations on the table connected to the User Entity.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUserEmail(String email);

    boolean existsByUserEmail(String email);

}
