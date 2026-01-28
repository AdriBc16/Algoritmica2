package org.example.Strings;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Person
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
@ToString
@AllArgsConstructor
public class Person {

    private String name;

    private int age;

    private List<Travel> travels = new ArrayList<>();

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        List<Person> persons = Arrays.asList(
                new Person("Harving", 20)
                , new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
                , new Person("Scarlet", 20, Arrays.asList(new Travel("Kenia")))
        );

        //Suma de las edades
        Integer edadesSuma = persons.stream().map(x -> x.getAge()).reduce(0,(x,y) -> x+y);
        System.out.println(edadesSuma);
        System.out.println(persons.stream().map(x -> x.getAge()).toList());

        //Cantidad de viajes
        int cantidadViajes =(int)persons.stream().mapToInt(x -> x.getTravels().size()).sum();
        System.out.println(cantidadViajes);

    }
}

