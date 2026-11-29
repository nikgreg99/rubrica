package it.turing.repository;

import it.turing.model.Person;

import java.util.List;

public interface PersonRepository {

    List<Person> findAll();

    void save(Person person);

    void update(Person oldPerson, Person updatedPerson);

    void delete(Person person);


}
