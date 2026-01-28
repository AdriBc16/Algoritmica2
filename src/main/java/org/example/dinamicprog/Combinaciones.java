package org.example.dinamicprog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Combinaciones {

    // Función de utilidad para intercambiar dos caracteres en una array de caracteres
    private static void swap(char [] values, int i, int j) {
        char temp = values[i];
        values[i] = values[j];
        values[j] = temp;
    }

    private static void swap(char [] values, long i, long j) {
        char temp = values[(int) i];
        values[(int) i] = values[(int) j];
        values[(int) j] = temp;
    }

    static long factorialRec(long n) {
        if (n == 1 || n == 0)
            return 1;
        return n * factorialRec(n - 1);
    }

    public static void permutaciones(char [] values, int pos){

        if (pos ==  values.length - 1){
            System.out.println("Permutacion: " + Arrays.toString(values));
        }
        for (int i = pos ; i < values.length; i++) {
            swap(values,pos , i );
            permutaciones(values, pos + 1);
            swap(values,pos , i );
        }
    }



    public static void combinaciones(char [] values, int  k , int pos, String acum ){

        if (k == 0){
            System.out.println("Combinaciones: " + acum);
            return;
        }


        for (int i = pos; i < values.length; i++) {
            combinaciones(values, k - 1, i + 1, acum + ' ' + values[i]);

        }
    }

    public static void combinaciones2(char [] values, int  k , int pos, char [] acum ){

        if (k == 0){
            System.out.println("Combinaciones: " + Arrays.toString(acum));
            return;
        }


        for (int i = pos; i < values.length; i++) {
            acum[k - 1] =  values[i];
            combinaciones2(values, k - 1, i + 1, acum);
            acum[k - 1] = ' ';



        }
    }


    public static void main(String[] args) {
        //char [] values = {'A','B','C','D'};
//        permutaciones(values,0);

        char [] values1 = {'1','2','3','4'};
        //combinaciones(values1,2,0,"  ");

        combinaciones2(values1,3,0, new char[3]);
    }



}
