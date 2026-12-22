package EjercicioOpcional1;

public class Cuenta {
	
	//atributos:
	String titular;
	double cantidad;
	
	//constructor Titular (obligatorio)
	public Cuenta(String titular) {
		this.titular = titular; 
		}
	
	//constructor cantidad (opcional)
	public Cuenta(String Titular,double cantidad) {
		this.cantidad=cantidad;
	}
	
	
	//getters:
	public double getCantidad() {
		return this.cantidad;
	}
	
	//setters:
	public void setTitular(String titular) {
		this.titular=titular;
	}
	public void setCantidad(double cantidad) {
		this.cantidad=cantidad;
	}
	
	public String toString() {
		return "Cuenta [Titular:"+titular+",cantidad:"+cantidad+"]";
	}
	
	//metodos:
	
	public void Ingresar(double ingresar) {
		//sumar un valor a cantidad
		
		if (ingresar>=0) {
			double total=cantidad+ingresar;
			System.out.println("Ahora mismo dispone de "+total+"€.");
		}else {
		}
	}
	
	public void Retirar(double retirar) {
		//restar un valor a cantidad
		double total=cantidad-retirar;
		if (total<=0) {
			total=0;
			System.out.println("Ahora mismo dispone de "+total+"€.");
		}else {
			System.out.println("Ahora mismo dispone de "+total+"€.");
		}
	}
		
		
	

}
