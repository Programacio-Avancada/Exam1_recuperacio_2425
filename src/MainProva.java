public class MainProva {

    public static void main(String[] args) {

        Academia acad = new Academia();

        // --- Crear aspirants ---
        Aspirant[] a = new Aspirant[6];

        a[0] = new Aspirant("Anna", 11111111, 10, "Osona");
        a[0].addPuntuacio(80);
        a[1] = new Aspirant("Pau", 22222222, 4, "Maresme");
        a[1].addPuntuacio(30);
        a[2] = new Aspirant("Marc", 33333333, 7, "Osona");
        a[2].addPuntuacio(92);
        a[3] = new Aspirant("Julia", 44444444, 2, "Selva");
        a[3].addPuntuacio(55);
        a[4] = new Aspirant("Nil", 55555555, 20, "Maresme");
        a[4].addPuntuacio(15);
        a[5] = new Aspirant("Aina", 66666666, 15, "Osona");
        a[5].addPuntuacio(99);

        // --- Exercici 4: inserir aspirants ---
        acad.afegirAspirants(a);

        System.out.println("Aspirants afegits.");

        // --- Exercici 5: eliminar aspirant ---
        System.out.println("\nEliminem Pau (Maresme, num=4)\n");
        acad.eliminarAspirant(a[1]);

        // --- Crear concursants: mètode extra a l'examen---
        acad.crearConcursants(50);

        // --- Exercici 6 ---
        System.out.println("CONCURSANTS d'Osona:\n" + acad.toString("Osona"));
        System.out.println("CONCURSANTS del Maresme:\n" + acad.toString("Maresme"));
        System.out.println("CONCURSANTS de la Selva:\n" + acad.toString("Selva"));
        System.out.println("CONCURSANTS d'Alt Camp:\n" + acad.toString("Alt Camp"));
    }
}
