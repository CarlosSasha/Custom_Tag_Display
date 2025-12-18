package modelo;

import modelo.dao.CategoriaDao;
import modelo.dao.ProductoDao;


public abstract class DaoFactory {

	public static final int DB_MYSQL = 1;
	public static final int DB_SQLSERVER = 2;
	public static final int DB_ORACLE = 3;

	public static DaoFactory getDaoFactory(int tipo){
		switch (tipo) {
		case DB_MYSQL:
			return new MysqlDaoFactory();
		case DB_SQLSERVER:
			return null;
		case DB_ORACLE:
			return null;
		default:
			return null; 
		}
	}
	
	public abstract ProductoDao getProductoDao();
	public abstract CategoriaDao getCategoriaDao();
}
