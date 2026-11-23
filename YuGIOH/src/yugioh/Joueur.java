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
  
  public void afficherLesCartes() {
	  System.out.println("les cartes disponible dans la main de "+ nom +":");
	  for ( int i =0; i < main.size(); i++ ) {
		  System.out.println((i+1)+"." + main.get(i)); }
  }
  public void invoquerMonstre(Scanner sc ) {
	 if (terrain !=null ) {
		 System.out.println("Il y a un monstre sur le terrain , impossible d'en ajouter un autre "); return;}
	 
	 if (main.isEmpty()) { System.out.println("la main est vide ");return;}
	 
     afficherLesCartes();
         System.out.println("Choisissez le numero de la carte de monstre : ");
    int choix =sc.nextInt();
    if (choix<1 || choix>main.size()) {
    	System.out.println("cette carte n'existe pas .");return;
    }
	  Carte carte =main.get(choix-1);
	  if (!(carte instcoef Monstre )) { 
		  System.out.println(" cetta carte n'est pas un monstre ");
		  return;
	  }
	  
  }
  
  
	
  
}
