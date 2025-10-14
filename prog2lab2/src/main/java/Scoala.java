import java.util.*;

public class Scoala {
public Map<String, Clasa> clase;
public Map<String, Activitate> activitati;

    public Scoala() {
        clase = new HashMap<>();
        activitati = new HashMap<>();
    }

    public void adaugaClasa(String id, Clasa c) {
        clase.put(id, c);
    }

    public void eliminaClasa(String id) {
        clase.remove(id);
    }

    public void adaugaElevInClasa(String idClasa, Elev e) {
        Clasa c = clase.get(idClasa);
        if (c != null)
            c.adaugaElev(e);
    }

    public void eliminaElevDupaNume(String nume) {
        for (Clasa c : clase.values()) {
            c.getElevi().removeIf(e -> e.getNume().equals(nume));
        }
        for (Activitate a : activitati.values()) {
            a.eliminaElev(new Elev(nume, Gen.Nespecificat));
        }
    }

    public void adaugaActivitate(String nume, Activitate a) {
        activitati.put(nume, a);
    }

    public void eliminaActivitate(String nume) {
        activitati.remove(nume);
    }

    public void inscrieElevLaActivitate(String numeActivitate, Elev e) {
        Activitate a = activitati.get(numeActivitate);
        if (a != null)
            a.inscrieElev(e);
    }

    public void eliminaElevDinActivitate(String numeActivitate, Elev e) {
        Activitate a = activitati.get(numeActivitate);
        if (a != null)
            a.eliminaElev(e);
    }

    public void afiseazaTopActivitati() {
        activitati.values().stream()
                .sorted((a, b) -> b.getNumarElevi() - a.getNumarElevi())
                .forEach(a -> System.out.println(a));
    }

    public void afiseazaEleviCuActivitati() {
        Set<Elev> eleviCuActivitati = new HashSet<>();
        for (Activitate a : activitati.values()) {
            eleviCuActivitati.addAll(a.elevi);
        }
        System.out.println("Elevi înscriși la cel puțin o activitate: " + eleviCuActivitati.size());
    }

    public int getTotalElevi() {
        return clase.values().stream().mapToInt(Clasa::getTotalElevi).sum();
    }
}
