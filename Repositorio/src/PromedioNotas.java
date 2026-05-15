import java.util.Scanner;

public class PromedioNotas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        double[] notas = new double[10];
        double suma = 0;
        
        for (int i = 0; i < 10; i++) {
            System.out.print("Nota alumno " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i];
        }
        System.out.println("El promedio grupal es: " + (suma / 10));

	}

}
