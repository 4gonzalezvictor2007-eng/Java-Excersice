import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 5;
        System.out.println("Factorial de " + n + " es: " + calcularFactorial(n));
    }

    public static int calcularFactorial(int n) {
        if (n == 0) return 1; // Caso base
        return n * calcularFactorial(n - 1);

	}

}
