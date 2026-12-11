package se.iths.madeleine.laboration3del2.service;

import jakarta.transaction.Transactional;
import se.iths.madeleine.laboration3del2.model.Person;
import se.iths.madeleine.laboration3del2.model.Task;
import se.iths.madeleine.laboration3del2.repository.PersonRepository;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class Service {

    private PersonRepository personRepository;

    public Service(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public Person savePerson() {
        String firstName = IO.readln("Write first name");
        if (firstName.isBlank()) {
            IO.println("You have to write something");
            return null;
        }
        String lastName = IO.readln("Write last name");
        if (lastName.isBlank()) {
            IO.println("You have to write something");
            return null;
        }
        String yearOfBirthInput = IO.readln("Write year of birth");
        int yearOfBirth;
        try {
            yearOfBirth = Integer.parseInt(yearOfBirthInput);
        } catch (NumberFormatException e) {
            IO.println("You didn´t chose a valid year of birth");
            return null;
        }
        String monthOfBirthInput = IO.readln("Write month of birth");
        int monthOfBirth;
        try {
            monthOfBirth = Integer.parseInt(monthOfBirthInput);
        } catch (NumberFormatException e) {
            IO.println("You didn´t choose a valid month of birth");
            return null;
        }
        String dayOfBirthInput = IO.readln("Write day of birth");
        int dayOfBirth;
        try {
            dayOfBirth = Integer.parseInt(dayOfBirthInput);
        } catch (NumberFormatException e) {
            IO.println("You didn´t choose a valid day of birth");
            return null;
        }
        LocalDate dob;
        try {
            dob = LocalDate.of(yearOfBirth, monthOfBirth, dayOfBirth);
            if (dob.isAfter(LocalDate.now())) {
                IO.println("Date of birth cannot be in the future");
                return null;
            }
        } catch (DateTimeException e) {
            IO.println("Not valid date");
            return null;
        }
        String incomeInput = IO.readln("Write income");
        Double income;
        try {
            income = Double.parseDouble(incomeInput);
        } catch (NumberFormatException e) {
            IO.println("You didn´t choose a valid income");
            return null;
        }
        if (!Double.isFinite(income) || income < 0) {
            IO.println("You didn´t choose a valid income");
            return null;
        }
        Person person = new Person(firstName, lastName, dob, income);
        return personRepository.save(person);
    }

    public void showPersons() {
        List<Person> persons = personRepository.findAll();
        if (persons.isEmpty()) {
            IO.println("No persons saved");
        } else {
            for (Person person : persons) {
                IO.println(person);
            }
        }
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
    public Person retrievePerson(int id) {
        Optional<Person> person = personRepository.findById(id);
        if (person.isPresent()) {
            Person actualPerson = person.get();
            IO.println(actualPerson);
            List<Task> tasks = actualPerson.getTasks();
            if (tasks.isEmpty()) {
                IO.println("Person has no tasks");
            } else {
                for (Task task : tasks) {
                    IO.println(task);
                }
            }
            return actualPerson;
        } else {
            IO.println("Could not find person");
            return null;
        }
    }

    @Transactional
    public void deletePerson() {
        int id;
        String idInput = IO.readln("Write person id");
        try {
            id = Integer.parseInt(idInput);
        } catch (NumberFormatException e) {
            IO.println("You have to write a number");
            return;
        }
        Optional<Person> person = personRepository.findById(id);
        if (person.isPresent()) {
            personRepository.deleteById(id);
            IO.println("Person successfully deleted");
        } else {
            IO.println("Could not find person");
        }
    }
}
