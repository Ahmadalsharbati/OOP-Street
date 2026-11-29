// EXPECT: The class Client with a sealed direct superclass or a sealed direct superinterface Personne should be a sealed, non-sealed or final class
sealed class Personne permits Client {
    protected String nom;
}
class Client extends Personne {
}
public class Launcher {
    public static void main(String[] args) {
        Client c = new Client();
    }
}
