package dic11;

public class GestoreChiamate {
	private Cellulare cell;
	private GestoreRubrica rubrica;
	
	public GestoreChiamate(Cellulare cell) {
		this.cell = cell;
	}
	
	public void setRubrica(GestoreRubrica rubrica) {
		this.rubrica =  rubrica;
	}
	
	public boolean puoChiamare() {
		if (cell.getCredito() <= 0) {
			System.out.println("SMS: Credito insufficiente, non puoi effettuare la chiamata");
			return false;
		}
		
		if (cell.getTariffa() <= 0) {
			System.out.println("SMS: Tariffa non impostata, imposta prima la tariffa.");
			return false;
		}
		
		return true;
	}
	
	public void chiama(String numero, int minuti) {
		if (!puoChiamare()) {
			return;
		}
		
		double costo = (minuti * cell.getTariffa()) / 100;
		System.out.println("Stai chiamando " + numero + "...");
		
		if (costo > cell.getCredito()) {
			System.out.println("SMS: Credito insufficente, chiamata interrotta");
			cell.setCredito(0);
		}else {
			cell.setCredito(cell.getCredito() - costo);
			System.out.println("Chiamata terminata. Costo: " + costo + " €");
			System.out.println("Credito residuo: " + cell.getCredito() + " €");
		}
		
		cell.getChiamateEffettuate().add(numero);
	}
	
	public void visualizzaChiamate() {
		System.out.println("Chiamate effettuate: " + cell.getChiamateEffettuate().size());
		if (cell.getChiamateEffettuate().size() == 0) {
			System.out.println("Nessuna chiamata effettuata");
			return;
		}
		for (int i = 0; i < cell.getChiamateEffettuate().size(); i++ ) {
			String numero = cell.getChiamateEffettuate().get(i);
			String nome = null;
			if (rubrica != null) 
				nome =rubrica.trovaNome(numero);
			if (nome != null)
				System.out.println("- " + nome + " (" + numero + ") ");
			else 
				System.out.println("- " + numero);
		}
	}
	
	public void azzeraChiamate() {
		cell.getChiamateEffettuate().clear();
		System.out.println("SMS: Contatore chiamate azzerato");
	}
}
