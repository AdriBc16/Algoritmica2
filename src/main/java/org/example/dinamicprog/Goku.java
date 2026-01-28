package org.example.dinamicprog;

import java.util.Arrays;

public class Goku {
    public static int goku(char[][] tablero, int i, int j) {
        int N = tablero.length;
        int M = tablero[0].length;

        if (i >= N || j >= M) {
            return 0;
        }

        if (tablero[i][j] == 'F') {
            return 0;
        }

        if (i == N - 1 && j == M - 1) {
            return 1;
        }


        int camino = 0;
        camino += goku(tablero, i, j + 1);
        camino += goku(tablero, i + 1, j);

        return camino;
    }




    public static void main(String[] args) {
        char[][] tablero = {
                {'.', 'F', '.', '.'},
                {'.', '.', '.', 'F'},
                {'.', 'F', '.', '.'},

        };

//        char[][] tablero = {
//                {'.', '.', 'F'},
//                {'.', '.', '.'},
//                {'.', 'F', '.'},
//
//        };



        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }


        System.out.println(goku(tablero,0,0));

    }
}
