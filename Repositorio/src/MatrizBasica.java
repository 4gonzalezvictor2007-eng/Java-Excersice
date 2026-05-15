import java.util.Scanner;

public class MatrizBasica {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                System.out.print("Valor ["+f+"]["+c+"]: ");
                m[f][c] = sc.nextInt();
            }
        }

	}

}
