package dic11;

import java.util.ArrayList;

public class Cellulare {
	private double  credito;
	private double tariffa;
	private ArrayList<Contatto> rubrica;
	private ArrayList<String> chiamateEffettuate;
	
	public Cellulare() {
		rubrica = new ArrayList<Contatto>();
		chiamateEffettuate = new ArrayList<String>();
	}
	
	public double getCredito() {
		return credito;
	}
	
	public void setCredito(double credito) {
		this.credito = credito;
	}
	
	public ArrayList<Contatto> getRubrica() {
		return rubrica;
	}
	
	public ArrayList<String> getChiamateEffettuate (){
		return chiamateEffettuate;
	}
	
	public int getNumeroChiamate() {
		return chiamateEffettuate.size();
	}
	
	public double getTariffa() {
		return tariffa;
	}
	
	public void setTariffa(double tariffa) {
		this.tariffa = tariffa;
	}
}
