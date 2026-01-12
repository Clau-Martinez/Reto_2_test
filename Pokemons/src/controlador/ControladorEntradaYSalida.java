package controlador;

import java.util.ArrayList;
import java.util.Scanner;

import modelo.Tipo;

public class ControladorEntradaYSalida {

	private Scanner sc;

	// CONSTRUCTOR
	public ControladorEntradaYSalida() {
		sc = new Scanner(System.in);
	}

	public int opcionMenu(ArrayList<Tipo> tipos) {
		int opcionElegida = -1;
		do {
			System.out.println("Introduce el tipo: ");
			String tipoElegido = sc.nextLine();
			int contador = 0;
			boolean encontrado = false;
			while (!encontrado && contador < tipos.size()) {
				if (tipos.get(contador).getNombre().equalsIgnoreCase(tipoElegido)) {
					encontrado = true;
					opcionElegida = contador +1;
				} else
					contador++;
			}
			if (!encontrado) {
				System.out.print("Error, ");
			}
		} while (opcionElegida == -1);
		return opcionElegida;
	}

}
