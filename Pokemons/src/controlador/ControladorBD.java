package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Pokemon;
import modelo.Tipo;

public class ControladorBD {
	private Connection conexion;
	private String nombreBD;

	// Constructores
	public ControladorBD(String nombreBD) {
		this.nombreBD = nombreBD;
	}

	// Iniciar conexion
	public boolean iniciarConexion() {
		boolean conexionRealizada = false;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			// Parametros para la conexion --> URL, user, pass puede hacer falta el puerto
			// localhost:puerto/
			conexion = DriverManager.getConnection("jdbc:mysql://localhost/" + this.nombreBD, "root", "");
			conexionRealizada = true;
		} catch (ClassNotFoundException e) {
			System.out.println("No se encontró la librería de sqlconnection.jar");
		} catch (SQLException e) {
			System.out.println("no se encontró la BD " + this.nombreBD);
		}

		return conexionRealizada;
	}

	// Cerrar conexion
	public boolean cerrarConexion() {
		boolean Conexioncerrada = false;

		try {
			if (conexion != null && !conexion.isClosed()) {
				conexion.close();
				Conexioncerrada = true;
			}
		} catch (SQLException e) {
			System.out.println("No hay conexion con la BD");
		}

		return Conexioncerrada;
	}

	public ArrayList<Tipo> obtenerTipos() {
		ArrayList<Tipo> tipos = new ArrayList<Tipo>();
		/*
		 * 1.- Definir la query 2.- Procesar los datos 3.- Devolver los datos
		 */

		String query = "SELECT * FROM tipo";
		try {
			Statement consulta = conexion.createStatement();
			ResultSet resultado = consulta.executeQuery(query);

			while (resultado.next()) {
				Tipo nuevoTipo = new Tipo(resultado.getInt(1), resultado.getString(2));
				tipos.add(nuevoTipo);
			}
			consulta.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return tipos;
	}

	public ArrayList<Pokemon> obtenerPokemonsTipo(int idTipo) {
		ArrayList<Pokemon> pokemons = new ArrayList<Pokemon>();
		/*
		 * 1.- Definir la query 2.- Procesar los datos 3.- Devolver los datos
		 */

		String query = "SELECT * FROM pokemon WHERE id_tipo = " + idTipo;
//		System.out.println(query);

		try {
			Statement consulta = conexion.createStatement();
			ResultSet resultado = consulta.executeQuery(query);
			while (resultado.next()) {
				Pokemon nuevoPokemon = new Pokemon(resultado.getInt(1), resultado.getString(2), resultado.getInt(3),
						resultado.getString(4));
				pokemons.add(nuevoPokemon);
			}
		} catch (SQLException e) {

		}
		return pokemons;
	}
}
