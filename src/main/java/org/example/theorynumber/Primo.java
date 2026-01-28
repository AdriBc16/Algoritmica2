package org.example.theorynumber;

import java.util.ArrayList;
import java.util.List;

public class Primo {

    public static boolean isPrimo(int n) {
        if (n == 2) {
            return true;
        }

        if (n % 2 == 0 || n < 2)
            return false;

        int limit = (int) Math.sqrt(n);
        for (int i = 3; i <= limit; i = i + 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static List<Integer> primosMemoresa(int n) {
        List<Integer> list = new ArrayList<>();
        boolean[] primos = new boolean[n + 1];
        for (int i = 2; i < primos.length; i++) {
            primos[i] = true;
        }

        for (int i = 4; i <= n; i = i + 2) {
            primos[i] = false;
        }

        int limit = (int) Math.sqrt(n);
        for (int i = 3; i <= limit; i = i + 2) {
            if (primos[i]) {
                for (int j = i * 2; j <= n; j = j + i) {
                    primos[j] = false;
                }
            }

        }

        for (int i = 0; i < primos.length; i++) {
            if (primos[i]) {
                list.add(i);
            }
        }

        return list;
    }

    public static List<Integer> divisores(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                list.add(i);
            }
        }
        return list;
    }






    public static void main(String[] args) {

//        for (int i = 0; i < 100; i++) {
//            boolean esPrimo = isPrimo(i);
//            System.out.println("" + i + ": " + (esPrimo? "Es primo":"No es primo"));
//        }

        //System.out.println(primosMemoresa(100));
        //System.out.println(divisores(36));
        System.out.println(divisores(36));

    }
}
