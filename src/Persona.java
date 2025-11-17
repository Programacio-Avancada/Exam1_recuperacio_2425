public class Persona {
    private String nom;
    private String comarca;
    private long dni; // sense lletra

    public Persona(String nom, long dni, String comarca) {
        this.nom = nom;
        this.dni = dni;
        this.comarca = comarca;
    }

    public long getDni() { return dni; }
    public String getComarca() { return comarca; }
    public String getNom() { return nom; }
}
