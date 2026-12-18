package es.mdc.claves;

import javax.swing.JOptionPane;

public class CreacionClavesApp {

	public static void main(String[] args) {
		final int MAX = 10;
		
		// Estructuras necesarias: Dos listas vacías
		String[] usuarios       = new String[MAX];
		@SuppressWarnings("unused")
		String[] clavesCifradas = new String[MAX];
		
		// Pedir usuario y clave
		String usuarioTecleado = 
				JOptionPane.showInputDialog("Usuario:");
		
		boolean encontrado = buscar(usuarios, usuarioTecleado);
		if (!encontrado) {
			// Si el usuario no está, añadir el
			// nombre de usuario y la clave,
			// una vez sea cifrada	
			System.out.println("Añadir "+ usuarioTecleado);
		}
		else {
			JOptionPane.showMessageDialog(
					null,
					"Error",
					"Ese usuario ya existe",
					JOptionPane.ERROR_MESSAGE);
		}

		// Final: Escribir en consola el contenido
		// de las dos listas.
		
		
		// PRUEBAS: Comprobación de que ha funcionado
		// 

	}
	
	private static boolean buscar(String[] lista, String cadena) {
		// TODO
		return false;
	}	

}
