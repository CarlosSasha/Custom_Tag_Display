package modelo;

import modelo.dao.CategoriaDao;
import modelo.dao.ProductoDao;
import modelo.dao.mysql.CategoriaDaoImpl;
import modelo.dao.mysql.ProductoDaoImpl;


public class MysqlDaoFactory extends DaoFactory {

	@Override
	public ProductoDao getProductoDao() {
		// TODO Auto-generated method stub
		return new ProductoDaoImpl();
	}



	@Override
	public CategoriaDao getCategoriaDao() {
		// TODO Auto-generated method stub
		return new CategoriaDaoImpl();
	}

}
