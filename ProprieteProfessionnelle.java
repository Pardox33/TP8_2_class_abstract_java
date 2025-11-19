package tp7_part2;

public class ProprieteProfessionnelle extends Propriete{
	private int nbEmployes;
	private boolean estEtatique;
	
	ProprieteProfessionnelle(int id ,Personne responsable, String adresse, double surface, int nbEmployes,boolean estEtatique){
		super(id,responsable,adresse,surface);
		this.nbEmployes=nbEmployes;
		this.estEtatique=estEtatique;
	}
	
	@Override
	public String toString() {
		return super.toString()+" /Nombre des Employés: "+nbEmployes+" /Etatique: "+estEtatique;
	}
	
	public double calculImpot() {
		if(!estEtatique) {
			return (50*(surface/100))+(30*nbEmployes);
		}
		else {
			return 0;
		}
	}
}
