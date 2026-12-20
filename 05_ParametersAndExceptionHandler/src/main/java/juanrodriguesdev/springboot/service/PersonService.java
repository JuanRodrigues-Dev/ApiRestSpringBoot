package juanrodriguesdev.springboot.service;

import juanrodriguesdev.springboot.dtos.PersonDTO;
import juanrodriguesdev.springboot.mapper.ObjectMapper;
import juanrodriguesdev.springboot.model.Person;
import juanrodriguesdev.springboot.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.ArrayList;
import java.util.List;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class PersonService {
    private final AtomicLong counter = new AtomicLong();

    private Logger logger = LoggerFactory.getLogger(PersonService.class.getName());

    @Autowired
    PersonRepository personRepository;

    public List<PersonDTO> findAll() {
        logger.info("Finding all Persons!");
        return ObjectMapper.parseListObjects(personRepository.findAll(),PersonDTO.class);
    }
    public PersonDTO findById(Long  id) {
        logger.info("Finding person with id");
        var entity = personRepository.findById(id)
                .orElseThrow(()-> new ResolutionException("No Records"));
        return ObjectMapper.parseObject(entity, PersonDTO.class);
    }

    public PersonDTO create(PersonDTO person) {
        logger.info("Creating one Person!");
        var entity = ObjectMapper.parseObject(person, Person.class);

        return ObjectMapper.parseObject(personRepository.save(entity), PersonDTO.class);
    }

    public PersonDTO update(PersonDTO person) {
        logger.info("Updating one Person!");
        Person entity = personRepository.findById(person.getId())
                .orElseThrow(()-> new ResolutionException("No Records"));
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());

        return ObjectMapper.parseObject(personRepository.save(entity), PersonDTO.class);
    }

    public void delete(Long id) {

        logger.info("Deleting one Person!");
        Person entity = personRepository.findById(id)
                .orElseThrow(()-> new ResolutionException("No Records"));
        personRepository.delete(entity);
    }




}
