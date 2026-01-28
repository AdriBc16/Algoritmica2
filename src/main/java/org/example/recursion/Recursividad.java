package org.example.recursion;

/**
 * Recursividad
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class Recursividad {

    void ejemploRecursivo(int valor) {
        if (valor == 0) // caso base
            return;

        ejemploRecursivo(valor - 1);
    }

    int funcionRecursiva(int valor) {
        if (valor == 1) // caso base
            return 1;

//        funcionRecursiva(valor - 1);
//        return valor;
//        return funcionRecursiva(valor - 1);
        return valor + funcionRecursiva(valor - 1);
    }

    long factorialRec(long n) {
        if (n == 1 || n == 0)
            return 1;
        return n * factorialRec(n - 1);
    }

    long fibonacciRec(int n , long [] memo) {

        if (n == 1 || n == 2)
            return 1;

        if (memo[n] > 0){
            return memo[n];
        }

        System.out.println("f(" + n + ")");
        long value = fibonacciRec(n - 1,memo) + fibonacciRec(n - 2, memo);
        memo[n] = value;

        return value;
    }

    public static void main(String[] args) {
        Recursividad rec = new Recursividad();
        rec.funcionRecursiva(10);
        rec.ejemploRecursivo(10);

        //System.out.println(rec.factorialRec(4));


        System.out.println(rec.fibonacciRec(8, new long[9])); // 40, 46, 92
    }

}
