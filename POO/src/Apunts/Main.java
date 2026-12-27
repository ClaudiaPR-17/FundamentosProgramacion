package Apunts;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Llibre llibre1=new Llibre("La Història Interminable","Michael Ende",540);
		Llibre llibre2=new Llibre("El Senyor dels anells","J.R.R Tolkien",624);

		
		llibre1.mostraDades();
		llibre2.mostraDades();
		
		int total=llibre1.getNumPag()+llibre2.getNumPag();
		
		System.out.println("Total de pàgines:"+total);
		
		llibre1.setNumPag(560);
		System.out.println(llibre1.getNumPag());

		llibre1.setNumPag(0);
		System.out.println(llibre1.getNumPag());
		
		
		Producte producte1=new Producte("Pilota",14.99,4);
		
		producte1.mostraDades();
		
		producte1.setPreu(10);
		
		producte1.vendre(3);
		producte1.vendre(2);
*/
		CompteBancari perfil1=new CompteBancari ("Teo Domènech",20000.50);
		CompteBancari perfil2=new CompteBancari ("Ivy Potter",504.6);
		
		System.out.println("--------PERFIL 1------------");
		System.out.println(perfil1.getSaldo());
		perfil1.ingressar(2000);
		perfil1.retirar(7000);
		System.out.println("--------PERFIL 2------------");
		System.out.println(perfil2.getSaldo());
		perfil2.retirar(600);
		
		
		
	}

}
