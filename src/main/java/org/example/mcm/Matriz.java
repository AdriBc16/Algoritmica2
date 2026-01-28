package org.example.mcm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Data
@Setter
@Getter
public class Matriz {

    private String name;
    private int rows;
    private int cols;

}
