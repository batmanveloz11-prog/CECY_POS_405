package Entidades;

import Data.DataProductos;

public class Productos {
	int idProductos;
	String codigoBarras, nombre;
	double precioVenta;
	int stock;
	DataProductos da= new DataProductos();
	public Productos() {
		super();
	}
	public Productos(String codigoBarras, String nombre, double precioVenta, int stock) {
		super();
		this.codigoBarras = codigoBarras;
		this.nombre = nombre;
		this.precioVenta = precioVenta;
		this.stock = stock;
	}
	public Productos(int idProductos, String codigoBarras, String nombre, double precioVenta, int stock) {
		super();
		this.idProductos = idProductos;
		this.codigoBarras = codigoBarras;
		this.nombre = nombre;
		this.precioVenta = precioVenta;
		this.stock = stock;
	}
	
	public int getIdProductos() {
		return idProductos;
	}
	public void setIdProductos(int idProductos) {
		this.idProductos = idProductos;
	}
	public String getCodigoBarras() {
		return codigoBarras;
	}
	public void setCodigoBarras(String codigoBarras) {
		this.codigoBarras = codigoBarras;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecioVenta() {
		return precioVenta;
	}
	public void setPrecioVenta(double precioVenta) {
		this.precioVenta = precioVenta;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	@Override
	public String toString() {
		return "Productos [idProductos=" + idProductos + ", codigoBarras=" + codigoBarras + ", nombre=" + nombre
				+ ", precioVenta=" + precioVenta + ", stock=" + stock + "]";
	}
	public boolean insertarProducto() {
		// TODO Auto-generated method stub
		return da.insertarProducto(this);
	}
	public boolean eliminarProducto() {
		return da.eliminarProducto(this);
	}

	public boolean actualizarProductos() {
		// TODO Auto-generated method stub
		return da.actualizarProductos(this);
	}
	
}
