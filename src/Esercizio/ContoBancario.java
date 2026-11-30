package Esercizio;

public class ContoBancario {

		public String nome;
		public double saldo;
		public double importo;
		public double tasso;
		
		public void versa() {
			saldo = saldo + importo;
		}
		
		public void preleva() {
			if(importo <= saldo) {
				saldo = saldo - importo;
			}else {
				System.out.println("Prelievo non possibile: saldo insufficiente!");
			}
		}
		
		public void calcolaInteressi() {
			saldo = saldo + saldo * tasso / 100;
		}
}
