package Data;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Conexion.Conexion;

import Entidades.Productos;

public class DataProductos {
	Conexion c = new Conexion();
	
	public boolean insertarProducto(Productos p) {
		PreparedStatement ps = null;
		try {
			ps = c.conexion().prepareStatement("INSERT INTO productos VALUES(null,?,?,?,?)");
			ps.setString(1, p.getCodigoBarras());
			ps.setString(2, p.getNombre());
			ps.setDouble(3, p.getPrecioVenta());
			ps.setInt(4, p.getStock());
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
	public ArrayList<Productos> cargarProducto(){
		PreparedStatement ps= null;
		ResultSet rs = null;
		ArrayList<Productos> lista = new ArrayList<Productos>();
		try {
			ps= c.conexion().prepareStatement("SELECT * FROM productos");
			rs=ps.executeQuery();
			while(rs.next()) {
				Productos p = new Productos(rs.getInt(1),rs.getString(2),rs.getString(3), rs.getDouble(4), rs.getInt(5));
				lista.add(p);
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lista;
	}
	public boolean eliminarProducto(Productos p) {
		PreparedStatement ps = null;
		try {
			ps=c.conexion().prepareStatement("DELETE FROM productos WHERE id_producto=?");
			ps.setInt(1, p.getIdProductos());
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	public boolean actualizarProductos(Productos p) {
		PreparedStatement ps = null;
		try {
			ps = c.conexion().prepareStatement("UPDATE productos SET codigo_barra=?,nombre=?,precio_venta=?,stock_actual=? WHERE id_producto=?");
			ps.setString(1, p.getCodigoBarras());
			ps.setString(2, p.getNombre());
			ps.setDouble(3, p.getPrecioVenta());
			ps.setInt(4, p.getStock());
			ps.setInt(5, p.getIdProductos());
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

}
