import java.util.Scanner;

public class SumaDiagonal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[][] m = {{1,2,3},{4,5,6},{7,8,9}};
        int suma = 0;
        for (int i = 0; i < 3; i++) {
            suma += m[i][i];
        }
        System.out.println("La suma de la diagonal es: " + suma);

	}

}
