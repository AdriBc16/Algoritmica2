package org.example.theorynumber;

public class ExRapida {


    //Hacer un nros elevado a un exponente recursivamente por ejemplo 2^8
    //Si el exponente es impar, se divide y se toma la parte entera, el resultado se multplica por la base una vez

    public static int expBinariaRecursiva(int n , int e){
        int result = 1;

        if(e <= 1){
            return n;
        }

        if(e % 2 == 1){
            result *= n;
        }

        result *= expBinariaRecursiva(n * n,e/2);

        return result ;
    }

    public static long expBinariaIte(int a , int n){
        long extra = 1;
        while(n > 1){
            if(n % 2 == 1){
                extra *= a;
            }

            a *= a;
            n /= 2;

        }

        return a * extra;
    }

    //Coeficiente Binomial, hacer

    public static void main(String[] args) {
        System.out.println(expBinariaRecursiva(2,8));
        System.out.println(expBinariaIte(2,14));
    }
}
