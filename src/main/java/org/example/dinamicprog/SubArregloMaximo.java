package org.example.dinamicprog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubArregloMaximo {

    //Devuelva la suma maxima del grupo en cuestion, es decir que agarre un subconjuto
    public static int sumaMax(int [] values){
        int result = 0;

        for (int i = 0; i < values.length ; i++) {
            int suma = 0;
            for (int j = i; j < values.length ; j++) {
                suma += values[j];
                 result = Math.max(result, suma);
            }
        }
        return result;
    }

    public static int sumaMaxImprimiar(int[] values, int[] imprimir) {
        int result = Integer.MIN_VALUE;


        for (int i = 0; i < values.length; i++) {
            int suma = 0;
            for (int j = i; j < values.length; j++) {
                suma += values[j];
                result = Math.max(result, suma);
            }
        }


        return result;
    }


    public List<Integer> especiales(int nroCasos) {
        List<Integer> lista = new ArrayList<>();

        for (int n = 1; n <= nroCasos; n++) {
            int d = cantDigitos(n);
            int suma = 0;

            // sumamos los dígitos elevados a cada exponente
            for (int k = 1; k <= d; k++) {
                for (int pos = 0; pos < d; pos++) {
                    int dig = digito(n, pos);
                    suma += Math.pow(dig, k);
                }
            }

            if (suma == n) {
                lista.add(n);
            }
        }

        return lista;
    }

    // ---------- Métodos auxiliares asumidos ----------
    // cantidad de dígitos
    public int cantDigitos(int nro) {
        return String.valueOf(nro).length();
    }

    // retorna el dígito en la posición pos (de derecha a izquierda)
    public int digito(int nro, int pos) {
        return (int)(nro / Math.pow(10, pos)) % 10;
    }


    public static void main(String[] args) {

        //int[] values = {-4, 5, 7, -6, 10, -15, 3}; // output: 16
        //int[] values = {-4, 5, -7, -6, 10, -15, 3}; // output: 10
        int[] values = {4, 5, 7, 6, 10, 15, 3}; // output: 50

        //System.out.println(sumaMax(values));
        System.out.println(sumaMaxImprimiar(values,new int[values.length]));
    }
}
