package org.example.util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    public static int leerInt() {

        while (true) {

            try {

                return Integer.parseInt(
                        sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Ingrese un número válido:");
            }
        }
    }
}
