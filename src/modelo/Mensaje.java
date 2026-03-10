package modelo;

import java.util.Scanner;

public class Mensaje {

	private static final int CLAVE = 15; // Desplazamiento fijo de 33 posiciones, es una constante
	private String texto;
	private String textoCifrado;

	public Mensaje() { // Constructor vacío

	}

// Getters y Setters

	public String getTexto() {
		return texto;
	}

	public void setTexto(Scanner leer) {
		boolean valido = false;
		String texto = "";

		while (!valido) {
			System.out.println("Introduzca el mensaje a cifrar: "); // depuracion, que no esté vacío el mensaje
			texto = leer.nextLine();
			if (texto.isEmpty()) {
				System.err.println("El mensaje no puede estar vacío. Por favor, inténtelo de nuevo.");
			} else {
				valido = true;
			}
		}
		this.texto = texto;
	}

	public String cifrar() {
		StringBuilder mensajeCifrado = new StringBuilder();
		char[] letras = texto.toCharArray();
		String patron = "[A-Za-z]";

		for (char letra : letras) {
			if (Character.toString(letra).matches(patron)) {
				mensajeCifrado.append(cifrarLetra(letra));
			} else {
				mensajeCifrado.append(letra);
			}
		}
		
		 textoCifrado = mensajeCifrado.toString();
		return "El mensaje cifrado es: " + mensajeCifrado;
	}

	public char cifrarLetra(char letra) {
		char letraCifrada;
		if (Character.isUpperCase(letra)) {
			 letraCifrada = (char) ((letra + CLAVE -65) %26 + 65); //Las letras mayúsculas comienzan en 65 en la tabla ASCII
			return letraCifrada;
		} else {
			 letraCifrada = (char) ((letra + CLAVE -97) %26 + 97);  //Las letras minúsculas comienzan en 97 en la tabla ASCII
			return letraCifrada;									//Por lo que se resta 97 o 65 respectivamente para que obligatoriamente esté en el rango permitido
		}
	}
	
	public String descifrar() {
		if (textoCifrado == null) {
			return "No hay mensaje cifrado para descifrar.";
		}
		
		
		StringBuilder mensajeDescifrado = new StringBuilder();
		char[] letras = textoCifrado.toCharArray();
		String patron = "[A-Za-z]";

		for (char letra : letras) {
			if (Character.toString(letra).matches(patron)) {
				mensajeDescifrado.append(descifrarLetra(letra));
			} else {
				mensajeDescifrado.append(letra);
			}
		}
		return "El mensaje descifrado es: " + mensajeDescifrado;
	}
	
	
	public char descifrarLetra(char letra) {
		char letraDescifrada;
		if (Character.isUpperCase(letra)) {
			 letraDescifrada = (char) ((letra - CLAVE -65 + 26) %26 + 65); //Se suma 26 para evitar resultados negativos
			return letraDescifrada;
		} else {
			 letraDescifrada = (char) ((letra - CLAVE -97 + 26) %26 + 97); //Se suma 26 para evitar resultados negativos
			return letraDescifrada;
		}
	}
}
