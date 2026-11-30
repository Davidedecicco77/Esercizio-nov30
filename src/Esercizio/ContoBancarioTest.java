package Esercizio;

public class ContoBancarioTest {

	public static void main(String[] args) {
		ContoBancario conto = new ContoBancario();
		
		conto.nome = "Davide";
		conto.saldo = 2500.00;
		System.out.println("Correntista: " + conto.nome);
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
		
		System.out.println("-------------------------------------------------------------------");
		
		ContoBancario conto2 = new ContoBancario();
		
		conto2.nome = "Gaspare";
		conto2.saldo = 1500.00;
		System.out.println("Correntista :" + conto2.nome);
		System.out.println("Saldo iniziale: " + conto2.saldo + " €");
		
		conto2.importo = 2000.00;
		System.out.println("Prelievo: " + conto2.importo + " €");
		conto2.preleva();
		System.out.println("Saldo aggiornato: " + conto2.saldo + " €");
		
		conto2.importo = 300.00;
		System.out.println("Versamento: " + conto2.importo + " €");
		conto2.versa();
		System.out.println("Saldo aggiornato: " + conto2.saldo + " €");
		
		conto2.tasso = 3;
		conto2.calcolaInteressi();
		System.out.println("Saldo con interessi: " + conto2.saldo + " €");
		
		
		

	}

}
