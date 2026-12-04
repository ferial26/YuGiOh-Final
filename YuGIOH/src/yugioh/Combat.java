package yugioh;

public class Combat {

	//1.identification du joueur qui attaque et le joueur qui defend
	public static boolean LancerCombat(Joueur attaquant, Joueur defenseur, Monstre monstreAttaquant) {
        
		//2.recuperation du monstre choisi
	    Monstre monstreAdverse = defenseur.getTerrain();

	    if (monstreAdverse == null) {
	        System.out.println("il n'ya pas de monstre sur le terrain adverse");
	        return false;
	    }
	    if (monstreAttaquant == null) {
	        System.out.println("il n'y a pas de monstre attaquant");
	        return false;
	    }
	    
	    //3.lecture de les val de ATK des 2 monstres
	    int atkAttaquant = monstreAttaquant.getAtk();
	    int atkAdverse = monstreAdverse.getAtk();
	    //4.comparaison 
	    if (atkAttaquant == atkAdverse) {
	    	//cas1 : retirer les 2 monstres du terrain
	        attaquant.retirerleMonstre();
	        defenseur.retirerleMonstre();
	    } else if (atkAttaquant > atkAdverse) {
	    	//cas2 : retirer le monstre adverse de son terrain et attaquant reste 
	    	defenseur.retirerleMonstre();
	    } else {
	    	//cas3 : nvl points de vie de l'attaquant 
	        int difference = atkAdverse - atkAttaquant;
	        attaquant.retirerleMonstre();
	        attaquant.subirdegats(difference);
	    }
	    
	    //5.Affichage des points de vie et etat des terrains
		System.out.println("PV attaquant : " + attaquant.getPointsdevie());
		System.out.println("PV defenseur : " + defenseur.getPointsdevie());
		if (attaquant.getTerrain() == null) {
			System.out.println("Terrain attaquant : vide");
		} else {
			System.out.println("Terrain attaquant : monstre present");
		}
		if (defenseur.getTerrain() == null) {
			System.out.println("Terrain defenseur : vide");
		} else {
			System.out.println("Terrain defenseur : monstre present");
		}
		
	    //6.verification du points de vie d'un joueur sont inf ou egaux a zero 
	    if (attaquant.getPointsdevie() <= 0) {
	    	System.out.println("Le defenseur gagne le duel");
	    	return true;
	    }
	    if (defenseur.getPointsdevie() <= 0) {
	    	 System.out.println("L'attaquant gagne le duel");
	    	 return true;
	    }
	    return false;
	}
}
