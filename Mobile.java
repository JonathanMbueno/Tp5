package Techstore;

public class Mobile extends AppareilInformatique {
	private double appareilPhotoArriere;
    private double appareilPhotoFrontal;
    private int nbSim;
    private long capaciteBatterie;

    public Mobile(String nom, double prix, double resolutionEcran, String processeur,
            long ram, SystmeExploitation os, double appareilPhotoArriere,
            double appareilPhotoFrontal, int nbSim, long capaciteBatterie) {
        super(nom, prix, resolutionEcran, processeur, ram, os);
        this.appareilPhotoArriere = appareilPhotoArriere;
        this.appareilPhotoFrontal = appareilPhotoFrontal;
        this.nbSim = nbSim;
        this.capaciteBatterie = capaciteBatterie;
    }

    @Override
    public int garantirAppareil() {
        return (getPrix() > 1000) ? 2 : 1;
    }

    @Override
    public String toString() {
        return super.toString() + ", photo AR=" + appareilPhotoArriere + ", photo AV="
             + appareilPhotoFrontal + ", SIM=" + nbSim + ", batterie=" + capaciteBatterie;
    }
}


