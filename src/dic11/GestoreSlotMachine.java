package dic11;

public class GestoreSlotMachine {
	private int partiteGiocate;
	private int partiteVinte;
	
	public GestoreSlotMachine() {
		partiteGiocate = 0;
		partiteVinte = 0;
	}
	
	public void gioca() {
		int n1 = (int)(Math.random() * 5) + 1;
		int n2 = (int)(Math.random() * 5) + 1;
		int n3 = (int)(Math.random() * 5) + 1;
		
		System.out.println("Numeri usciti: " + n1 + " - " + n2 + " - " + n3);
		partiteGiocate++;
		
		if (n1 == n2 && n2 == n3) {
			partiteVinte++;
			System.out.println("HAI VINTO!!!, tre numeri uguali... Congratulazioni!");
		} else {
			System.out.println("Hai perso, riprova!");
		}
	}
	
	public void visualizzaStatistiche() {
		System.out.println("Hai vinto " + partiteVinte + " volte su " + partiteGiocate + " partite giocate");
	}
}
