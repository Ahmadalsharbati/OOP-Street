// EXPECT: Cannot override the final method from Compte
class Compte {
    protected double solde;
    public final void deposer(double montant) {
        solde = solde + montant;
    }
}
class CompteEpargne extends Compte {
    @Override
    public void deposer(double montant) {
        solde = solde + montant * 2;
    }
}
public class Launcher {
    public static void main(String[] args) {
        CompteEpargne c = new CompteEpargne();
        c.deposer(100);
    }
}
