package dic07;

public class TavolaPitagorica {

	public static void main(String[] args) {
	
		for (int i = 1; i <= 10; i++) {
			
			for (int j = 1; j <= 10; j++) {	
				// facendo così aggiungiamo gli spazi necessari per allineare i numeri
				if (i * j < 10) {
				    System.out.print("   " + i * j);
				}
				else if (i * j < 100) {
				    System.out.print("  " + i * j);
				}
				else {
				    System.out.print(" " + i * j);
				}
			}
			System.out.println(); 
		}
	}

}
