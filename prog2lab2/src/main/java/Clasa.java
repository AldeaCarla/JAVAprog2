import java.util.HashSet;
import java.util.Set;

public class Clasa {
    private final int capacitate;
    private final NumarClasa numar;
    private final char litera;
     public Set<Elev> elevi;

    public Clasa(NumarClasa numar, char litera, int capacitate) {
        this.numar = numar;
        this.litera = litera;
        this.capacitate = capacitate;
        this.elevi = new HashSet<>();
    }

    public void adaugaElev(Elev e) {
        if (elevi.size() < capacitate)
            elevi.add(e);
    }

    public void eliminaElev(Elev e) {
        elevi.remove(e);
    }

    public int getTotalElevi() {
        return elevi.size();
    }

    @Override
    public String toString() {
        return numar + String.valueOf(litera);
    }

    public Set<Elev> getElevi() {
        return elevi;
    }
}
