package org.example.Euclides;


public class EuclidesExt {

    public static int euclidesMcd(int a, int b){
        int res = a % b;

        if(res == 0){
           return b;
        }

        return euclidesMcd(b, res);
    }

    public static Result identBenzout(int a, int b){
        int r = a % b;

        if(r == 0){
            return null;
        }

        Result result = identBenzout(b, r);
        if(result == null)
            return new Result(r,1, - a/b);

        int x = result.getY();
        int y = -( a/ b) * result.getY() + result.getX();
        return new Result(result.getMcd(),x,y);
    }

    public static Result identBenzoutInvertido(int a, int b) {
        if (b > a) {
            Result res = identBenzoutInvertido(b, a);
            return new Result(res.getMcd(), res.getY(), res.getX());
        }

        int r = a % b;

        if (r == 0) {
            return new Result(b, 0, 1); // mcd=b, x=0, y=1
        }

        Result result = identBenzoutInvertido(b, r);

        int x = result.getY();
        int y = result.getX() - (a / b) * result.getY();

        return new Result(result.getMcd(), x, y);
    }


    public static int inversoMultiplicativo(int a, int m) {
        //System.out.println(String.format("a: %s, m: %s", a, m));
        int x;
        if (a > m) {
            Result bezout = EuclidesExt.identBenzout(a, m);
            x = bezout.getX();
        } else {
            Result bezout = EuclidesExt.identBenzout(m, a);
            x = bezout.getY();
        }
        if (x < 0)
            x = (x % m + m) % m; // ajuste necesario ya que operador % no soporta negativos
        return x;
    }



    // Aplicar el mod tmb para la exponenciacion iterativa









    public static void main(String[] args) {
        //System.out.println(euclidesMcd(1275,270));
        System.out.println(identBenzout(17,12));
        System.out.println(identBenzout(195,75));
        System.out.println(identBenzoutInvertido(75,195));
    }
}
