package org.example.mcm;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MCM {

    public static int[][] memo;
    public static int[][] split;


    public static int minOperaciones(List<Matriz> matrices, int source, int target) {

        if (source == target) return 0;

        if (source + 1 == target)
            return matrices.get(source).getRows() * matrices.get(source).getCols() * matrices.get(target).getCols();

        int minOp = Integer.MAX_VALUE;
        for (int k = source; k < target; k++) {
            int left = minOperaciones(matrices, source, k);
            int right = minOperaciones(matrices, k+1, target);

            int both = matrices.get(source).getRows() * matrices.get(source).getCols()* matrices.get(target).getCols();
            int sum = left + right + both;

            if (sum > 0)
                minOp = Math.min(minOp, sum);
        }
        return minOp;


    }

    static int factorialRec(int n) {
        if (n == 1 || n == 0)
            return 1;
        return n * factorialRec(n - 1);
    }

    public static int cantidadVeces(int n) {
        int numerador = factorialRec(2 * n - 2);
        int denominador = factorialRec(n - 1) * factorialRec(n - 1) * n; 
        return numerador / denominador;
    }


    public static int minOperacionesMemo(List<Matriz> matrices, int source, int target) {
        if (source == target) return 0;

        if (memo[source][target] != -1) return memo[source][target];

        int minOp = Integer.MAX_VALUE;
        int bestK = -1;

        for (int k = source; k < target; k++) {
            int left = minOperaciones(matrices, source, k);
            int right = minOperaciones(matrices, k + 1, target);
            int cost = left + right + matrices.get(source).getRows() * matrices.get(k).getCols() * matrices.get(target).getCols();

            if (cost < minOp) {
                minOp = cost;
                bestK = k;
            }
        }

        memo[source][target] = minOp;
        split[source][target] = bestK;
        return minOp;
    }


    public static String casoMinOper(List<Matriz> matrices, int i, int j) {
        if (i == j) return matrices.get(i).getName();
        int k = split[i][j];
        String left = casoMinOper(matrices, i, k);
        String right = casoMinOper(matrices, k + 1, j);
        return "(" + left + " x " + right + ")";
    }






    public static void main(String[] args) {

        int minOp;

        List<Matriz> matrices = new ArrayList<Matriz>();
//        matrices = Arrays.asList(
//                new Matriz("A", 2, 3)
//                , new Matriz("B", 3, 4)
//                , new Matriz("C", 4, 2)
//        );

        matrices = Arrays.asList(
                new Matriz("A", 2, 3)
                , new Matriz("B", 3, 4)
                , new Matriz("C", 4, 2)
//                , new Matriz("D", 4, 2)
//                , new Matriz("E", 2, 5)
//                , new Matriz("F", 5, 4)
//                , new Matriz("G", 4, 3)
        );

        int n = matrices.size();
        memo = new int[n][n];
        split = new int[n][n];


        for (int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }



        minOp = minOperaciones(matrices, 0, matrices.size() - 1);
        //minOp = minOperacionesMemo(matrices, 0, matrices.size() - 1);
        System.out.println("MinOp " + minOp);

    }
}
