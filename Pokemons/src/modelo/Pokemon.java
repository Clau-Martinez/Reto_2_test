package modelo;

public class Pokemon {

	private int id;
	private String nombre;
	private int idTipo;
	private String descripcion;

	public Pokemon(int id, String nombre, int idTipo, String descripcion) {
		this.id = id;
		this.nombre = nombre;
		this.idTipo = idTipo;
		this.descripcion = descripcion;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getIdTipo() {
		return idTipo;
	}

	public void setIdTipo(int idTipo) {
		this.idTipo = idTipo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	@Override
	public String toString() {
		return "Pokemon [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + "]";
	}

}
