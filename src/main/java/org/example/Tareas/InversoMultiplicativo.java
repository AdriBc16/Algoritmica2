package org.example.Tareas;

public class InversoMultiplicativo {

    public static int euclides(int a, int b) {

        int r = a % b;

        while(r !=0){
            a = b;
            b = r;
            r = a % b;
        }
        return b;
    }

    public static int inversoM(int a , int m){
        int x = 0;
        int d = 0;
        boolean flag = false;

        if(euclides(a,m) != 1){
            return -1;
        }

        while(!flag){
            d = (a * x) % m ;
            if(d == 1){
                flag = true;
                return x;
            }else{
                x++;
            }

        }

        return -1;
    }




    public static void main(String[] args) {
        System.out.println(inversoM(6,9));
    }
}
