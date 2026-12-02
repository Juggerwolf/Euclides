import java.util.Scanner;

/**
 * Algoritmo de Euclides: calcula el máximo común divisor (MCD) de dos números.
 * Se divide el mayor entre el menor y se repite con el divisor y el resto
 * hasta que el resto es 0. El último divisor es el MCD.
 */
public class Euclides {

    public static int mcd(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        int a = sc.nextInt();
        System.out.print("Introduce el segundo número: ");
        int b = sc.nextInt();

        System.out.println("El MCD de " + a + " y " + b + " es " + mcd(Math.abs(a), Math.abs(b)));

        sc.close();
    }
}