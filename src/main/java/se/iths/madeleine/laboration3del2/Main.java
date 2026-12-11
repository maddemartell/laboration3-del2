package se.iths.madeleine.laboration3del2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Laboration3Del2Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Laboration3Del2Application.class, args);  //startar SpringBoot
    }

    @Override
    public void run(String... args) throws Exception {  //en annan run som körs efter main-metoden eftersom vi implementerat CommandLineRunner
        //konsolmenyn ska köras härifrån
    }
}
