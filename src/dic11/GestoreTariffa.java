package dic11;

public class GestoreTariffa {
	private Cellulare cell;
	
	public GestoreTariffa(Cellulare cell) {
		this.cell = cell;
	}
	
	public void impostaTariffa(double tariffa) {
		
		if (tariffa <= 0) {
			System.out.println("SMS: Tariffa non valida");
			return;
		}
		cell.setTariffa(tariffa);
		System.out.println("Tariffa impostata: " + tariffa + " centesimi/minuto");
	}
}
