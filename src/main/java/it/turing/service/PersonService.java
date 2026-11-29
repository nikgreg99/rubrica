
package it.turing.service;

import it.turing.model.Person;
import it.turing.repository.PersonRepository;

import java.util.List;

public class PersonService {

    private final PersonRepository repository;
    private final List<Person> people;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
        this.people = repository.findAll();
    }

    public List<Person> findAll() {
        return people;
    }

    public void add(Person person) {
        repository.save(person);
        people.add(person);
    }

    public void update(Person oldPerson, Person newPerson) {
        int index = people.indexOf(oldPerson);

        if (index != -1) {
            repository.update(oldPerson, newPerson);
            people.set(index, newPerson);
        }
    }

    public void delete(Person person) {
        if (people.contains(person)) {
            repository.delete(person);
            people.remove(person);
        }
    }
}
