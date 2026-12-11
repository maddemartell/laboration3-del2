package se.iths.madeleine.laboration3del2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.madeleine.laboration3del2.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
