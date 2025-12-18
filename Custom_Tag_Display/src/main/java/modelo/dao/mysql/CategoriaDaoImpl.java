package modelo.dao.mysql;

import java.util.*;
import java.sql.*;

import dto.Categoria;
import modelo.dao.CategoriaDao;
import modelo.db.ConnectionMySQL;

public class CategoriaDaoImpl implements CategoriaDao {

	@Override
	public List<Categoria> listar() {

		// List<Categoria> Productos = List.of();
		List<Categoria> categorias = new ArrayList<>();

		Connection connection = null;
		CallableStatement statement = null;

		ResultSet rs = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_listar_categorias()}");

			rs = statement.executeQuery();

			while (rs.next()) {
				Categoria categoria = new Categoria();
				categoria.setIdCategoria(rs.getInt("id_categoria"));
				categoria.setNombre(rs.getString("nombre"));
				categoria.setFechaCreacion(rs.getDate("fecha_creacion"));
				categoria.setFechaModificacion(rs.getDate("fecha_modificacion"));

				categorias.add(categoria);

			}

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			ConnectionMySQL.close(rs);
			// ConnectionMySQL.close(statement);
			ConnectionMySQL.close(connection);
		}

		return categorias;
	}

	/*
	@Override
	public Categoria obtener(int idProducto) {
		Categoria categoria = null;

		Connection connection = null;
		CallableStatement statement = null;
		ResultSet rs = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_obtener_producto(?)}");
			statement.setInt(1, idProducto);

			rs = statement.executeQuery();

			if (rs.next()) {
				categoria = new Categoria();
				categoria.setIdProducto(rs.getInt("id_producto"));
				categoria.setNombre(rs.getString("nombre"));
				categoria.setPrecioCompra(rs.getDouble("precio_compra"));
				categoria.setPrecioVenta(rs.getDouble("precio_venta"));
				categoria.setStock(rs.getDouble("stock"));
				categoria.setEstado(rs.getString("estado"));
				categoria.setFechaCreacion(rs.getDate("fecha_creacion"));
				categoria.setFechaModificacion(rs.getDate("fecha_modificacion"));

			}

		} catch (Exception e) {
			e.printStackTrace(System.out);
		} finally {
			ConnectionMySQL.close(rs);
			// ConnectionMySQL.close(statement);
			ConnectionMySQL.close(connection);
		}
		return categoria;
	}

	@Override
	public boolean insertar(Categoria categoria) {
		boolean respuesta = false;

		Connection connection = null;
		CallableStatement statement = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_insertar_producto(?,?,?,?,?)}");
			statement.setString(1, categoria.getNombre());
			statement.setDouble(2, categoria.getPrecioCompra());
			statement.setDouble(3, categoria.getPrecioVenta());
			statement.setDouble(4, categoria.getStock());
			statement.setString(5, categoria.getEstado());
			
			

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
	public boolean actualizar(Categoria categoria) {
		boolean respuesta = false;

		Connection connection = null;
		CallableStatement statement = null;

		try {
			connection = ConnectionMySQL.getConnection();
			statement = connection.prepareCall("{ call sp_actualizar_producto(?,?,?,?,?,?)}");

			statement.setInt(1, categoria.getIdProducto());
			statement.setString(2, categoria.getNombre());
			statement.setDouble(3, categoria.getPrecioCompra());
			statement.setDouble(4, categoria.getPrecioVenta());
			statement.setDouble(5, categoria.getStock());
			statement.setString(6, categoria.getEstado());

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
	*/

}
