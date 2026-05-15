import java.util.Scanner;

public class Invertir {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        int[] num = new int[5];
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Ingresa número " + (i+1) + ": ");
            num[i] = sc.nextInt();
        }
        System.out.println("Orden inverso:");
        for (int i = 4; i >= 0; i--) {
            System.out.print(num[i] + " ");
        }

	}

}
