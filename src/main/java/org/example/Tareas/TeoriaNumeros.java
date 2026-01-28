package org.example.Tareas;

import java.util.*;

public class TeoriaNumeros {

    public static int euclides(int a, int b) {

        int r = a % b;

        while (r != 0) {
            a = b;
            b = r;
            r = a % b;
        }
        return b;
    }

    public static int euclidesRecursivo(int a, int b) {
        int r = a % b;

        if (r == 0) {
            return b;
        }
        return euclidesRecursivo(b, r);

    }

    public static int mcdNnros(int... nros) {
        int r = 0;
        for (int i = 0; i < nros.length; i++) {
            r = euclides(r, nros[i]);

        }

        return r;
    }

    public static int mcm(int a, int b) {
        int m = a * b;
        int d = euclides(a, b);
        return m / d;
    }

    public static int expModularIt(int a, int e, int m) {
        int extra = 1;
        while (e > 1) {
            if (e % 2 == 1)
                extra = (extra * a) % m;

            a = (a * a) % m;
            e = e / 2;
        }
        return (a * extra) % m;
    }

    public static int expRapidaYBinariaRecursiva(int n, int e) {
        int result = 1;

        if (e <= 1) {
            return n;
        }

        if (e % 2 == 1) {
            result *= n;
        }


        result *= expRapidaYBinariaRecursiva(n * n, e / 2);

        return result;
    }


    public static int divisores(int n) {
        List<Integer> list = new ArrayList<>();
        int count = 1;
        while (count < n) {
            if (n % count == 0) {
                list.add(count);
            }
            count++;
        }
        int r = 0;
        for (Integer i : list) {
            r += i;
        }
        return r;
    }


    public static void numerosAmigos(int limite) {
        for (int a = 2; a <= limite; a++) {
            int b = divisores(a);
            if (b > a && b <= limite) {
                if (divisores(b) == a) {
                    System.out.println(a + " y " + b + " son números amigos");
                }
            }
        }
    }

    public static List<Factor> f(int n) {
        int count = 0;
        boolean flag = false;
        int p = 2;
        List<Factor> list = new ArrayList<>();

        while (!flag) {

            if (n == 1) {
                flag = true;
            }

            if (n % p == 0) {
                count++;
                n /= p;
            } else {
                list.add(new Factor(p, count));
                p++;
                count = 0;
            }
        }

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getE() == 0) {
                list.remove(i);
                i--;
            }
        }


        return list;
    }

    public static boolean isPrimo(int n) {
        if (n == 2) {
            return true;
        }

        if (n % 2 == 0 || n < 2)
            return false;

        int limit = (int) Math.sqrt(n);
        for (int i = 3; i <= limit; i = i + 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static int expRapidaR(int base, int exponente, int mod) {
        if (exponente == 0) {
            return 1 % mod;
        }

        int mitad = expRapidaR(base, exponente / 2, mod);
        int resultado = (int) ((long) mitad * mitad % mod);

        if (exponente % 2 != 0) {
            resultado = (int) ((long) resultado * base % mod);
        }

        return resultado;
    }


    public static double totiente(int n) {
        List<Factor> list = f(n);
        List<Integer> expo = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            expo.add(list.get(i).getP());
        }

        double res = n;
        for (int i = 0; i < expo.size(); i++) {
            int temp = expo.get(i);
            res *= (1 - (1.0 / temp));
        }


        return (int) res;
    }


    public static List<Integer> listaTotientes(int n) {
        List<Integer> totientes = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            totientes.add((int) totiente(i));
        }
        return totientes;
    }

    public static boolean isImpar(int n) {
        return n % 2 != 0;
    }

    public static long fermant(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;
        while (exp > 0) {
            if (isImpar(Math.toIntExact(exp))) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp /= 2;
        }
        return result;
    }


    public static int teoremaEuler(int a, int e, int m) {
        int totiente = (int) totiente(m);
        int res = e % totiente;
        int r = expRapidaR(a, res, m);

        return r;
    }

    public static boolean esEspecial(int n) {
        List<Integer> vistos = new ArrayList<>();

        while (n != 1 && !vistos.contains(n)) {
            vistos.add(n);
            n = sumaEsEspecial(n);
        }


        if (n == 1) return true;
        return false;
    }

    private static int sumaEsEspecial(int n) {
        int suma = 0;
        while (n > 0) {
            int digito = n % 10;
            suma += digito * digito;
            n /= 10;
        }
        return suma;
    }




    public static boolean inserccionP(String s, char[][]mult) {
        int cadena = s.length();
        List<Character>[][] matrix = new List[cadena][cadena];

        for (int i = 0; i < cadena; i++) {
            matrix[i][i] = new LinkedList<>();
            matrix[i][i].add(s.charAt(i));
            System.out.println(Arrays.toString(matrix[i][i].toArray()));
        }

        for (int len = 2; len <= cadena; len++) {
            for (int i = 0; i+len-1 < cadena; i++) {
                int j = i+len-1;
                matrix[i][j] = new LinkedList<>();

                for (int k = i; k < j; k++) {
                    for (char L : matrix[i][k]) {
                        for (char R : matrix[k+1][j]) {
                            char res = mult[L-'a'][R-'a'];
                            matrix[i][j].add(res);
                        }
                    }
                }
            }
        }
        return matrix[0][cadena-1].contains('a');
    }




    public static void main(String[] args) {
//        System.out.println(totiente(116));
//        System.out.println(teoremaEuler(4, 185, 7));
//        System.out.println(teoremaEuler(5, 185, 7));
//        System.out.println(teoremaEuler(7, 100, 11));

//        System.out.println(esEspecial(365));
//        System.out.println(esEspecial(2020));

        char[][] m = {{'b', 'b', 'a'}, {'c', 'b', 'a'}, {'a', 'c', 'c'}};
        System.out.println(inserccionP("bacba",m));
       // System.out.println(inserccionP("bbbba",m));


        ;

    }
}
