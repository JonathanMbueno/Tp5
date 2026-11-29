package Techstore;

public abstract class Ordinateur extends AppareilInformatique {
	 private long disqueDur;
	    private String carteGraphique;

	    public Ordinateur(int id, String nom, String reference, double prix,
	            double resolutionEcran, String processeur, long ram,
	            SystmeExploitation os, long disqueDur, String carteGraphique) {
	        super(id, nom, prix,resolutionEcran, processeur, ram);
	        this.disqueDur = disqueDur;
	        this.carteGraphique = carteGraphique;
	    }
	    @Override
	    public abstract int garantirAppareil();
	    @Override
	    public String toString() {
	        return super.toString() + ", disque=" + disqueDur + ", carte graphique=" + carteGraphique;
	    }
	}


