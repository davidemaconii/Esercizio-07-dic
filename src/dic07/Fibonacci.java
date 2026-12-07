package dic07;

public class Fibonacci {
	
	public void mostraSequenza() {
	
		int numero1 = 0;
		int numero2 = 1;
		int sum = numero1 + numero2;
		
		System.out.print(numero1 + " ");
		System.out.print(numero2 + " ");
		
		while (sum < 100) {
			
			System.out.print(sum + " ");
			
			numero1 = numero2;
			numero2 = sum;
			sum = numero1 + numero2;
			
		}
	}
}
