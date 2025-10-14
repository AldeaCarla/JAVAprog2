import java.util.HashSet;
import java.util.Set;

public class Activitate {
    public String nume;
    public Profesor profesor;
    public Set<Elev> elevi;

    public Activitate(String nume, Profesor profesor) {
        this.nume = nume;
        this.profesor = profesor;
        this.elevi = new HashSet<>();
    }

    public void inscrieElev(Elev e) {
        elevi.add(e);
        e.inscrieActivitate(nume);
    }

    public void eliminaElev(Elev e) {
        elevi.remove(e);
        e.eliminaActivitate(nume);
    }

    public int getNumarElevi() {
        return elevi.size();
    }

    public String getNume() {
        return nume;
    }

    @Override
    public String toString() {
        return nume + " (" + profesor + "), elevi: " + elevi.size();
    }
}
