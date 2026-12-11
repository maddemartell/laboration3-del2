package se.iths.madeleine.laboration3del2.service;

import jakarta.transaction.Transactional;
import se.iths.madeleine.laboration3del2.model.Person;
import se.iths.madeleine.laboration3del2.model.Task;
import se.iths.madeleine.laboration3del2.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public Person savePerson(Person person) {

        if (person.getFirstName() == null || person.getFirstName().isBlank()) {
            return null;
        }
        if (person.getLastName() == null || person.getLastName().isBlank()) {
            return null;
        }
        java.time.LocalDate dob = person.getDob();
        if (dob == null || dob.isAfter(LocalDate.now())) {
            return null;
        }
        Double income = person.getIncome();
        if (income == null) {

        } else if (!Double.isFinite(income) || income < 0) {
            return null;
        }
        return personRepository.save(person);
    }

    public List<Person> showPersons() {
        return personRepository.findAll();
    }

    @Transactional
    public boolean addTaskToPerson(int id, Task task) {
        Optional<Person> person = personRepository.findById(id);
        if (person.isPresent()) {
            Person actualPerson = person.get();
            actualPerson.addTask(task);
            return true;
        } else {
            return false;
        }
    }

    @Transactional
    public void retrievePerson(int id) {
        Optional<Person> person = personRepository.findById(id);
        if (person.isPresent()) {
            Person actualPerson = person.get();
            IO.println(actualPerson);
            List<Task> tasks = actualPerson.getTasks();
            if (tasks.isEmpty()) {
                IO.println("This person has no tasks");
            } else {
                for (Task task : tasks) {
                    IO.println(task);
                }
            }
        } else {
            IO.println("Person does not exist");
        }
    }

    @Transactional
    public void deletePerson(int id) {
        Optional<Person> person = personRepository.findById(id);
        if (person.isPresent()) {
            personRepository.deleteById(id);
            IO.println("Person successfully deleted");
        } else {
            IO.println("Person does not exist");
        }
    }
}
