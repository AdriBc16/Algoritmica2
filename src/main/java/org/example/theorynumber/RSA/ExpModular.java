package org.example.theorynumber.RSA;

public class ExpModular {

    public static int expModularIt(int a, int e, int m) {
        int extra = 1;
        while (e > 1) {
            if (e % 2 == 1)
                extra = (extra * a) % m;

            a = (a * a) % m;
            e = e / 2;
        }
        return (a * extra) % m;
    }

    public static void main(String[] args) {
        System.out.println(expModularIt(2, 8, 6)); // output: 4
        System.out.println(expModularIt(2, 11, 6)); // output: 2
        System.out.println(expModularIt(7, 100, 11)); // output: 1
        System.out.println(expModularIt(4, 185, 7)); // output: 2
    }
}

