// EXPECT: The type Visiteur extending a sealed class Personne should be a permitted subtype of Personne
sealed class Personne permits Client, Fournisseur {
    protected String nom;
}
final class Client extends Personne {
}
non-sealed class Fournisseur extends Personne {
}
final class Visiteur extends Personne {
}
public class Launcher {
    public static void main(String[] args) {
        Visiteur v = new Visiteur();
    }
}
