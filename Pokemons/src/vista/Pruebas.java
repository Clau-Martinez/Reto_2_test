package vista;

import java.util.ArrayList;

import controlador.ControladorBD;
import modelo.Pokemon;
import modelo.Tipo;

public class Pruebas {

	public static void main(String[] args) {
		ControladorBD controlador = new ControladorBD("pokemondb");
		controlador.iniciarConexion();
		ArrayList<Tipo> tipos = controlador.obtenerTipos();
		for (int i = 0; i < tipos.size(); i++) {
			System.out.println(tipos.get(i).getNombre());
		}
		ArrayList<Pokemon> pokemons = controlador.obtenerPokemonsTipo(7);
		System.out.println("--------");
		for (int i = 0; i < pokemons.size(); i++) {
			System.out.println(pokemons.get(i).getNombre());
		}

	}

}
