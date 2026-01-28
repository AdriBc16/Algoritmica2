package org.example.dinamicprog;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class MaxBeneficio {
    private int beneficios;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Beneficio máximo: ").append(beneficios).append("\nArtículos:\n");
        for (Article a : solucion) {
            sb.append(a).append("\n");
        }
        return sb.toString();
    }




    private List<Article> solucion;
}

