package tp7_part2;

public class Personne {
	protected int cin;
	protected String nom;
	protected String prenom;
	
	Personne(int cin , String nom, String prenom){
		this.cin=cin;
		this.nom=nom;
		this.prenom=prenom;
	}
	
	void setCin(int cin) {
		this.cin=cin;
	}
	
	int getCin() {
		return cin;
	}
	
	void setNom(String nom) {
		this.nom=nom;
	}
	
	String getNom() {
		return nom;
	}
	
	void setPrenom(String prenom) {
		this.prenom=prenom;
	}
	
	String getPrenom() {
		return prenom;
	}
	
	@Override
	
	public String toString() {
		return ("Cin: "+cin+" /Nom: "+nom+" /Prénom: "+prenom);
	}
}
