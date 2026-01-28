package org.example.Tareas;

import java.util.ArrayList;
import java.util.List;

public class FactoresYBases {

    public static List<Factor> f(int n) {
        int count = 0;
        boolean flag = false;
        int p = 2;
        List<Factor> list = new ArrayList<>();

        while (!flag) {

            if (n == 1) {
                flag = true;
            }

            if (n % p == 0) {
                count++;
                n /= p;
            } else {
                list.add(new Factor(p, count));
                p++;
                count = 0;
            }
        }

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getE() == 0) {
                list.remove(i);
                i--;
            }
        }


        return list;
    }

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

    public static double totiente(int n) {
        List<Factor> list = f(n);
        List<Integer> expo = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            expo.add(list.get(i).getP());
        }

        double res = n;
        for (int i = 0; i < expo.size(); i++) {
            int temp = expo.get(i);
            res *= (1 - (1.0 / temp)); // ahora sí se hace división real
        }


        return (int) res;
    }

    public static void main(String[] args) {
        //System.out.println(f(87));
        System.out.println(totiente(11));
    }
}
