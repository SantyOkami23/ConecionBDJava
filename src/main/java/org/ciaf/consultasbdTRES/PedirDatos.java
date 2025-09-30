package org.ciaf.consultasbdTRES;


import java.util.Scanner;

public class PedirDatos {
    private static final Scanner sc = new Scanner(System.in);

    public static String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public static int pedirEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Por favor ingrese un número válido: ");
            sc.next(); // descartar entrada inválida
        }
        int numero = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        return numero;
    }



    public static double pedirDecimal(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.print("Por favor ingrese un número decimal válido: ");
            sc.next();
        }
        double numero = sc.nextDouble();
        sc.nextLine();
        return numero;
    }

}

