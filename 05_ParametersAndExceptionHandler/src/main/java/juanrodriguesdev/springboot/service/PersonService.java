package juanrodriguesdev.springboot.service;

import juanrodriguesdev.springboot.model.Person;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class PersonService {
    private final AtomicLong counter = new AtomicLong();

    private Logger logger = Logger.getLogger(PersonService.class.getName());

    public List<Person> findAll() {
        List<Person> persons = new ArrayList<>();
        for(int i = 0; i < 10; i++) {
            Person person = mockPeson(i);
            persons.addLast(person);
        }
        return persons;
    }

    public Person create(Person person) {

        logger.info("Creating one Person!");

        return person;
    }

    public Person update(Person person) {

        logger.info("Updating one Person!");

        return person;
    }

    public void delete(String id) {

        logger.info("Deleting one Person!");

    }



    public Person findById(String  id) {
        logger.info("Finding person with id");

        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Juan");
        person.setLastName("Rodrigues");
        person.setAddress("Carrera 123 # 45-67");
        person.setGender("Masculino");
        return person;
    }
    private Person mockPeson(int i) {
        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Juan" + i);
        person.setLastName("Rodrigues" + i);
        person.setAddress("Carrera " + i + " # 45-67");
        person.setGender("Masculino");
        return person;
    }
}
