package principal;
import modelo.*;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mensaje mensaje = new Mensaje();
		boolean salir = false;
		
		mensaje.setTexto(new Scanner(System.in));
		
		System.out.println("Bienvenido al programa de cifrado César");
		
		while (!salir) {
			System.out.println("Seleccione una opción:");
			System.out.println("1. Cifrar el mensaje");
			System.out.println("2. Descifrar el mensaje ");
			System.out.println("0. Salir");
			
			Scanner leer = new Scanner(System.in);
			int opcion = leer.nextInt();
			
			switch (opcion) {
				case 1:
					System.out.println(mensaje.cifrar());
					break;
				case 2:
					System.out.println(mensaje.descifrar());
					break;
				case 0:
					salir = true;
					System.out.println("Gracias por usar el programa de cifrado César. ¡Hasta luego!");
					leer.close();
					break;
				default:
					System.err.println("Opción no válida. Por favor, seleccione una opción válida.");
			}
		}
		
		
	}

}
