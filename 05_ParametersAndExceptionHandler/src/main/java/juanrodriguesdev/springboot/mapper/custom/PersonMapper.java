package juanrodriguesdev.springboot.mapper.custom;

import juanrodriguesdev.springboot.dtos.v2.PersonDTOv2;
import juanrodriguesdev.springboot.model.Person;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PersonMapper {

    public PersonDTOv2 convertEntityToDTO(Person person){
        PersonDTOv2 personDTO = new PersonDTOv2();
        personDTO.setId(person.getId());
        personDTO.setFirstName(person.getFirstName());
        personDTO.setLastName(person.getLastName());
        personDTO.setBirthDate(new Date());
        personDTO.setAddress(person.getAddress());
        personDTO.setGender(person.getGender());
        return personDTO;
    }
    public Person convertDTOtoEntity(PersonDTOv2 person){
        Person entity = new Person();
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        //entity.setBirthDate(new Date());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
        return entity;
    }
}
