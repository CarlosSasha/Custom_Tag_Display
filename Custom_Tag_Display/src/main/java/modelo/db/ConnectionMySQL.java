package modelo.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConnectionMySQL {

	public static Connection getConnection() {

		Connection connection = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver").getDeclaredConstructor().newInstance();

			String url = "jdbc:mysql://localhost:3306/bd_colegio?useSSL=false&serverTimezone=UTC-5&allowPublicKeyRetrieval=true";
			String user = "root";
			String password = "GtUmUA6Sd4wvwkmC";
			connection = DriverManager.getConnection(url, user, password);

		} catch (Exception e) {

			System.out.println("ERROR conexión: " + e.getMessage());
		}
		return connection;
	}

	public static void close(Connection con) {

		if (con != null) {
			try {

				con.close();

			} catch (SQLException e) {

				System.out.println("Problemas al cerrar la conexión");

			}
		}

	}

	public static void close(ResultSet resultSet) {

		if (resultSet != null) {
			try {

				resultSet.close();

			} catch (SQLException e) {

				System.out.println("Problemas al cerrar la conexión");

			}
		}

	}
}
