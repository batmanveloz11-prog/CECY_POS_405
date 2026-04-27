package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	Connection nx= null;
	
	public Connection conexion() {
		try {
			nx=DriverManager.getConnection("jdbc:mysql://localhost/pos_sistema","root","");
			//.out.println("LIKE");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return nx;
	}
	public static void main(String[]args) {
		Conexion ns = new Conexion();
		ns.conexion();
	}
}
