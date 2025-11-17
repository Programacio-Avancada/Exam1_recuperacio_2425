public class Aspirant extends Persona implements Comparable<Aspirant> {

    private int numAspirant; // identificació del candidat
    private int puntuacio;

    public Aspirant(String nom, long dni, int numAspirant, String comarca) {
        super(nom, dni, comarca);
        this.numAspirant = numAspirant;
        this.puntuacio = 0;
    }

    public int getNumAspirant() {
        return numAspirant; // immprescindible per crearConcursants - és EXTRA al examen
    }

    public int getPuntuacio() { return puntuacio; }

    public void addPuntuacio(int punts) {
        puntuacio += punts;
    }

    @Override
    public int compareTo(Aspirant o) {
        return numAspirant - o.numAspirant;
    }

    @Override
    public String toString(){
        return getNom() +"-"+this.numAspirant+"-"+getComarca();
    }
}
