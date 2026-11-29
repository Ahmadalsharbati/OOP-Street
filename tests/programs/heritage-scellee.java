public sealed class Personne permits Client, Fournisseur {
    protected String nom;

    public Personne(String nom) {
        this.nom = nom;
    }

    public final String getNom() {
        return nom;
    }

    public String presenter() {
        return "Je suis " + nom;
    }
}

final class Client extends Personne {
    private int points;

    public Client(String nom, int points) {
        super(nom);
        this.points = points;
    }

    @Override
    public String presenter() {
        return super.presenter() + ", client avec " + points + " points";
    }
}

non-sealed class Fournisseur extends Personne {
    private String societe;

    public Fournisseur(String nom, String societe) {
        super(nom);
        this.societe = societe;
    }

    @Override
    public String presenter() {
        return super.presenter() + ", fournisseur chez " + societe;
    }
}

class FournisseurLocal extends Fournisseur {
    public FournisseurLocal(String nom, String societe) {
        super(nom, societe);
    }
}

class Launcher {
    public static void main(String[] args) {
        Personne[] personnes = new Personne[3];
        personnes[0] = new Client("Alice", 120);
        personnes[1] = new Fournisseur("Bruno", "BoisCo");
        personnes[2] = new FournisseurLocal("Chloe", "Ferme Bio");
        for (int i = 0; i < personnes.length; i++) {
            System.out.println(personnes[i].presenter());
            System.out.println("Nom : " + personnes[i].getNom());
        }
    }
}
