package dic11;

import java.util.Scanner;

public class CellulareTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Cellulare cell = new Cellulare();
		GestoreCredito gestCredito = new GestoreCredito(cell);
		GestoreTariffa gestTariffa = new GestoreTariffa(cell);
		GestoreChiamate gestChiamate = new GestoreChiamate(cell);
		GestoreRubrica gestRubrica = new GestoreRubrica(cell);
		gestChiamate.setRubrica(gestRubrica);
		GestoreSlotMachine gestSlot = new GestoreSlotMachine();
		
		int scelta;
		
		do {
			System.out.println("Menù");
			System.out.println("1 Ricarica");
			System.out.println("2 Imposta tariffa");
			System.out.println("3 Chiama");
			System.out.println("4 Credito");
			System.out.println("5 Contatore chiamate");
			System.out.println("6 Azzera chiamate");
			System.out.println("7 Rubrica");
			System.out.println("8 Slot Machine");
			System.out.println("9 Spegni");
			System.out.print("Scegli: ");
			scelta = input.nextInt();
			
			switch (scelta) {
			
			case 1:
				System.out.print("Importo (5, 10, 25): ");
				double importo = input.nextDouble();
				gestCredito.ricarica(importo);
				break;
			case 2:
				System.out.print("Tariffa in centesimi/minuto: ");
				double tariffa = input.nextDouble();
				gestTariffa.impostaTariffa(tariffa);
				break;
			case 3:
				System.out.println("1) Chiama da rubrica");
				System.out.println("2) Digita numero");
				System.out.println("Scegli: ");
				int tipo = input.nextInt();
				input.nextLine();
				String numero = "";
				if (tipo == 1) {
					gestRubrica.visualizza();
				if (cell.getRubrica().size() > 0) {
					System.out.println("Scegli contatto 1, 2, 3 ...");
					int pos = input.nextInt();
					input.nextLine();
				if (pos >= 1 && pos <= cell.getRubrica().size())
					numero = cell.getRubrica().get(pos-1).getNumero();
				}
				
				}else {
					System.out.println("Numero da chiamare: ");
					numero = input.nextLine();
				}
				if (!numero.equals("")) {
					System.out.print("Durata in minuti: ");
					int minuti = input.nextInt();
					input.nextLine();
				if (gestChiamate.puoChiamare()) {
					gestChiamate.chiama(numero, minuti);
					}
				}
				
				break;
			case 4: 
				gestCredito.visualizzaCredito();
				break;
			case 5:
				gestChiamate.visualizzaChiamate();
				break;
			case 6:
				gestChiamate.azzeraChiamate();
				break;
			case 7:
				int sceltaRubrica;
				do {
					System.out.println("Rubrica");
					System.out.println("1 Visualizza contatti");
					System.out.println("2 Aggiungi contatto");
					System.out.println("3 Rimuovi contatto");
					System.out.println("4 Torna al menù principale");
					System.out.println("Scegli: ");
					sceltaRubrica = input.nextInt();
					input.nextLine();
					
				if(sceltaRubrica == 1) {
					gestRubrica.visualizza();
				} else if (sceltaRubrica == 2) {
					System.out.print("Nome: ");
					String nome = input.nextLine();
					System.out.println("Numero: ");
					String numeroContatto = input.nextLine();
					gestRubrica.aggiungi(nome, numeroContatto);
				} else if (sceltaRubrica == 3) {
					gestRubrica.visualizza();
					System.out.print("Numero del contatto da rimuovere: ");
					int pos = input.nextInt();
					input.nextLine();
					gestRubrica.rimuovi(pos);
				} else {
					System.out.println("Scelta non valida, inserisci un numero tra 1 e 4");
				}
			
				}while (sceltaRubrica != 4);
				break;
			case 8:
				int sceltaSlot;
				do {
					System.out.println("Slot Machine");
					System.out.println("1 Gioca");
					System.out.println("2 Esci");
					System.out.println("Scegli: ");
					sceltaSlot = input.nextInt();
					input.nextLine();
				if(sceltaSlot == 1) {
					gestSlot.gioca();
				} else if (sceltaSlot != 2) {
					System.out.println("Scelta non valida, inserisci 1 o 2");
				}
				} while (sceltaSlot != 2);
				gestSlot.visualizzaStatistiche();
				break;
			case 9:
				System.out.print("Cellulare spento");
				System.exit(0);
				break;
				
			default:
				System.out.println("Scelta non valida");
			}
			
		} while (scelta != 9);
		
		input.close();
	}

}
