package dic07;
import java.util.ArrayList;
import java.util.Scanner;
public class Nomi {
	
	ArrayList<String> nomi = new ArrayList<String>();
	
	Scanner input = new Scanner(System.in);
	
	public void inserisciNomi() {
		
		System.out.print("Inserisci un nome: ");
	    String nome = input.nextLine();
		
		while (!nome.equals("stop")) {
			
			 nomi.add(nome);

		     System.out.print("Inserisci un nome: ");
		     nome = input.nextLine();
		}
	}
	public void stampaLista() {

	    for (String nome : nomi) {

	    	System.out.println("* " + nome);

	    }

	}

}
