package org.example.theorynumber;

import java.util.ArrayList;
import java.util.List;

public class CoeficientesBi {

    public static List<Integer> coeficienteBinomiales(int n){
        List<Integer> lista = new ArrayList<>();
        int k = 1;
        int temp = 1;
        int a = 1;

        if(n == 0){
            lista.add(1);
        }else{
            int acum = n /(n*k);
            lista.add(acum);

            while(n > 0){
                temp *= n;
                a *= k;

                acum = temp / a ;
                lista.add(acum);
                n --;
                k++;
            }
        }


        return lista;
    }

    public static void pascal(int niveles) {
        for (int i = 0; i < niveles; i++) {
            // espacios para centrar
            for (int j = 0; j < niveles - i; j++) {
                System.out.print(" ");
            }
            // generar la fila con tu método
            List<Integer> fila = coeficienteBinomiales(i);
            for (int num : fila) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println(coeficienteBinomiales(8));
        System.out.println(coeficienteBinomiales(7));
        pascal(8);
    }
}
