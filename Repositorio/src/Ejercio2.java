import java.util.Scanner;
public class Ejercio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Introduce un número positivo: ");
        num = sc.nextInt();
        
        while (num < 0) {
            System.out.print("Error. Debe ser positivo. Intenta de nuevo: ");
            num = sc.nextInt();
        }
        System.out.println("Número aceptado: " + num);
    }


	}


