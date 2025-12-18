package dto;

import java.util.Date;

public class Categoria {
	
	private int idCategoria;

	private String nombre;

	private String estado;

	private Date fechaCreacion;

	private Date fechaModificacion;

	public Categoria() {
		super();
	}

	public Categoria(int idCategoria, String nombre, String estado, Date fechaCreacion, Date fechaModificacion) {
		super();
		this.idCategoria = idCategoria;
		this.nombre = nombre;
		this.estado = estado;
		this.fechaCreacion = fechaCreacion;
		this.fechaModificacion = fechaModificacion;
	}

	public int getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(int idCategoria) {
		this.idCategoria = idCategoria;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	
	

}
