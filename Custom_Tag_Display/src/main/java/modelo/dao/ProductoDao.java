package modelo.dao;

import java.util.List;

import dto.Producto;

public interface ProductoDao {
	
	//nuevo para dar busqueda
	public List<Producto> listar(String tipoBusqueda, String valorBusqueda);

	public Producto obtener(int idProducto);

	public boolean insertar(Producto producto);

	public boolean actualizar(Producto producto);

	public boolean eliminar(int idProducto);

}
