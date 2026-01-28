package org.example.dinamicprog;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class LCS {

    public static void printMatriz(int[][] mat) {
        for (int v = 0; v < mat.length; v++) {
            System.out.print('[');
            for (int h = 0; h < mat[v].length; h++) {
                System.out.print(mat[v][h]);
                if (mat[v].length - 1 == h)
                    System.out.println(']');
                else
                    System.out.print(",");
            }
        }
    }

    public static int lcs(String c1, String c2) {
        int[][] m = new int[c2.length() + 1][c1.length() + 1];
        for (int f = 1; f < m.length; f++) {
            for (int c = 1; c < m[0].length; c++) {
                if (c1.charAt(c - 1) == c2.charAt(f - 1)) {
                    m[f][c] = m[f - 1][c - 1] + 1;
                } else {
                    m[f][c] = Math.max(m[f - 1][c], m[f][c - 1]);
                }
            }
        }

        printMatriz(m);
        return m[m.length - 1][m[0].length - 1];
    }

    public static int[][] lcsMatrix(String c1, String c2) {
        int[][] m = new int[c2.length() + 1][c1.length() + 1];
        for (int f = 1; f < m.length; f++) {
            for (int c = 1; c < m[0].length; c++) {
                if (c1.charAt(c - 1) == c2.charAt(f - 1)) {
                    m[f][c] = m[f - 1][c - 1] + 1;
                } else {
                    m[f][c] = Math.max(m[f - 1][c], m[f][c - 1]);
                }
            }
        }
        return m;
    }


    public static List<String> lcsImprimir(int[][] m, String c1, String c2, int f, int c) {
        List<String> list = new ArrayList<>();
        if (f == 0 || c == 0) {
            list.add(" ");
            return list;
        }


        if (c1.charAt(c - 1) == c2.charAt(f - 1)) {
            List<String> temp = lcsImprimir(m, c1, c2, f - 1, c - 1);
            for (String s : temp) {
                list.add(s + c1.charAt(c - 1));
            }
        } else {
            if (m[f - 1][c] >= m[f][c - 1]) {
                list.addAll(lcsImprimir(m, c1, c2, f - 1, c));
            }
            if (m[f][c - 1] >= m[f - 1][c]) {
                list.addAll(lcsImprimir(m, c1, c2, f, c - 1));
            }
        }


        return list;
    }

    public static List<String> lcsImprimirMemo(int[][] m, String c1, String c2, int f, int c, List<String>[][] memo) {
        if (f == 0 || c == 0) {
            List<String> base = new ArrayList<>();
            base.add("");
            return base;
        }

        if (memo[f][c] != null) {
            return memo[f][c];
        }

        List<String> list = new ArrayList<>();

        if (c1.charAt(c - 1) == c2.charAt(f - 1)) {
            List<String> temp = lcsImprimirMemo(m, c1, c2, f - 1, c - 1, memo);
            for (String s : temp) {
                list.add(s + c1.charAt(c - 1));
            }
        } else {
            if (m[f - 1][c] >= m[f][c - 1]) {
                list.addAll(lcsImprimirMemo(m, c1, c2, f - 1, c, memo));
            }
            if (m[f][c - 1] >= m[f - 1][c]) {
                list.addAll(lcsImprimirMemo(m, c1, c2, f, c - 1, memo));
            }
        }

        memo[f][c] = list; // guardamos el resultado
        return list;
    }


    public static String lcsRec(String c1, String c2, int i, int j) {

        if (i < 0 || j < 0) return "";

        if (c1.charAt(i) == c2.charAt(j)) {

            return lcsRec(c1, c2, i - 1, j - 1) + c1.charAt(i);
        } else {

            String left = lcsRec(c1, c2, i - 1, j);
            String right = lcsRec(c1, c2, i, j - 1);
            return (left.length() >= right.length()) ? left : right;
        }
    }


    public static void main(String[] args) {
        String cadena1, cadena2;

        cadena1 = "ABCBDAB";
        cadena2 = "BDCABA";
//          cadena1 = "ABC";
//          cadena2 = "AB";

        int[][] m = lcsMatrix(cadena2, cadena1);
        @SuppressWarnings("unchecked")
        List<String>[][] memo = new List[m.length][m[0].length];
       // System.out.println(lcs(cadena2,cadena1));
         System.out.println(lcsImprimir(m,cadena2,cadena1,cadena1.length(),cadena2.length()));
       // System.out.println(lcsImprimirMemo(m, cadena2, cadena1, cadena1.length(), cadena2.length(), memo));

        //System.out.println(lcsRec(cadena2, cadena1, cadena2.length() - 1, cadena1.length() - 1));


    }


}
