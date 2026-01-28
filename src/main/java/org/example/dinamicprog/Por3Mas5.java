package org.example.dinamicprog;

import java.util.ArrayList;

public class Por3Mas5 {
    //Hacer la version inversa recursiva e iterativa
    public static String por3ms5 (int nro , int acum){
        if(acum == nro){
            return "SI";
        }

        if(acum > nro){
            return "NO";
        }

        String left = por3ms5(nro , acum * 3);

        if(left.equals("SI")){
            return left;
        }

        return por3ms5(nro , acum + 5);
    }



    public static String por3ms5Iterativo(int nro, int acum) {
        ArrayList<Integer> pendientes = new ArrayList<>();
        pendientes.add(acum);

        int i = 0;
        while (i < pendientes.size()) {
            int actual = pendientes.get(i);
            i++;

            if (actual == nro) {
                return "SI";
            }
            if (actual < nro) {
                pendientes.add(actual * 3);
                pendientes.add(actual + 5);
            }
        }

        return "NO";
    }

    public static String por3ms5Inverso(int nro) {
        if (nro == 1) {
            return "SI";
        }
        if (nro < 1) {
            return "NO";
        }


        if (nro % 3 == 0) {
            String resultado = por3ms5Inverso(nro / 3);
            if (resultado.equals("SI")) {
                return "SI";
            }
        }


        return por3ms5Inverso(nro - 5);
    }


  //HACER CON MEMORIA EL POR3MAS5 PARA QUE

    public static String por3mas5Memoria(int nro , int acum, int [] memo) {
        if(acum == nro){
            return "SI";
        }

        if(acum > nro){
            return "NO";
        }

        if(memo[acum] != 0){
            return memo[acum] == 1 ? "SI" : "NO";
        }


        System.out.println("f(" + acum + ")");
        String left = por3mas5Memoria(nro , acum * 3,memo);
        memo[acum] = acum ;
        if(left.equals("SI")){
            return left;
        }

        return por3mas5Memoria(nro , acum + 5, memo);
    }

    public static void main(String[] args) {
        //System.out.println(por3ms5(21,1));
        //System.out.println(por3ms5Iterativo(41,1));
       // System.out.println(por3ms5Inverso(23));
        System.out.println(por3mas5Memoria(16,1,new int[16]));
    }



}
