package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.DaoFactory;
import modelo.dao.CategoriaDao;
import modelo.dao.ProductoDao;

import java.io.IOException;

import dto.Categoria;
import dto.Producto;

/**
 * Servlet implementation class ProductoServlet
 */
@WebServlet("/producto")
public class ProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ProductoDao productoDao;
	
	//nuevo
	private CategoriaDao categoriaDao;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ProductoServlet() {
		super();
		// TODO Auto-generated constructor stub
		DaoFactory daoFactory = DaoFactory.getDaoFactory(DaoFactory.DB_MYSQL);
		productoDao = daoFactory.getProductoDao();
		//nuevo
		categoriaDao = daoFactory.getCategoriaDao();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String accion = request.getParameter("accion") != null ? request.getParameter("accion") : "listar";

		switch (accion) {
		case "nuevo":
			request.setAttribute("producto", new Producto());
			//nuevo
			request.setAttribute("categorias", categoriaDao.listar());
			request.getRequestDispatcher("producto/formulario.jsp").forward(request, response);

			break;

		case "editar":
			int id = Integer.valueOf(request.getParameter("id"));
			request.setAttribute("producto", productoDao.obtener(id));
			//nuevo
			request.setAttribute("categorias", categoriaDao.listar());
			request.getRequestDispatcher("producto/formulario.jsp").forward(request, response);
			break;

		case "eliminar":
			productoDao.eliminar(Integer.valueOf(request.getParameter("id")));
			response.sendRedirect("producto");
			break;

		default:
			//Nuevo
			String tipoBusqueda = request.getParameter("tipoBusqueda") != null ? request.getParameter("tipoBusqueda") : "nombre";
			String valorBusqueda = request.getParameter("valorBusqueda") != null ? request.getParameter("valorBusqueda") : "";
			//nuevo: para mostrar lista, if con sysout
			/*
			if(descripcion == null) {
				descripcion = "";
			}*/
			
			System.out.println("tipoBusqueda: " + tipoBusqueda);
			System.out.println("valorBusqueda: " + valorBusqueda);
			
			request.setAttribute("lista", productoDao.listar(tipoBusqueda, valorBusqueda));
			request.getRequestDispatcher("producto/lista.jsp").forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = request.getParameter("id").isEmpty() ? 0 : Integer.parseInt(request.getParameter("id"));
		String nombre = request.getParameter("nombre");
		Double precioCompra = Double.valueOf(request.getParameter("precioCompra"));
		Double precioVenta = Double.valueOf(request.getParameter("precioVenta"));
		Double stock = Double.valueOf(request.getParameter("stock"));
		String estado = request.getParameter("estado");
		
		//nuevo
		Integer idCategoria = Integer.parseInt(request.getParameter("idCategoria"));

		Producto producto = new Producto();
		producto.setIdProducto(id);
		producto.setNombre(nombre);
		producto.setPrecioCompra(precioCompra);
		producto.setPrecioVenta(precioVenta);
		producto.setStock(stock);
		producto.setEstado(estado);
		
		//nuevo
		Categoria categoria = new Categoria();
		categoria.setIdCategoria(idCategoria);
		producto.setCategoria(categoria);

		if (id > 0) {
			productoDao.actualizar(producto);
		} else {
			productoDao.insertar(producto);
		}
		response.sendRedirect("producto");
	}

}
