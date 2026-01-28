package org.example.Tareas;

public class Fermant {


    public static boolean isImpar(int n) {
        return n % 2 != 0;
    }

    public static long fermant(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;
        while (exp > 0) {
            if (isImpar(Math.toIntExact(exp))) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp /= 2;
        }
        return result;
    }



    public static void main(String[] args) {

       // System.out.println(fermant(5, 115, 116));
        System.out.println(fermant(4, 185, 7));
    }
}

