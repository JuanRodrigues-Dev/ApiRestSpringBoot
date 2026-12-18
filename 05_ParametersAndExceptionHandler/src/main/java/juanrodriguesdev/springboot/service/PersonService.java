package juanrodriguesdev.springboot.service;

import juanrodriguesdev.springboot.model.Person;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.logging.Logger;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class PersonService {
    private final AtomicLong counter = new AtomicLong();

    private Logger logger = Logger.getLogger(PersonService.class.getName());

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
}
