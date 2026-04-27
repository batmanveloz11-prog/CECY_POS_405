package Interfaces;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.JSlider;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;


import Entidades.Productos;
import Data.DataProductos;
import javax.swing.event.ChangeEvent;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;

public class PantallaProductos {

	private JFrame frmGestioProductos;
	private JTextField txtCodBarras;
	private JTextField txtNombre;
	private JSlider sldStock;
	private JSlider sldPrecioVenta;
	private JLabel lblValorPrecio;
	private JLabel lblValorStock;
	private JLabel lblStock;
	private JLabel lblPrecioVenta;
	Productos ns= new Productos();
	ArrayList<Productos> listaProducto = new ArrayList<Productos>();
	DefaultTableModel tableModel = new DefaultTableModel();
	int fila = -1;
	private JTable table;
	DataProductos dp = new DataProductos();
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaProductos window = new PantallaProductos();
					window.frmGestioProductos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	public PantallaProductos() {
		initialize();
	}

	private void initialize() {
		frmGestioProductos = new JFrame();
		frmGestioProductos.getContentPane().setBackground(new Color(192, 192, 192));
		frmGestioProductos.setIconImage(Toolkit.getDefaultToolkit().getImage(PantallaProductos.class.getResource("/imagenes/delete.png")));
		frmGestioProductos.setTitle("GESTION PRODUCTOS");
		frmGestioProductos.setBounds(100, 100, 613, 652);
		frmGestioProductos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmGestioProductos.getContentPane().setLayout(null);
		
		JLabel lblGESTIONPRODUCTO = new JLabel("GESTION PRODUCTOS");
		lblGESTIONPRODUCTO.setFont(new Font("Vladimir Script", Font.PLAIN, 14));
		lblGESTIONPRODUCTO.setBounds(222, 10, 175, 40);
		frmGestioProductos.getContentPane().add(lblGESTIONPRODUCTO);
		
		JLabel lblCodBarras = new JLabel("Codigo de barras");
		lblCodBarras.setBounds(59, 65, 99, 12);
		frmGestioProductos.getContentPane().add(lblCodBarras);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(59, 100, 99, 12);
		frmGestioProductos.getContentPane().add(lblNombre);
		
		lblPrecioVenta = new JLabel("Precio venta");
		lblPrecioVenta.setBounds(59, 138, 99, 12);
		frmGestioProductos.getContentPane().add(lblPrecioVenta);
		
		lblStock = new JLabel("Stock");
		lblStock.setBounds(59, 173, 99, 12);
		frmGestioProductos.getContentPane().add(lblStock);
		
		txtCodBarras = new JTextField();
		txtCodBarras.setBounds(199, 62, 96, 18);
		frmGestioProductos.getContentPane().add(txtCodBarras);
		txtCodBarras.setColumns(10);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(199, 97, 96, 18);
		frmGestioProductos.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);
		
		lblValorPrecio = new JLabel("$ 0.0");
		lblValorPrecio.setBounds(413, 138, 45, 25);
		frmGestioProductos.getContentPane().add(lblValorPrecio);
		
		lblValorStock = new JLabel("N: 0.0");
		lblValorStock.setBounds(413, 173, 45, 25);
		frmGestioProductos.getContentPane().add(lblValorStock);
		
		sldPrecioVenta = new JSlider();
		sldPrecioVenta.setBackground(new Color(192, 192, 192));
		sldPrecioVenta.setValue(1);
		sldPrecioVenta.setMinimum(1);
		sldPrecioVenta.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblValorPrecio.setText("$ "+sldPrecioVenta.getValue());
			}
		});
		sldPrecioVenta.setBounds(197, 138, 200, 25);
		frmGestioProductos.getContentPane().add(sldPrecioVenta);
		
		
		sldStock = new JSlider();
		sldStock.setBackground(new Color(192, 192, 192));
		sldStock.setValue(1);
		sldStock.setMinimum(1);
		sldStock.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				lblValorStock.setText("N: "+sldStock.getValue());
			}
		});
		sldStock.setBounds(197, 173, 200, 25);
		frmGestioProductos.getContentPane().add(sldStock);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setIcon(redimensionar(30,30,"/imagenes/add.png"));
		btnAgregar.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnAgregar.setHorizontalTextPosition(SwingConstants.CENTER);
		btnAgregar.setVerticalAlignment(SwingConstants.CENTER);
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (txtCodBarras.getText().length()==0 || txtNombre.getText().length()==0) {
						JOptionPane.showMessageDialog(null, "CAMPOS VACIOS", "ERROR", JOptionPane.ERROR_MESSAGE);
						return;
					}
					Productos p= new Productos(txtCodBarras.getText(),txtNombre.getText(),sldPrecioVenta.getValue(), sldStock.getValue());
					
					if (!p.insertarProducto()) {
						JOptionPane.showMessageDialog(null, "ERROR AL INSERTAR", "ERROR", JOptionPane.ERROR_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(null, "SE INSERTO CORRECTAMENTE", "EXITO!!!!", JOptionPane.QUESTION_MESSAGE, redimensionar(32, 32, "/imagenes/delete.png"));
						limpiar();
					}
				} catch (Exception e2) {
					// TODO: handle exception
					JOptionPane.showMessageDialog(null, "ERROR AL INSERTAR", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnAgregar.setBounds(59, 231, 84, 51);
		frmGestioProductos.getContentPane().add(btnAgregar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 292, 579, 313);
		frmGestioProductos.getContentPane().add(scrollPane);
		
		table = new JTable();
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				fila = table.getSelectedRow();
				ns = listaProducto.get(fila);
				txtCodBarras.setText(ns.getCodigoBarras());
				txtNombre.setText(ns.getNombre());
				sldPrecioVenta.setValue((int) ns.getPrecioVenta());
				sldStock.setValue((int) ns.getStock());
			
			}
		});
		scrollPane.setViewportView(table);
		tableModel.addColumn("NOMBRE");
		tableModel.addColumn("CODIGO DE BARRAS");
		tableModel.addColumn("PRECIO VENTA");
		tableModel.addColumn("STOCK");
		
		scrollPane.setViewportView(table);
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (txtCodBarras.getText().length()==0 || txtNombre.getText().length()==0) {
						JOptionPane.showMessageDialog(null, "CAMPOS VACIOS", "ERROR", JOptionPane.ERROR_MESSAGE);
						return;
					}
					if (fila!= -1) {
						ns.setCodigoBarras(txtCodBarras.getText());
						ns.setNombre(txtNombre.getText());
						ns.setPrecioVenta(sldPrecioVenta.getValue());
						ns.setStock(sldStock.getValue());
					
						if (!ns.actualizarProductos()) {
							JOptionPane.showMessageDialog(null, "ERROR AL ACTUALIZAR", "ERROR", JOptionPane.ERROR_MESSAGE);
						} else {
							fila =-1;
							limpiar();
							cargarProductos();
							JOptionPane.showMessageDialog(null, "SE ACTUALIZO CORRECTAMENTE", "EXITO!!!!", JOptionPane.QUESTION_MESSAGE, redimensionar(32, 32, "/imagenes/delete.png"));
							
						}
					} else {
						JOptionPane.showMessageDialog(null, "FALTA SELECCIONAR PRODUCTO", "ERROR!!!!",JOptionPane.QUESTION_MESSAGE, redimensionar(32, 32, "/imagenes/delete.png"));
					}
				} catch (Exception e2) {
					// TODO: handle exception
					JOptionPane.showMessageDialog(null, "ERROR AL ACTUALIZAR", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnActualizar.setIcon(redimensionar(30,30,"/imagenes/edit.png"));
		btnActualizar.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnActualizar.setVerticalAlignment(SwingConstants.CENTER);
		btnActualizar.setHorizontalTextPosition(SwingConstants.CENTER);
		btnActualizar.setBounds(153, 231, 84, 51);
		frmGestioProductos.getContentPane().add(btnActualizar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if (fila!= -1) {
						int opcion= JOptionPane.showConfirmDialog(null, "estas seguro de eliminar producto??", "ELIMINAR PRODUCTO",JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
						
						if(opcion==0) {
							if (ns.eliminarProducto()) {
								limpiar();
								cargarProductos();
								JOptionPane.showMessageDialog(null, "SE ELIMINO CORRECTAMENTE", "EXITO!!!!",JOptionPane.QUESTION_MESSAGE, redimensionar(32, 32, "/imagenes/delete.png"));
							} else {
								JOptionPane.showMessageDialog(null, "ERROR AL ELIMINAR", "ERROR", JOptionPane.ERROR_MESSAGE);
							}
						}
					} else {
						JOptionPane.showMessageDialog(null, "FALTA SELECCIONAR PRODUCTO", "ERROR!!!!",JOptionPane.QUESTION_MESSAGE, redimensionar(32, 32, "/imagenes/delete.png"));
					}
				} catch (Exception e2) {
					// TODO: handle exception
					JOptionPane.showMessageDialog(null, "ERROR AL ELIMINAR", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnEliminar.setIcon(redimensionar(30,30,"/imagenes/delete.png"));
		btnEliminar.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnEliminar.setVerticalAlignment(SwingConstants.CENTER);
		btnEliminar.setHorizontalTextPosition(SwingConstants.CENTER);
		btnEliminar.setBounds(247, 231, 84, 51);
		frmGestioProductos.getContentPane().add(btnEliminar);
		cargarProductos();
		limpiar();
	}


	
	
	
	public void cargarProductos() {
		while(tableModel.getRowCount()>0)tableModel.removeRow(0);
		listaProducto=dp.cargarProducto();
		for (Productos p : listaProducto) {
			tableModel.addRow( new Object[] {p.getNombre(),p.getCodigoBarras(),p.getPrecioVenta(),p.getStock()});
		}
		table.setModel(tableModel);
	}
	public Icon redimensionar(int w, int h, String ruta) {
		ImageIcon icono = new ImageIcon(PantallaProductos.class.getResource(ruta));
		Image imagenOriginal = icono.getImage();
		Image imagenEscalada = imagenOriginal.getScaledInstance(w, h, Image.SCALE_SMOOTH);
		ImageIcon iconRedimensionado = new ImageIcon(imagenEscalada);
		return iconRedimensionado;
	}
	public void limpiar() {
		txtCodBarras.setText("");
		txtNombre.setText("");
		sldPrecioVenta.setValue(0);
		sldStock.setValue(0);
		fila = -1;
		// this.setVisible(false);
	}
}
