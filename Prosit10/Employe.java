public class Employe {
    private int id;
    private String nom;

    public Employe(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }
    public int getId() { return id; }
    public String getNom() { return nom; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Employe employe = (Employe) o;
        return id == employe.id;
    }
    @Override
    public int hashCode() {
        return id * 31;
    }
    @Override
    public String toString() {
        return "Employe{id=" + id + ", nom='" + nom + "'}";
    }
}
