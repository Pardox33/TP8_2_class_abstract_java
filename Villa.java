package tp7_part2;

public class Villa extends ProprietePrivee{
	private boolean avecPiscine;
	
	Villa(int id ,Personne responsable, String adresse, double surface, int nbPieces, boolean avecPiscine){
		super(id,responsable,adresse,surface,nbPieces);
		this.avecPiscine=avecPiscine;
	}
	
	@Override
	public String toString() {
		return super.toString()+" /Piscine: "+avecPiscine;
	}

	public double calculImpot() {
		if (avecPiscine) {
			return super.calculImpot()+200;
		}
		else {
			return super.calculImpot();
		}
	}
}
