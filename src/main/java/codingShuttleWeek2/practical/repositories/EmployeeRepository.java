package codingShuttleWeek2.practical.repositories;

import codingShuttleWeek2.practical.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

}
