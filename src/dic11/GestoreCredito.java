package dic11;

public class GestoreCredito {
	private Cellulare cell;
	
	
	public GestoreCredito(Cellulare cell) {
		this.cell = cell;
	}
	
	public void ricarica(double importo) {
		if(importo == 5 || importo == 10 || importo == 25) {
			cell.setCredito(cell.getCredito() + importo);
			
			System.out.println("SMS: Ricarica di " + importo + " € effettuata");
			System.out.println("SMS: Credito attuale di " + cell.getCredito() + " €");
			
		}else {
			System.out.println("SMS: Importo non valido, puoi ricaricare solo 5, 10, 25 €");
		}
		
	}
	
	public void visualizzaCredito() {
		System.out.println("Credito disponibile: " + cell.getCredito() + " €");
	}
}
