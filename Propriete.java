package tp7_part2;

abstract public class Propriete {
	protected int id;
	protected Personne responsable;
	protected String adresse;
	protected double surface;
	
	Propriete(int id ,Personne responsable, String adresse, double surface){
		this.id=id;
		this.responsable=responsable;
		this.adresse=adresse;
		this.surface=surface;
	}
	
	@Override
	public String toString() {
		return "ID: "+id+" / responsable: "+responsable+" /adresse: "+adresse+" /surface: "+surface;
	}
	
	abstract public double calculImpot();
}
