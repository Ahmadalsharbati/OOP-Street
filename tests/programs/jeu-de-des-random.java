import java.util.Random;



/**
* Classe en charge de représenter mon Objet de type De
* Celle ci aura une face et une methode qui permet de lancer le dé.
*/
public class De {
	//-------------------------------------------------------------------------
	//Attributs
	private int face;

	//Attribut de classe car il y a le mot clé static (souligné en UML)
	private static Random ran = new Random(2026);
	//Constantes
	private final int FACE_MIN = 1;
	private final int FACE_MAX = 6;
	//-------------------------------------------------------------------------
	//---------------------------------
	//Constructeur
	/**
	 * Constructeur.
	 */
	public De() {
		//Quand je crée un Dé je vais lancer en meme temps le dé pour avoir une face.
		//Appel de la méthode lancer
		this.lancer();
	}
	//-----------------------------------
	// Méthodes
	/**
	 * Méthode en charge de lancer le dé et met à jour la face du dé.
	 */
	public void lancer() {
		//ran.nextInt(this.FACE_MAX) -> donne une valeur entre [0;6[ exclu
		//Pour obtenir une valeur entre [1,6] il faut ajouter la valeur min
		this.face = ran.nextInt(FACE_MAX) + this.FACE_MIN;
	}
	/**
	 * Getter qui permet de récupérer la face affichée du Dé.1
	 * @return la face du Dé.
	 */
	public int getFace() {
		return this.face;
	}
	//Permet à la classe fille d'accéder à cette méthode ("protected").
	//Seule la classe De ou ses classes filles pourront modifier une face.
	protected void setFace(int face) {
		this.face = face;
	}
}


/**
* Classe qui permet de représenter un objet de type Dé mais qui sera truqué.
*/
//"extends permet" de dire que DePipe est une classe fille de la classe De (classe mère)
public class DePipe extends De{
	private int facePipee;
	private int uneFoisSurDeux;
	/**
	 * Constructeur.
	 */
	public DePipe() {
		super();
		this.facePipee = 6;
		this.uneFoisSurDeux = 0;
	}
	public void lancer() {
		//Pour gérer une fois sur 2
		if(this.uneFoisSurDeux == 0) {
			super.lancer(); // Appel de lancer de la classe mere
			this.uneFoisSurDeux++;
		}else {
			this.uneFoisSurDeux = 0;
			setFace(this.facePipee);
		}
	}
	public void setFacePipee(int facePipee) {
		this.facePipee = facePipee;
	}
}


/**
* Classe qui permet de représenter l'objet Joueur.
*/
public class Joueur {
	//Attributs
	/**
	 * Le nom du joueur
	 */
	private String nom;
	/**
	 * Constructeur qui prend en parametre un nom pour initialiser le joueur.
	 */
	public Joueur(String nom) {
		this.nom = nom;
	}
	/**
	 * Quand c'est le tour du joueur il va lancer les 2 dés.
	 * @param de1
	 * @param de2
	 */
	public void aTonTour(De de1,De de2) {
		//Lancer les 2 dés.
		de1.lancer();
		de2.lancer();
		int sommeDes = de1.getFace() + de2.getFace();
		System.out.println(nom + " a fait "+sommeDes + "("+de1.getFace()+"+"+de2.getFace()+")");
	}
}


/**
* Classe qui représente le plateau pour jouer.
*/
public class JeuDeDes {
	//Attributs d'instance de la classe.
	private Joueur j1;
	private Joueur j2;
	private Joueur j3;
	private Joueur j4;
	private De de1;
	private De de2;
	//-------------------------------
	/**
	 * Constructeur.
	 */
	public JeuDeDes() {
		// initialise les attributs
		//Créer les instances des objets
		this.j1 = new Joueur("Joe");
		this.j2 = new Joueur("Marcel");
		this.j3 = new Joueur("Elise");
		this.j4 = new Joueur("Albert");
		this.de1 = new De();
		this.de2 = new DePipe();
	}
	/**
	 * Permet de faire jouer les 4 joueurs sur 10 tours.
	 */
	public void jouer() {
		for(int tour = 1; tour <=10;tour++) {
			System.out.println("------------------");
			System.out.println("Tour n°: "+tour);
			this.j1.aTonTour(this.de1, this.de2);
			this.j2.aTonTour(this.de1, this.de2);
			this.j3.aTonTour(this.de1, this.de2);
			this.j4.aTonTour(this.de1, this.de2);
			System.out.println();// Saut de ligne à la fin du tour.
		}
	}
}




/**
* Classe qui permet de lancer l'application
*/
class Application {

	/**
	 * Lancement de l'application
	 * @param args
	 */
	public static void main(String[] args) {

		//-----------------------------------------------------------
		//Niveau 1
		// Création d'un Dé.
		/*De de = new De();
		System.out.println("Face du dé par défaut : "+de.getFace());

		//Afficher 10 lancés de Dé.
		for(int i=1;i<=10;i++) {
			de.lancer();
			System.out.println("Lancer n°"+i+ " - Face du dé: "+de.getFace());
		}*/
		//-------------------------------
		JeuDeDes jeuDeDes = new JeuDeDes();
		System.out.println("Go -- Jeu des dés \n");
		jeuDeDes.jouer();
	}

}
