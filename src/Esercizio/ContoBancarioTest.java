package Esercizio;

public class ContoBancarioTest {

	public static void main(String[] args) {
		ContoBancario conto = new ContoBancario();
		
		conto.saldo = 2500.00;
		System.out.println("Saldo iniziale: " + conto.saldo + " €");
		
		conto.importo = 750.00;
		conto.versa();
		System.out.println("Versamento: " + conto.importo + " €");
		System.out.println("Saldo aggiornato: " + conto.saldo + " €");
		
		conto.importo  = 1200.00;
		System.out.println("Prelievo: " + conto.importo + " €");
		conto.preleva();
		System.out.println("Saldo aggiornato: " + conto.saldo + " €");
		
		conto.tasso = 3;
		conto.calcolaInteressi();
		System.out.println("Saldo con interesse del 3%: " + conto.saldo + " €");

	}

}
