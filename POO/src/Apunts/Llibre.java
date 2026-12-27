package Apunts;

public class Llibre {
	
	//atributs:
	private String titol;
	private String autor;
	private int numPag;
	
	
	//constructor
	public Llibre(String titol,String autor,int numPag) {
		this.autor=autor;
		this.titol=titol;
		this.numPag=numPag;
	}
	
	//metode
	public void mostraDades() {
		System.out.println(titol);
		System.out.println(autor);
		System.out.println(numPag);
	}
	
	
	//getter (només per utilitzar el valor en el main)
	public int getNumPag() {
		return numPag;
	}
	
	//setter (per modificarne el contingut)
	public void setNumPag(int numPag) {
		if(numPag>0) {
			this.numPag=numPag;
		}else {
			System.out.println("El número de pàgines ha de ser superior a 0.");
		}
		
	}
	
	
}
