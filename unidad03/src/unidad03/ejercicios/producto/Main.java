package unidad03.ejercicios.producto;

public class Main {

	public static void main(String[] args) {

		Producto p1 = new Producto(12L, "Coca-cola (Hacendado)", 1.00, 30); 
		
		p1.aplicarDescuento(0.2);
		p1.vender(1);
		System.out.println(p1);
		
		try {
			p1.setPrecio(-50.0);
		}
		catch(IllegalArgumentException ex) {
			System.out.println(ex.getMessage());
		}
		
		try {
			p1.aplicarDescuento(26.0);
		}
		catch(IllegalArgumentException ex) {
			System.out.println(ex.getMessage());
		}
		
		try {
			p1.vender(60);
		}
		catch(IllegalArgumentException ex) {
			System.out.println(ex.getMessage());
		}
		
	}
	
}
