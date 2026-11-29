// EXPECT: The type Homme cannot subclass the final class Human
abstract final class Human {
    private double weight;
    protected abstract void move();
}
class Homme extends Human {
    protected void move() {
        System.out.println("je marche");
    }
}
public class Launcher {
    public static void main(String[] args) {
        Homme h = new Homme();
        h.move();
    }
}
