package unidad03.ejercicios.producto;

public class Producto {
	
	private Long id;
	private String nombre;
	private Double precio;
	private Integer stock;
	
	public Producto() {
		
	}
	
	public Producto(Long id, String nombre, Double precio, Integer stock) {
		setId(id);
		setNombre(nombre);
		setPrecio(precio);
		setStock(stock);
	}
	
	public Long getId() {
		return this.id;
	}
	
	public void setId(Long id) {
		if(id == null || id <= 0) {
			throw new IllegalArgumentException("El id no puede ser nulo ni menor o igual que cero. ");	
		}
		
		this.id = id;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public void setNombre(String nombre) {
		if(nombre == null || nombre.trim().length() < 2) {
			throw new IllegalArgumentException("En nombre no puede ser null, estar vacío ni tener menos de 2 caracteres");
		}
		
		this.nombre = nombre;
	}
	
	public Double getPrecio() {
		return this.precio;
	}
	
	public void setPrecio(Double precio) {
		if(precio == null || precio <= 0.0) {
			throw new IllegalArgumentException("El precio no puede ser null ni menor o igual que 0.0.");
		}
		
		this.precio = precio;
	}
	
	public Integer getStock() {
		return this.stock;
	}
	
	public void setStock(Integer stock) {
		if(stock != null && stock < 0) {
			throw new IllegalArgumentException("El stock no puede ser negativo..");
		}
		
		this.stock = stock;
	}
	
	public void aplicarDescuento(Double porcentaje) {
		if(porcentaje == null || porcentaje < 0.1 || porcentaje > 0.9) {
			throw new IllegalArgumentException("El porcentaje debe situarse entre 0.1 y 0.9.");
		}
		
		this.precio = this.precio * (1-porcentaje);
	}
	
	public void vender(Integer cantidad) {
		if(cantidad == null || cantidad <= 0 ) {
			throw new IllegalArgumentException("La cantidad no puede ser nula o negativa. ");
		}
		if(this.stock == null ) {
			throw new IllegalArgumentException("El stock no está contabilizado. "); 
		}
		if(cantidad > this.stock) {
			throw new IllegalArgumentException("No hay stock suficiente. ");
		}
		
		this.stock -= cantidad;
	}

	@Override
	public String toString() {
		return "Producto [id=" + this.id + ", nombre=" + this.nombre + ", precio=" 
				+ this.precio + " € , stock=" + this.stock + "]";
	}
	
	

}
