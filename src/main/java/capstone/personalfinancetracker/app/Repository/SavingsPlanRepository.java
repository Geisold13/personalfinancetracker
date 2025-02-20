package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.SavingsPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SavingsPlanRepository extends JpaRepository<SavingsPlan, Long> {
}
