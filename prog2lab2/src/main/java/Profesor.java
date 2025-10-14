public class Profesor {
public String nume;

    public Profesor(String nume) {
        this.nume = nume;
    }

    public String getNume() {
        return nume;
    }

    @Override
    public String toString() {
        return "Prof. " + nume;
    }
}
