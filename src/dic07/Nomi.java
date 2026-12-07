package dic07;
import java.util.ArrayList;
import java.util.Scanner;
public class Nomi {
	
	ArrayList<String> nomi = new ArrayList<String>();
	
	Scanner input = new Scanner(System.in);
	
	public void inserisciNomi() {
		
		String nome = "";
		
		while (!nome.equals("stop")) {
			
			System.out.print("Inserisci un nome: ");
			nome = input.nextLine();
			
			if (!nome.equals("stop")) {
			    nomi.add(nome);
			}
		}
	}
	public void stampaLista() {

	    for (String nome : nomi) {

	    	System.out.println("* " + nome);

	    }

	}

}
