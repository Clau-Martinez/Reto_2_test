package vista;

import java.util.ArrayList;

import controlador.ControladorBD;
import controlador.ControladorEntradaYSalida;
import modelo.Pokemon;
import modelo.Tipo;

public class VistaPrincipal {

	public static ControladorBD controlador;
	public static ControladorEntradaYSalida controladorES;

	public static void main(String[] args) {
		/*
		 * 1.- Mostrar menu 2.- Validar opcion elegida 3.- Mostrar pokemons tipo elegido
		 * 4.- Repetir
		 */
		controlador = new ControladorBD("pokemondb");
		controladorES = new ControladorEntradaYSalida();
		controlador.iniciarConexion();
		mostrarMenu();
		controlador.cerrarConexion();
	}

	public static void mostrarMenu() {
		System.out.println("Tipos: ");
		ArrayList<Tipo> tiposDePokemon = controlador.obtenerTipos();
		for (int i = 0; i < tiposDePokemon.size(); i++) {
			Tipo tipoActual = tiposDePokemon.get(i);
			System.out.println(tipoActual.getIdTipo() + ".- " + tipoActual.getNombre());
		}
		int tipoElegido = controladorES.opcionMenu(tiposDePokemon);
		mostrarPokemonsDeUnTipo(tipoElegido);
	}

	public static void mostrarPokemonsDeUnTipo(int tipo) {
		ArrayList<Pokemon> pokemonsTipoElegido = controlador.obtenerPokemonsTipo(tipo);
		for (int i = 0; i < pokemonsTipoElegido.size(); i++) {
			System.out.println(pokemonsTipoElegido.get(i).getNombre());
		}
	}

}
