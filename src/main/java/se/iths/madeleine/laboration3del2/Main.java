package se.iths.madeleine.laboration3del2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.madeleine.laboration3del2.model.Person;
import se.iths.madeleine.laboration3del2.model.Task;
import se.iths.madeleine.laboration3del2.service.PersonService;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final PersonService personService;

    public Main(PersonService personService) {
        this.personService = personService;
    }

    static void main(String[] args) {
        SpringApplication.run(Main.class, args);  //startar SpringBoot
    }

    @Override
    public void run(String... args) throws Exception {  //en annan run som körs efter main-metoden eftersom vi implementerat CommandLineRunner

        boolean running = true;

        while (running) {
            IO.println("1. Insert person 2. Show persons 3. Add task to person 4. Find by id 5. Delete person 6. Exit");
            String menuChoice = IO.readln("Choose an alternative: ");
            switch (menuChoice) {
                case "1" -> {
                    String firstName = IO.readln("Write first name");
                    if (firstName.isBlank()) {
                        IO.println("You have to enter a first name");
                        continue;
                    }
                    String lastName = IO.readln("Write last name");
                    if (lastName.isBlank()) {
                        IO.println("You have to enter a last name");
                        continue;
                    }
                    String yearOfBirthInput = IO.readln("Write year of birth");
                    int yearOfBirth;
                    LocalDate dob;
                    try {
                        yearOfBirth = Integer.parseInt(yearOfBirthInput);
                    } catch (NumberFormatException e) {
                        IO.println("You have to choose a valid year of birth");
                        continue;
                    }
                    String monthOfBirthInput = IO.readln("Write month of birth");
                    int monthOfBirth;
                    try {
                        monthOfBirth = Integer.parseInt(monthOfBirthInput);
                    } catch (NumberFormatException e) {
                        IO.println("You didn´t choose a valid month of birth");
                        continue;
                    }
                    String dayOfBirthInput = IO.readln("Write day of birth");
                    int dayOfBirth;
                    try {
                        dayOfBirth = Integer.parseInt(dayOfBirthInput);
                    } catch (NumberFormatException e) {
                        IO.println("You didn´t choose a valid day of birth");
                        continue;
                    }
                    try {
                        dob = LocalDate.of(yearOfBirth, monthOfBirth, dayOfBirth);
                    } catch (DateTimeException e) {
                        IO.println("Not valid date of birth");
                        continue;
                    }
                    String incomeInput = IO.readln("Enter income (optional)");
                    Double income = null;
                    if (!incomeInput.isBlank()) {
                        try {
                            income = Double.parseDouble(incomeInput);
                        } catch (NumberFormatException e) {
                            IO.println("You didn´t choose a valid income");
                            continue;
                        }
                    }
                    Person person = personService.savePerson(new Person(firstName, lastName, dob, income));

                    if (person != null) {
                        IO.println("Person successfully saved");
                    } else {
                        IO.println("Person could not be saved");
                    }
                }
                case "2" -> {
                    List<Person> persons = personService.showPersons();
                    if (persons.isEmpty()) {
                        IO.println("No persons found");
                    }
                    for (Person person : persons) {
                        IO.println(person);
                    }
                }
                case "3" -> {
                    int id;
                    String idInput = IO.readln("Enter id for an existing person");
                    try {
                        id = Integer.parseInt(idInput);
                    } catch (NumberFormatException e) {
                        IO.println("You have to enter a number");
                        continue;
                    }
                    String title = IO.readln("Enter title for the task");
                    if (title.isBlank()) {
                        IO.println("You have to enter a title");
                    } else {
                        Task task = new Task();
                        task.setTitle(title);
                        if (personService.addTaskToPerson(id, task)) {
                            IO.println("Task successfully added");
                        } else {
                            IO.println("Person does not exist");
                        }
                    }
                }
                case "4" -> {
                    String idInput = IO.readln("Enter person id");
                    int id;
                    try {
                        id = Integer.parseInt(idInput);
                    } catch (NumberFormatException e) {
                        IO.println("You have to enter a number");
                        continue;
                    }
                    personService.retrievePerson(id);
                }
                case "5" -> {
                    int id;
                    String idInput = IO.readln("Write person id");
                    try {
                        id = Integer.parseInt(idInput);
                    } catch (NumberFormatException e) {
                        IO.println("You have to write a number");
                        continue;
                    }
                    personService.deletePerson(id);
                }
                case "6" -> {
                    IO.println("Exiting the application");
                    running = false;
                }
                default -> IO.println("You have to choose an alternative 1-6");
            }
        }
    }
}
