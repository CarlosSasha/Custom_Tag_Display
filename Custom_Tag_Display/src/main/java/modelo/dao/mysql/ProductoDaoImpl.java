package modelo.dao.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import dto.Categoria;
import dto.Producto;
import modelo.dao.ProductoDao;
import modelo.db.ConnectionMySQL;

public class ProductoDaoImpl implements ProductoDao {

	@Override
	public List<Producto> listar(String tipoBusqueda, String valorBusqueda) {

		// List<Producto> Productos = List.of();
		List<Producto> productos = new ArrayList<>();

		Connection connection = null;
		CallableStatement statement = null;

		ResultSet rs = null;

		try {
			connection = ConnectionMySQL.getConnection();
			//nuevo
			statement = connection.prepareCall("{ call sp_listar_productos(?, ?)}");
			statement.setString(1, tipoBusqueda);
			statement.setString(2, valorBusqueda);

			rs = statement.executeQuery();

			while (rs.next()) {
				Producto producto = new Producto();
				producto.setIdProducto(rs.getInt("id_producto"));
				producto.setNombre(rs.getString("producto"));
				producto.setPrecioCompra(rs.getDouble("precio_compra"));
				producto.setPrecioVenta(rs.getDouble("precio_venta"));
				producto.setStock(rs.getDouble("stock"));
				producto.setEstado(rs.getString("estado"));
				producto.setFechaCreacion(rs.getDate("fecha_creacion"));
				producto.setFechaModificacion(rs.getDate("fecha_modificacion"));
				
				//instanciar Categoria
				Categoria categoria = new Categoria();
				categoria.setIdCategoria(rs.getInt("id_categoria"));
				categoria.setNombre(rs.getString("categoria"));
				
				producto.setCategoria(categoria);
				
				productos.add(producto);

			}

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			ConnectionMySQL.close(rs);
			// ConnectionMySQL.close(statement);
			ConnectionMySQL.close(connection);
		}

		return productos;
	}

	@Override
	public Producto obtener(int idProducto) {
		Producto producto = null;

		Connection connection = null;
		CallableStatement statement = null;
		ResultSet rs = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_obtener_producto(?)}");
			statement.setInt(1, idProducto);

			rs = statement.executeQuery();

			if (rs.next()) {
				producto = new Producto();
				producto.setIdProducto(rs.getInt("id_producto"));
				producto.setNombre(rs.getString("producto"));
				producto.setPrecioCompra(rs.getDouble("precio_compra"));
				producto.setPrecioVenta(rs.getDouble("precio_venta"));
				producto.setStock(rs.getDouble("stock"));
				producto.setEstado(rs.getString("estado"));
				producto.setFechaCreacion(rs.getDate("fecha_creacion"));
				producto.setFechaModificacion(rs.getDate("fecha_modificacion"));

				//instanciar Categoria
				Categoria categoria = new Categoria();
				categoria.setIdCategoria(rs.getInt("id_categoria"));
				categoria.setNombre(rs.getString("categoria"));
				
				producto.setCategoria(categoria);
				
			}

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			ConnectionMySQL.close(rs);
			// ConnectionMySQL.close(statement);
			ConnectionMySQL.close(connection);
		}
		return producto;
	}

	@Override
	public boolean insertar(Producto producto) {
		boolean respuesta = false;

		Connection connection = null;
		CallableStatement statement = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_insertar_producto(?,?,?,?,?,?)}");
			statement.setString(1, producto.getNombre());
			statement.setDouble(2, producto.getPrecioCompra());
			statement.setDouble(3, producto.getPrecioVenta());
			statement.setDouble(4, producto.getStock());
			statement.setString(5, producto.getEstado());
			statement.setInt(6, producto.getCategoria().getIdCategoria());
			
			

			respuesta = statement.execute();

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			// ConnectionMySQL.close(statement);
			ConnectionMySQL.close(connection);
		}
		return respuesta;
	}

	@Override
	public boolean actualizar(Producto producto) {
		boolean respuesta = false;

		Connection connection = null;
		CallableStatement statement = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_actualizar_producto(?,?,?,?,?,?,?)}");

			statement.setInt(1, producto.getIdProducto());
			statement.setString(2, producto.getNombre());
			statement.setDouble(3, producto.getPrecioCompra());
			statement.setDouble(4, producto.getPrecioVenta());
			statement.setDouble(5, producto.getStock());
			statement.setString(6, producto.getEstado());
			statement.setInt(7, producto.getCategoria().getIdCategoria());

			respuesta = statement.execute();

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			// ConnectionMySQL.close(statement);
			ConnectionMySQL.close(connection);
		}
		return respuesta;
	}

	@Override
	public boolean eliminar(int idProducto) {
		boolean respuesta = false;

		Connection connection = null;
		CallableStatement statement = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_eliminar_producto(?)}");

			statement.setInt(1, idProducto);

			respuesta = statement.execute();

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			// ConnectionMySQL.close(statement);
			ConnectionMySQL.close(connection);
		}
		return respuesta;
	}

}
