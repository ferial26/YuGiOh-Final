package yugioh;

public class Combat {

	public static boolean lancerCombat(Joueur attaquant, Joueur defenseur, Monstre monstreAttaquant) {

	    Monstre monstreAdverse = defenseur.getTerrain();

	    if (monstreAdverse == null) {
	        System.out.println("il n'ya pas de monstre sur le terrain adverse");
	        return false;
	    }
	    if (monstreAttaquant == null) {
	        System.out.println("il n'y a pas de monstre attaquant");
	        return false;
	    }
	    int atkAttaquant = monstreAttaquant.getAtk();
	    int atkAdverse = monstreAdverse.getAtk();

	    if (atkAttaquant == atkAdverse) {
	        attaquant.retirerMonstre();
	        defenseur.retirerMonstre();
	    } else if (atkAttaquant > atkAdverse) {
	        defenseur.retirerMonstre();
	    } else {
	        int difference = atkAdverse - atkAttaquant;
	        attaquant.retirerMonstre();
	        attaquant.perdrePv(difference);
	    }
	    if (attaquant.getPointsdevie() <= 0) {
	        return true;
	    }
	    if (defenseur.getPonitsdevie() <= 0) {
	        return true;
	    }
	    return false;
	}
}
