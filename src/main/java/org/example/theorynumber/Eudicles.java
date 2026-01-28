package org.example.theorynumber;

public class Eudicles {
    public static int euclides(int a, int b) {

        int r = a % b;

        while(r !=0){
            a = b;
            b = r;
            r = a % b;
        }
        return b;
    }


    //56, 20
    public static int mcm(int a, int b){
        int m = a * b;
        int d = euclides(a, b);
        return m/d;
    }

    //Crea un metodo que reciba un int... nros para sacar su mcd
    public static int mcd (int... nros){
        int r = 0;
        for (int i = 0; i < nros.length; i++) {
           r = euclides(r,nros[i]);

        }
        return r;
    }

    public static int expRapidaRecursiva(int n , int e){
        int result = 1;

        if(e <= 1){
            return n;
        }

        if(e % 2 == 1){
            result *= n;
        }


        result *= expRapidaRecursiva(n * n,e/2);

        return result ;
    }

    public static void main(String[] args) {
        System.out.println(euclides(1275,270));
        System.out.println(euclides(9,14));
        System.out.println(mcm(56,20));
        System.out.println(mcd(12,18,24));


    }
}
