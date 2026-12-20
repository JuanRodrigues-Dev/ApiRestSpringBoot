package juanrodriguesdev.springboot.repository;

import juanrodriguesdev.springboot.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
