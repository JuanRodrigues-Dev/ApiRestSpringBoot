package juanrodriguesdev.springboot.service;

import juanrodriguesdev.springboot.model.Person;
import juanrodriguesdev.springboot.repository.PersonRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class PersonService {
    private final AtomicLong counter = new AtomicLong();

    private Logger logger = Logger.getLogger(PersonService.class.getName());

    @Autowired
    PersonRepository personRepository;

    public List<Person> findAll() {
        logger.info("Finding all Persons!");
        return personRepository.findAll();
    }
    public Person findById(Long  id) {
        logger.info("Finding person with id");
        return personRepository.findById(id)
                .orElseThrow(()-> new ResolutionException("No Records"));
    }

    public Person create(Person person) {
        logger.info("Creating one Person!");
        return personRepository.save(person);
    }

    public Person update(Person person) {
        logger.info("Updating one Person!");
        Person entity = personRepository.findById(person.getId())
                .orElseThrow(()-> new ResolutionException("No Records"));
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
        return personRepository.save(entity);
    }

    public void delete(Long id) {

        logger.info("Deleting one Person!");
        Person entity = personRepository.findById(id)
                .orElseThrow(()-> new ResolutionException("No Records"));
        personRepository.delete(entity);
    }




}
