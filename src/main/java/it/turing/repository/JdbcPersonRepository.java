package it.turing.repository;

import it.turing.config.DatabaseConfig;
import it.turing.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcPersonRepository implements PersonRepository {

    private final DatabaseConfig databaseConfig;

    public JdbcPersonRepository(DatabaseConfig databaseConfig) {
        this.databaseConfig = databaseConfig;
    }


    @Override
    public List<Person> findAll() {
        String sql = """
                SELECT first_name, last_name, address, telephone, age
                FROM people
                """;

        List<Person> people = new ArrayList<>();

        try (Connection connection = databaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String address = resultSet.getString("address");
                String telephone = resultSet.getString("telephone");
                int age = resultSet.getInt("age");

                people.add(new Person(firstName, lastName, address, telephone, age));
            }

        }
        catch (SQLException ex){
            throw new IllegalStateException("Failed to execute SQL statement", ex);
        }

        return people;
    }


    public void save(Person person) {
        String sql = """
                INSERT INTO people
                (first_name, last_name, address, telephone, age)
                VALUES (?, ?, ?, ?, ?)
                """;

        try(Connection connection = databaseConfig.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ){

            statement.setString(1, person.getFirstName());
            statement.setString(2, person.getLastName());
            statement.setString(3, person.getAddress());
            statement.setString(4, person.getTelephone());
            statement.setInt(5, person.getAge());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Could not save person", e);
        }
    }

    public void update(Person oldPerson, Person updatedPerson) {
        String sql = """
                UPDATE people
                SET first_name = ?, last_name = ?, address = ?,
                telephone = ?, age = ?
                WHERE first_name = ? AND last_name = ?
                AND address = ? AND telephone = ? AND age = ?
        """;

        try (Connection connection = databaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, updatedPerson.getFirstName());
            statement.setString(2, updatedPerson.getLastName());
            statement.setString(3, updatedPerson.getAddress());
            statement.setString(4, updatedPerson.getTelephone());
            statement.setInt(5, updatedPerson.getAge());

            statement.setString(6, oldPerson.getFirstName());
            statement.setString(7, oldPerson.getLastName());
            statement.setString(8, oldPerson.getAddress());
            statement.setString(9, oldPerson.getTelephone());
            statement.setInt(10, oldPerson.getAge());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Error while updating the person", e
            );
        }
    }


    public void delete(Person person) {
        String sql = """
             DELETE FROM people
                WHERE first_name = ? AND last_name = ?
                AND address = ? AND telephone = ? AND age =?
         """;

        try(Connection connection = databaseConfig.getConnection();
            PreparedStatement statement =  connection.prepareStatement(sql)
        ){

            statement.setString(1, person.getFirstName());
            statement.setString(2, person.getLastName());
            statement.setString(3, person.getAddress());
            statement.setString(4, person.getTelephone());
            statement.setInt(5, person.getAge());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Error deleting the person",e);
        }

    }
}
