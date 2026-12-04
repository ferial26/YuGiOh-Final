package yugioh;



import java.util.Scanner;
 // attributs et valeur initiale des points de vie (4000)
 
    public class Joueur {
     private String nom;
     private int pointsdevie=4000 ;
     private Carte[] main =new Carte[10];
     private int nbreCartes=0;
     private Monstre terrain; 
  
  public Joueur ( String nom) { this.nom=nom;}
  public  String getNom() {return nom ;}
  public int getPointsdevie(){return pointsdevie ;}
  public Monstre getTerrain() {return terrain;}
  public int getNombreCartes() { return nbreCartes ;}
  
  
 // une mèthode pour ajouter une carte a la main 
  
  public void ajouterUneCarte(Carte c) {
	  if ( nbreCartes< main.length) {
		  main[nbreCartes]=c;
		  nbreCartes++;
	  }else { 
		  System.out.println("la main de "  + nom + " est pleine");
		  
	  }
  }
  
  // une mèthode pour afficher les cartes dispo
  
  public void afficherLesCartes() {
	  System.out.println("les cartes disponible dans la main de "+ nom +":");
	  for ( int i =0; i < nbreCartes ; i++ ) {
		  System.out.println((i+1)+"." + main[i]);}
  }
  
  //invocation d'un monstre
  
  public void invoquerMonstre(Scanner sc ) {
	 if (terrain !=null ) {
		 System.out.println("Il y a un monstre sur le terrain , impossible d'en ajouter un autre "); return;}
	 
	 if (nbreCartes==0) { System.out.println("la main est vide ");return;}
	 
	 
	 
 // 1: afficher les cartes prèsantes dans la main du joueur	 
     afficherLesCartes();
     
 //2: demander au joueur de choisir le monstre qu'il souhaite invoquer
         System.out.println("Choisissez le numero de la carte de monstre : ");
    int choix =sc.nextInt();
    
    
 //3: verifier si la carte choisie existe dans la main 
    if (choix<1 || choix>nbreCartes) {
    	System.out.println("cette carte n'existe pas .");return;
    }
    
    int indx=choix-1;
	  Carte carte =main[indx];
	  
	  
// verifier qu'il sagit bien d'un monstre 
	  if (!(carte instanceof Monstre )) { 
		  System.out.println(" cette carte n'est pas un monstre ");
		  return;
	  }
	  
// 4:Retirer la carte choisie de la main du joueur 
	  for (int i=indx ; i<nbreCartes-1 ; i++) {
		  main[i]=main[i+1];
	  } main[nbreCartes-1]=null;
	  nbreCartes--;
	  
	  
//5: ajouter le monstre choisi sur le terrain 
	  terrain= (Monstre) carte;
	  
// 6 afficher la main restante puis le monstre invoquè
	  afficherLesCartes();
	  System.out.println("le monstre invoque est : "+ terrain);}
	  
  
  // libèration du terrain du joueur ( si le monstre est detruit ou pour invoquer un nouveau monstre)
	  public void retirerLeMonstre() { terrain=null; }
	  
//mèthode pour enlever les degats recus aux points de vie de joueur 
	  public void subirdegats( int degats) {
		  pointsdevie=pointsdevie-degats;
		  System.out.println(nom + "." + pointsdevie + "PV");}
	  
// verifie si les points de vie sont inf ou egaux a 0 
		  public boolean estVaincu() { 
			  return pointsdevie<=0;
		  }
		  
	  }
  
  
	
  
