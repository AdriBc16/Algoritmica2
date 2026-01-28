package org.example.dinamicprog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KnapSack {

    public static void combinaciones (char[] values , int pos, String acum){
        for (int i = pos; i < values.length; i++) {
            System.out.println("  " + acum + values[i] + " ");
            combinaciones(values, i + 1,"  " + acum + values[i] + " ");
        }
    }


    public static int mochilaMochila(List<Article> articles , int pos, int espacio, int acum){

        if (espacio == 0){
            return acum;
        }

        if(espacio < 0){
            return -1;
        }

        int result = 0 ;
        for (int i = pos; i < articles.size(); i++) {
           int maxBeneficio =  mochilaMochila(articles, i + 1 ,
                   espacio - articles.get(i).getEspacio(), acum + articles.get(i).getBeneficio());

           result = Math.max(result, maxBeneficio);
        }

        return result;
    }

    //MODIFICAR ESTE ALGORITMO PARA QUE PODAMOS IMPRIMIR EL MAXIMO BENEFICIO Y LOS ARTICULOS DE LA SOLUCION , CON LA CLASE MAXBENEFICIO
    public static MaxBeneficio mochilaArticulos(List<Article> articles , int pos, int espacio, int acum , List<Article> solucion){

        if (espacio == 0){
            return new MaxBeneficio(acum, solucion);
        }

        if(espacio < 0){
            return new MaxBeneficio(-1, new ArrayList<>());
        }

        int result = acum;
        List<Article> mejorSolucion = new ArrayList<>(solucion);
        for (int i = pos; i < articles.size(); i++) {
            Article article = articles.get(i);


            List<Article> nuevaSol = new ArrayList<>(solucion);
            nuevaSol.add(article);

            MaxBeneficio subSol = mochilaArticulos(articles, i + 1,
                    espacio - article.getEspacio(), acum + article.getBeneficio(), nuevaSol);

            // Actualizamos el resultado solo si encontramos un beneficio mayor
            if(subSol.getBeneficios() > result){
                result = subSol.getBeneficios();
                mejorSolucion = subSol.getSolucion();
            }
        }

        return new MaxBeneficio(result, mejorSolucion);
    }





    public static int mochilaIterativa(List<Article> articles, int capacidad) {
        int n = articles.size();
        int[][] dp = new int[n + 1][capacidad + 1];


        for (int i = 1; i <= n; i++) {
            int espacioArticulo = articles.get(i - 1).getEspacio();
            int beneficioArticulo = articles.get(i - 1).getBeneficio();

            for (int w = 0; w <= capacidad; w++) {
                if (espacioArticulo <= w) {

                    dp[i][w] = Math.max(dp[i - 1][w], dp[i - 1][w - espacioArticulo] + beneficioArticulo);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][capacidad];
    }


    public static int mochilaIterativaOpt(List<Article> articles, int capacidad) {
        int[] dp = new int[capacidad + 1];

        for (Article art : articles) {
            int espacio = art.getEspacio();
            int beneficio = art.getBeneficio();

            for (int w = capacidad; w >= espacio; w--) {
                dp[w] = Math.max(dp[w], dp[w - espacio] + beneficio);
            }
        }

        return dp[capacidad];
    }


    public static void main(String[] args) {
        char[] values = {'a','b','c'};
        combinaciones(values,0, "");

        List<Article> articles = Arrays.asList(
                new Article("Aseo", 10, 5)
                , new Article("Osito", 4, 3)
                , new Article("Alimentos", 20, 15)
                , new Article("Video Juegos", 6, 3)
                , new Article("Platos y Cubiertos", 8, 4)
                , new Article("Abrelatas", 1, 1)
                , new Article("Libro", 15, 9)
                , new Article("Telefono", 2, 2)
                , new Article("Encendedor", 6, 3)
                , new Article("Reloj", 5, 3)
                , new Article("Navaja", 10, 4)
                , new Article("Ropa", 10, 7)
        );

        int maxBeneficio = mochilaMochila(articles,0,30, 0 );
        System.out.println(maxBeneficio);
        MaxBeneficio maxBeneficio1 =  mochilaArticulos(articles,0,30, 0 , new ArrayList<>());
        System.out.println(maxBeneficio1);

    }



}
