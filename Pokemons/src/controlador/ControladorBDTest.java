package controlador;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.BeforeClass;
import org.junit.Test;

import modelo.Tipo;

public class ControladorBDTest {
	
	
	
	private static ControladorBD  controlador;
	
		
	
	

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	}

	@Test
	public void constuctorNoValido() {
		controlador =  new ControladorBD ("POKEMONDB");
		assertNotNull(controlador);//objeTO no es nullo
		
	}
	@Test
	public void  constuctorValido () {
		controlador =  new ControladorBD ("POKEMONDB");
		assertNotNull(controlador);//objeto no es nullo
		
	}
	@BeforeClass
	public void  iniciarDeSesionNormal () {
	
		 boolean  estadoConexion = controlador.iniciarConexion();
			assertTrue("La conecion bebera ser exitosa", estadoConexion);
			controlador.cerrarConexion();
			}
	
  public void  iniciarDeSesionBDNoExiste () {
				controlador =  new ControladorBD ("POKEMONDB");
				 boolean  estadoConexion = controlador.iniciarConexion();
					assertFalse(estadoConexion);
					
	}
	public void  iniciarDeSesionNormalYaIniciada () {

		ControladorBD controladorInexistente  =  new ControladorBD ("POKEMONDB");
		 boolean  estadoConexion = controladorInexistente.iniciarConexion();
		assertFalse("La conexiom no debe ser exitosa para una base de datos que no existe",estadoConexion );
		 controlador.cerrarConexion();
		
	}
	public void  cerrarConexion () {
        controlador =  new ControladorBD ("POKEMONDB");
		controlador.cerrarConexion();
			assertTrue(controlador.cerrarConexion());
			
	
	}
	public void  cerrarConexionConConexionYaCerrada () {
		 controlador =  new ControladorBD ("POKEMONDB"); //Cerrar conexiom sin haberla abierto
		
		 assertTrue(controlador.cerrarConexion());
		
	}
	public void  obtenerTiposCorrecto () {
	  controlador =   new ControladorBD ("POKEMONDB");//Suponiendo que el metodp obtener Tipos () devuelee una listade tipos
	  controlador.iniciarConexion();
	  List<Tipo> tipos = controlador.obtenerTipos();
		 assertNull("La lista de tipos no ddebe ser nulla",tipos);

		 	assertFalse("La lista de tipos no debe estar vacia", tipos.isEmpty());
		 		controlador.cerrarConexion();
			}
	

	public void NoCorrecto () {
		fail("Not yet implemented");
	}
		public void  obtenerTiposNull () {
			 
			  List<Tipo> tipos = controlador.obtenerTipos();
				 assertNull("La lista de tipos debe ser nula si no hay conexion",tipos);
				 	controlador.cerrarConexion();
					}
			
		
			public void   obtenerTiposnoHayConexion () {
				fail("Not yet implemented");
			}
				public void  obtenerTiposTodo () {
					fail("Not yet implemented");
				
}
				public void  obtenerListaVacia () {
					fail("Not yet implemented");
				}}