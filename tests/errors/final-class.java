// EXPECT: The type Chien cannot subclass the final class Animal
final class Animal {
    protected String nom;
    public Animal(String nom) { this.nom = nom; }
}
class Chien extends Animal {
    public Chien(String nom) { super(nom); }
}
public class Launcher {
    public static void main(String[] args) {
        Chien rex = new Chien("Rex");
    }
}
