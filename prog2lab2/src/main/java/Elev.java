import java.util.HashSet;
import java.util.Set;

public class Elev {
    public String nume;
  public Gen gen;
   public Set<String> activitati;

    public Elev(String nume, Gen gen) {
        this.nume = nume;
        this.gen = gen;
        this.activitati = new HashSet<>();
    }

    public String getNume() {
        return nume;
    }

    public Gen getGen() {
        return gen;
    }

    public Set<String> getActivitati() {
        return activitati;
    }

    public void inscrieActivitate(String numeActivitate) {
        activitati.add(numeActivitate);
    }

    public void eliminaActivitate(String numeActivitate) {
        activitati.remove(numeActivitate);
    }

    @Override
    public String toString() {
        return nume + " (" + gen + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Elev)) return false;
        Elev e = (Elev) obj;
        return nume.equals(e.nume);
    }

    @Override
    public int hashCode() {
        return nume.hashCode();
    }
}
