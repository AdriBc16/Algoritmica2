package org.example.dinamicprog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CoinChange {
//Para que devuelva la soluciones con la menor cantidad de moneda
//Cantitdades especificas de monedas, pasadas como parametro

    static int coinChange(int [] coins,int pos, int amount){
        if(amount == 0){
            return 1;
        }

        if(amount < 0){
            return 0;
        }

        int result = 0;
        for (int i = pos; i < coins.length; i++) {
           result += coinChange(coins,i,amount - coins[i]);
        }

        return result;
    }

    static List<String> coinChange2(int [] coins, int pos, int amount, String solution){
        if(amount == 0){
            return List.of(solution);
        }
        if(amount < 0){
            return Collections.emptyList();
        }

        List<String> result = new ArrayList<>();

        for (int i = pos; i < coins.length; i++) {
            List<String> aux = coinChange2(coins,i,amount - coins[i], solution + " " + coins[i]);
//            if(!aux.isEmpty()){
//                System.out.println("solution: " + solution + " camino " + aux);
//            }
            result.addAll(aux);
        }

        return result;
    }

    static List<String> coinChange3(int[] coins, int[] counts, int pos, int amount, String solution) {
        if (amount == 0) {
            return List.of(solution);
        }
        if (amount < 0) {
            return Collections.emptyList();
        }

        List<String> result = new ArrayList<>();
        for (int i = pos; i < coins.length; i++) {

            if (counts[i] > 0) {
                counts[i]--;

                List<String> aux = coinChange3(coins, counts, i, amount - coins[i], solution + " " + coins[i]);
                result.addAll(aux);

                counts[i]++;
            }
        }
        return result;
    }






    public static void main(String[] args) {
//        int [] coins =  {1,2,3};
//        System.out.println(coinChange(coins,0,4));

//        int [] coins =  {2,5,6};
//        System.out.println(coinChange(coins,0,10));

        int [] coins =  {1,2,3};
        System.out.println(coinChange2(coins,0,4," "));

       // int[] coins = {1, 2, 3};
//        int[] counts = {3, 2, 1};

      //  System.out.println(coinChange3(coins, counts, 0, 4, " "));
    }
}
