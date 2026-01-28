package org.example.theorynumber.RSA;

import java.util.*;

public class EncripRSA {


    //Obtener una lista de los totientes ingresados

    //Busco los nros primos hasta n pero que no dividan n y elijo uno aleatorio
    public static Map<Character, Integer> codesMap = defineMapCodes();

    private static Map<Character, Integer> defineMapCodes() {
        Map<Character, Integer> codesMap = new HashMap<Character, Integer>();

        // Mayusculas
        for (int i = 65; i < 91; i++) {
            codesMap.put((char) i, i - 65);
        }

        // Espacio
        codesMap.put(' ', codesMap.size());

        return codesMap;
    }

    public static Character getKeyByValue(int value) {
        for (Map.Entry<Character, Integer> entry : codesMap.entrySet()) {
            if (entry.getValue() == value) {
                return entry.getKey();
            }
        }
        return 0;
    }

    public static List<Integer> primosMemoresa(int n) {
        List<Integer> list = new ArrayList<>();
        boolean[] primos = new boolean[n + 1];
        for (int i = 2; i < primos.length; i++) {
            primos[i] = true;
        }

        for (int i = 4; i <= n; i = i + 2) {
            primos[i] = false;
        }

        int limit = (int) Math.sqrt(n);
        for (int i = 3; i <= limit; i = i + 2) {
            if (primos[i]) {
                for (int j = i * 2; j <= n; j = j + i) {
                    primos[j] = false;
                }
            }

        }

        for (int i = 0; i < primos.length; i++) {
            if (primos[i]) {
                list.add(i);
            }
        }

        return list;
    }

    private static int getE(int fiN) {
        List<Integer> list = new ArrayList<>();

        list = primosMemoresa(fiN);
        // System.out.println(list);
        for (int i = 0; i < list.size(); i++) {
            if (fiN % list.get(i) == 0) {
                list.remove(i);
                i--;
            }


        }
        // System.out.println(list);

        int random = new Random().nextInt(list.size());
        int result = list.get(random);

        //  System.out.println("E" + result);
        return result;
    }

    public static int euclides(int a, int b) {

        int r = a % b;

        while (r != 0) {
            a = b;
            b = r;
            r = a % b;
        }
        return b;
    }

    public static int inversoM(int a, int m) {
        int x = 0;
        int d = 0;
        boolean flag = false;

        if (euclides(a, m) != 1) {
            return -1;
        }

        while (!flag) {
            d = (a * x) % m;
            if (d == 1) {
                flag = true;
                return x;
            } else {
                x++;
            }

        }

        return -1;
    }
//    private static int getD(int e, int fiN) {
//        int d = inversoM(e,fiN);
//       //System.out.println("D:" + d);
//        return d;
//    }

    private static int getD(int e, int fiN) {
        int k = 0;
        while (true) {
            int numerador = 1 + (k * fiN);
            if (numerador % e == 0) {
                System.out.println("k: " + k);
                return numerador / e;
            }
            k++;
        }
    }

    public static RSA getDatosRSA(int p, int q) {
        int n = p * q;
        int fiN = (p - 1) * (q - 1);

        int e = getE(fiN);
        int d = getD(e, fiN);

        return RSA.builder()
                .p(p)
                .q(q)
                .n(n)
                .fiN(fiN)
                .e(e)
                .d(d)
                .build();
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

    public static String cifrar(String input, RSA rsa) {
        int e = rsa.getE();
        int m = 0;

        int c = 0;
        String C = "";
        for (int i = 0; i < input.length(); i++) {
            m = defineMapCodes().getOrDefault(input.charAt(i), 0);
            c = expModularIt(m, e, rsa.getN());
            C += c + " ";
        }

        return C;
    }

    public static String decifrar(String input, RSA rsa) {
        int d = rsa.getD();
        int n = rsa.getN();
        String M = " ";
        String[] cod = input.split(" ");
        
        for (int i = 0; i < cod.length; i++) {
            String c = cod[i];
            int m = expModularIt(Integer.parseInt(c), d, n);
            M += getKeyByValue(m);


        }


        return M;
    }

    public static void main(String[] args) {

        RSA rsa;

        // rsa = getDatosRSA(5, 11);
        rsa = getDatosRSA(2, 23);
//        String c = cifrar("E", rsa);
//        System.out.println(c);
//
//
//        String descifrado = decifrar("E", rsa);
//        System.out.println(descifrado);

        System.out.println(rsa);
        System.out.println();
        String mensaje = "HOLA MUNDO XYZ";
        String codificado = cifrar(mensaje, rsa);
        System.out.println("cifrar:    " + codificado);
        System.out.println();
        String descifrado = decifrar(codificado, rsa);
        System.out.println("decidrado : " + descifrado);
    }

}

