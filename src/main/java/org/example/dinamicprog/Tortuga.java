package org.example.dinamicprog;

public class Tortuga {
    public static int nutricionTortuga(int[][] m, int i, int j) {
        int N = m.length;
        int M = m[0].length;


        if (i >= N || j >= M) {
            return 0;
        }


        if (i == N - 1 && j == M - 1) {
            return m[i][j];
        }


        int derecha = nutricionTortuga(m, i, j + 1);
        int abajo = nutricionTortuga(m, i + 1, j);


        return m[i][j] + Math.max(derecha, abajo);
    }

    public static boolean comparables(int[] A, int[] B) {
        int i = 0, j = 0;
        boolean AenB = true, BenA = true;

        while (i < A.length && j < B.length) {
            if (A[i] == B[j]) {
                i++;
                j++;
            } else if (A[i] < B[j]) {
                // A tiene un elemento que B no tiene
                AenB = false;
                i++;
            } else {
                // B tiene un elemento que A no tiene
                BenA = false;
                j++;
            }
        }

        // Si A no terminó, quedan elementos extra en A
        if (i < A.length) AenB = false;
        // Si B no terminó, quedan elementos extra en B
        if (j < B.length) BenA = false;

        return AenB || BenA; // comparables si uno contiene al otro
    }

    // Verifica si A y B son exactamente iguales
    public static boolean iguales(int[] A, int[] B) {
        if (A.length != B.length) return false;

        for (int i = 0; i < A.length; i++) {
            if (A[i] != B[i]) return false;
        }
        return true;
    }


    public static void main(String[] args) {
//        int[][] m = {
//                {0, 2, 3, 1},
//                {4, 6, 5, 2},
//                {7, 1, 8, 3},
//                {2, 4, 6, 9}
//        };
        int[][] m = {
                {0, 1, 0, 0},
                {0, 1, 1, 0},
                {0, 1, 1, 0},
                {1, 0, 0, 1}
        };

        int[] A = {1, 2, 3,4};
        int[] B = {1, 2, 3, 4};

        System.out.println("Comparables: " + comparables(A, B)); // true
        System.out.println("Iguales: " + iguales(A, B));

        System.out.println(nutricionTortuga(m, 0, 0));
    }
}
