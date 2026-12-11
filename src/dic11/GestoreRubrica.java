package dic11;

public class GestoreRubrica {
	private Cellulare cell;
	
	public GestoreRubrica(Cellulare cell) {
		this.cell = cell;
	}
	
	public void visualizza() {
		if (cell.getRubrica().size() == 0) {
			System.out.println("Rubrica vuota");
			return;
		}
		
		for (int i = 0; i < cell.getRubrica().size(); i++) {
			System.out.println((i + 1) + ". " + cell.getRubrica().get(i));
		}
	}
	
	public void aggiungi(String nome, String numero) {
		cell.getRubrica().add(new Contatto(nome, numero));
		System.out.println("Contatto aggiunto");
	}
	
	public void rimuovi(int pos) {
		if (pos >= 1 && pos <= cell.getRubrica().size()) {
			cell.getRubrica().remove(pos - 1);
			System.out.println("Contatto rimosso");
		} else {
			System.out.println("Posizione non valida");
		}
	}
	
	public String trovaNome(String numero) {
		for (int i = 0; i < cell.getRubrica().size(); i++) {
			if (cell.getRubrica().get(i).getNumero().equals(numero)) {
				return cell.getRubrica().get(i).getNome();
			}
		}
		return null;
	}
}
