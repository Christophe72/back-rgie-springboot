package materiels;

import interfacegraphique.FenetrePrincipale;

public class Alimentations  {
	private float tension=220;
	private float intensite=15;
	private float puissance=12;
	private float frequence;
	private float facteurPuissance;
	private String type;
	private String nom;

	public float getTension() {
		return tension=220;
	}

	public void setTension(float tension) {
		this.tension = tension;
	}

	public float getIntensite() {
		return intensite;
	}

	public void setIntensite(float intensite) {
		this.intensite = intensite;
	}

	public float getPuissance() {
		return puissance;
	}

	public void setPuissance(float puissance) {
		this.puissance = puissance;
	}

	public float getFrequence() {
		return frequence;
	}

	public void setFrequence(float frequence) {
		this.frequence = frequence;
	}

	public float getFacteurPuissance() {
		return facteurPuissance;
	}

	public void setFacteurPuissance(float facteurPuissance) {
		this.facteurPuissance = facteurPuissance;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	
	public Alimentations() {
	}

	public Alimentations(float tension, float intensite, float puissance, String nom) {
		super();
		this.tension = tension;
		this.intensite = intensite;
		this.puissance = puissance;
		this.nom = nom;
	}

}
