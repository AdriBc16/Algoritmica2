package org.example.dinamicprog;

import java.util.Scanner;

public class PalidromoJuan {


    static String longestPalindrome(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        // Llenar dp
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (i == j) {
                    dp[i][j] = 1;
                } else if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = 2 + (i + 1 <= j - 1 ? dp[i + 1][j - 1] : 0);
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }


        int i = 0, j = n - 1;
        StringBuilder left = new StringBuilder();
        StringBuilder right = new StringBuilder();
        while (i <= j) {
            if (i == j) {
                left.append(s.charAt(i));
                break;
            }
            if (s.charAt(i) == s.charAt(j)) {
                left.append(s.charAt(i));
                right.append(s.charAt(j));
                i++;
                j--;
            } else if (dp[i + 1][j] >= dp[i][j - 1]) {
                i++;
            } else {
                j--;
            }
        }

        return left.toString() + right.reverse().toString();
    }

    static String longestPalindromeR(String s) {
        int n = s.length();
        String[][] memo = new String[n][n];
        return longestPalindromeRec(s, 0, n - 1, memo);
    }

    static String longestPalindromeRec(String s, int i, int j, String[][] memo) {
        if (i > j) return "";
        if (i == j) return "" + s.charAt(i);

        if (memo[i][j] != null) return memo[i][j];

        if (s.charAt(i) == s.charAt(j)) {
            memo[i][j] = s.charAt(i) + longestPalindromeRec(s, i + 1, j - 1, memo) + s.charAt(j);
        } else {
            String left = longestPalindromeRec(s, i + 1, j, memo);
            String right = longestPalindromeRec(s, i, j - 1, memo);
            if (left.length() >= right.length()) {
                memo[i][j] = left;
            } else {
                memo[i][j] = right;
            }
        }

        return memo[i][j];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escriba la entrada:");
        while (sc.hasNextLine()) {
            String s = sc.nextLine();
            System.out.println(longestPalindromeR(s));
        }
        sc.close();
    }
}
