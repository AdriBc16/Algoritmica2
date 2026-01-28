package org.example.dinamicprog;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class Article {

    private String nombre;
    private int espacio;
    private int beneficio;


    @Override
    public String toString() {
        return "Article{" +
                "nombre='" + nombre + '\'' +
                ", beneficio=" + beneficio +
                ", espacio=" + espacio +
                '}';
    }
}