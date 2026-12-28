package EjercicioOpcional2;

public class Persona {
	
	/*atributos:
	 * Nombre
		Edad
		DNI
		sexo (H hombre, M mujer)
		peso
		No queremos que se accedan directamente a ellos.
		 Piensa que modificador de acceso es el más adecuado, también su tipo.
		  Si quieres añadir algún atributo puedes hacerlo.
		
		Por defecto, todos los atributos menos el DNI serán valores por defecto según su tipo 
		(0 números, cadena vacía para String, etc.). Sexo sera hombre por defecto, usa una constante para ello.
	 */

	private String nombre="";
	private int edad=0;
	private String dni;
	private char sexo='h';
	private double peso=0.0;
	private static final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";
	
	/*
	 * Se implantaran varios constructores:

		Un constructor por defecto.
		Un constructor con el nombre, edad y sexo, el resto por defecto.
		Un constructor con todos los atributos como parámetro.
	 */
	
	public Persona () {
		//por defecto
	}
	
	public Persona (String nombre,int edad,char sexo) {
		this.nombre=nombre;
		this.edad=edad;
		this.sexo=sexo;
	}
	
	public Persona (String nombre,int edad,String dni,char sexo,double peso) {
		this.nombre=nombre;
		this.edad=edad;
		this.dni=generaDNI();
		this.sexo=sexo;
		this.peso=peso;
	}
	
	/*Los métodos que se implementaran son:

		calcularIMC(): calculara si la persona esta en su peso ideal (peso en kg/(altura^2 en m)), 
		si esta fórmula devuelve un valor menor que 20, la función devuelve un -1, 
		si devuelve un número entre 20 y 25 (incluidos), significa que esta por debajo de su peso ideal 
		la función devuelve un 0  y si devuelve un valor mayor que 25 significa que tiene sobrepeso, la función devuelve un 1. 
		Te recomiendo que uses constantes para devolver estos valores.
		
		esMayorDeEdad(): indica si es mayor de edad, devuelve un booleano.
		
		comprobarSexo(char sexo): comprueba que el sexo introducido es correcto. Si no es correcto, sera H. No sera visible al exterior.
		
		toString(): devuelve toda la información del objeto.
		
		generaDNI(): genera un número aleatorio de 8 cifras, genera a partir de este su número su letra correspondiente. 
		Este método sera invocado cuando se construya el objeto. Puedes dividir el método para que te sea más fácil. No será visible al exterior.
		
		Métodos set de cada parámetro, excepto de DNI.*/
	
	//getters:
	public String getNombre() {
		return this.nombre;
	}
	public int getEdad() {
		return this.edad;
	}
	public String getDni() {
		return this.dni;
	}
	public char getSexo() {
		return this.sexo;
	}
	public double getPeso() {
		return this.peso;
	}
	
	//setters:
		public void setNombre(String nombre) {
			this.nombre=nombre;
		}
		public void setEdad(int edad) {
			this.edad=edad;
		}
		public void setSexo(char sexo) {
			this.sexo=sexo;
		}
		public void setPeso(double peso) {
			this.peso=peso;
		}

	//metodo mayor de edad:
		public boolean esMayordeEdad() {
			if(edad>=18) {
				return true; 
			}else {
				return false;
			}
		}
	
	//metodo sexo:
		private char comprobarSexo(char sexo) {
			char t=Character.toUpperCase(sexo);
			if (t == 'H'||t == 'M'||t == 'O') {
				return t;
			}else {
				return 'H';
			}
		}
		
	//metodo toString:
		
		public String toString() {
			return "Nombre:"+nombre+" //Edad:"+edad+" //DNI:"+dni+" //Sexo:"+sexo+" //Peso:"+peso;
		}
		
	//metodo DNI:
		private String generaDNI() {
			int num=(int)(Math.random()*90000000)+10000000;
			char letra=LETRAS.charAt(num%23);
			return ""+num+letra;
			
		}
		
		
}
