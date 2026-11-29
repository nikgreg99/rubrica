package it.turing.model;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class Person {

    private String firstName;
    private String lastName;
    private String address;
    private String telephone;
    private Integer age;
}
