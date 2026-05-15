import java.util.Scanner;

public class Busqueda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] datos = {10, 25, 30, 45, 50};
        Scanner sc = new Scanner(System.in);
        System.out.print("Número a buscar: ");
        int buscar = sc.nextInt();
        boolean encontrado = false;

        for (int n : datos) {
            if (n == buscar) {
                encontrado = true;
                break;
            }
        }
        System.out.println(encontrado ? "Valor encontrado" : "Valor no encontrado");
    }

	}


