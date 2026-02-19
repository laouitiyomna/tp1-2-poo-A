package tp1_2;

public class Fiche {
	private String nom;
	private double num;
	private String adresse;
	
	public Fiche (String nom , double num , String adresse ) {
		this.nom=nom;
		this.num=num;
		this.adresse=adresse;
	}

	public String getNom() {
		return nom;
	}

	public double getNum() {
		return num;
	}

	public String getAdresse() {
		return adresse;
	}
	
	 @Override
	    public String toString() {
	        return "Nom: " + nom +
	               " | Tel: " + num +
	               " | Adresse: " + adresse;
	    }

	
	

}
