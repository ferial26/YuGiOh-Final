package yugioh;


import java.util.ArrayList;
import java.util.Scanner;

public class Joueur {
    private String nom;
    private int pointsdevie=4000 ;
    private ArrayList<Carte> main =new ArrayList<>();
    private Monstre terrain; 
  
 public Joueur ( String nom) { this.nom=nom;}
 public  String getNom() {return nom ;}
 public int getPonitsdevie(){return pointsdevie ;}
 public Monstre getTerrain() {return terrain;}
 
  public void ajouterUneCarte(Carte c) {main.add(c);}
  public void affiicherLesCartes() {
	  System.out.println("les cartes disponible dans la main de "+ nom+":");
	  for ( int i =0; i < main.size(); i++ ) {
		  System.out.printl((i+1)+"." + main.get(i)); }
	  
		  
	  
  }
  
  
	
  
}
