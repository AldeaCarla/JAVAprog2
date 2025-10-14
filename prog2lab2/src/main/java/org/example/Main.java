

public class Main{
    public static void main(String[] args) {
        Scoala scoala = new Scoala();

        Clasa c1 = new Clasa(NumarClasa.I, 'A', 30);
        Clasa c2 = new Clasa(NumarClasa.II, 'B', 25);
        scoala.adaugaClasa("1A", c1);
        scoala.adaugaClasa("2B", c2);

        Elev e1 = new Elev("Andrei", Gen.Masculin);
        Elev e2 = new Elev("Maria", Gen.Feminin);
        Elev e3 = new Elev("Ioana", Gen.Feminin);

        scoala.adaugaElevInClasa("1A", e1);
        scoala.adaugaElevInClasa("1A", e2);
        scoala.adaugaElevInClasa("2B", e3);

        Profesor p1 = new Profesor("Popescu");
        Profesor p2 = new Profesor("Ionescu");

        Activitate fotbal = new Activitate("Fotbal", p1);
        Activitate cor = new Activitate("Cor", p2);

        scoala.adaugaActivitate("Fotbal", fotbal);
        scoala.adaugaActivitate("Cor", cor);

        scoala.inscrieElevLaActivitate("Fotbal", e1);
        scoala.inscrieElevLaActivitate("Cor", e2);
        scoala.inscrieElevLaActivitate("Fotbal", e3);
        scoala.inscrieElevLaActivitate("Cor", e1);

        System.out.println("Total elevi în școală: " + scoala.getTotalElevi());
        scoala.afiseazaTopActivitati();
        scoala.afiseazaEleviCuActivitati();
    }
}
