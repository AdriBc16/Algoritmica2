package org.example.theorynumber;

import java.util.*;

public class NroEspecial {

    public static int ordenarDesc(int nro, int k) {
        int c = 0;
        String numeroStr = String.valueOf(nro);
        char[] digitos = numeroStr.toCharArray();

        Arrays.sort(digitos);



        String result = "";
        for (int i = digitos.length - 1; i >= 0; i--) {
            result = result + digitos[i];
            c++;
        }
        if(c !=k){
            while(c < k){
                result = result + 0;
                c++;
            }
        }

        return Integer.parseInt(result);
    }

    public static int invertir(int nro) {
        int result = 0;
        while (nro > 0) {
            int r = nro % 10;
            result = result * 10 + r;
            nro /= 10;
        }
        return result;
    }



    public static int nroEspecial(int k) {
        int nro = 0;
        int result = 0;
        boolean flag = false;
        List<Integer> lista = new ArrayList<>();

        if(k == 2){
            nro = 12;
        }else if(k == 3){
            nro = 297;
        }else if(k == 4){
            nro = 1234;
        }else if(k == 5){
            nro = 12345;
        }


        while(!flag){
            result = ordenarDesc(nro,2) - invertir(ordenarDesc(nro,2));
            if(lista.contains(result)){
                flag = true;
            }
            lista.add(result);
            nro = result;
        }



        return result;
    }



    public static void main(String[] args) {
        //System.out.println(ordenarDesc(9,2));

        System.out.println(nroEspecial(5));
        System.out.println(nroEspecial(4));
        System.out.println(nroEspecial(3));
        System.out.println(nroEspecial(2));
    }
}
