public class Academia {

    private Node aspirants;

    private class Node {
        String comarca;
        Acb aspirants;
        NodeC concursants;
        Node seg;

        public Node(String comarca, Node seg) {
            this.comarca = comarca;
            this.aspirants = new AcbEnll();
            this.concursants = null;
            this.seg = seg;
        }

        // Exercici 2
        public Node afegir(Aspirant a) {
            String laComarca = a.getComarca();
            int cmp = this.comarca.compareTo(laComarca);
            if (cmp == 0) {
                try { this.aspirants.Inserir(a); } catch (Exception _e) {}
                return this;
            }
            if ( cmp > 0) {
                Node nou = new Node(laComarca, this);
                try { nou.aspirants.Inserir(a); } catch (Exception _e) {}
                return nou;
            }
            // cas cmp < 0
            if( this.seg == null) this.seg = new Node(laComarca, null);
            this.seg = this.seg.afegir(a);
            return this;

            /*** codi de la solució de la Lina ***

            Node aux = this;
            while (aux.seg != null && aux.seg.comarca.compareTo(laComarca) < 0)
                aux = aux.seg;

            if (aux.seg != null && aux.seg.comarca.compareTo(laComarca) == 0) {
                try { aux.seg.aspirants.Inserir(a); } catch (Exception e) {}
            } else {
                aux.seg = new Node(laComarca, aux.seg);
                try { aux.seg.aspirants.Inserir(a); } catch (Exception e) {}
            }

            return this;*/
        }

        // Exercici 3
        public Node eliminar(String laComarca) {
            int cmp = this.comarca.compareTo(laComarca);
            if (cmp == 0) return this.seg; //eliminem this
            if (cmp > 0) return this; //no s'ha trobat
            // cas cmp < 0
            if( this.seg == null) return this; //hem arribat al final
            this.seg = this.seg.eliminar(laComarca);
            return this;

            /*** codi de la solució de la Lina ***

            Node aux = this;
            while (aux.seg != null && aux.seg.laComarca.compareTo(laComarca) < 0)
                aux = aux.seg;

            if (aux.seg != null && aux.seg.laComarca.compareTo(laComarca) == 0)
                aux.seg = aux.seg.seg;

            return this;*/
        }
    }

    private class NodeC {
        int numAspirant;
        NodeC seg;

        public NodeC(int numAspirant, NodeC seg) {
            this.numAspirant = numAspirant;
            this.seg = seg;
        }
    }

    // Constructor
    public Academia() {
        aspirants = null;
    }

    // Exercici 4
    public void afegirAspirants(Aspirant[] a) {
        if (aspirants == null && a.length > 0) {
            aspirants = new Node(a[0].getComarca(), null);
        }
        for (Aspirant unAspirant : a) {
            aspirants = aspirants.afegir( unAspirant );
        }
    }

    // Exercici 5
    public void eliminarAspirant(Aspirant a) {
        String laComarca = a.getComarca();
        if (aspirants == null || aspirants.comarca.compareTo(laComarca) > 0) return;

        Node aux = aspirants;
        while (aux != null && aux.comarca.compareTo(laComarca) < 0)
            aux = aux.seg;

        if (aux != null && aux.comarca.compareTo(laComarca) == 0)
            try {
                aux.aspirants.Esborrar(a);
                if (aux.aspirants.ArbreBuit())
                    aspirants = aspirants.eliminar(laComarca);
            } catch (Exception e) {}
    }

    // Exercici 6
    public String toString(String comarca) {

        String r = "";

        if (aspirants == null || aspirants.comarca.compareTo(comarca) > 0)
            return "no hi ha cap";

        Node aux = aspirants;
        while (aux != null && aux.comarca.compareTo(comarca) < 0)
            aux = aux.seg;

        if (aux != null && aux.comarca.compareTo(comarca) == 0) {

            NodeC auxC = aux.concursants;

            while (auxC != null) {
                r = r + auxC.numAspirant + " amb puntuacio: ";
                r = r + ((AcbEnll) aux.aspirants).quantsPunts(auxC.numAspirant) + "\n";

                auxC = auxC.seg;
            }
        }

        if (r.isEmpty()) r = "no hi ha cap";
        return r;
    }

    // mètode extra: a l'examen se suposa ja implementat.
    public void crearConcursants(int puntuacio) {
        // Si no hi ha comarques, res a fer
        if (aspirants == null) return;

        Node comarcaNode = aspirants;

        // Recorrem totes les comarques
        while (comarcaNode != null) {
            // Buidem la llista de concursants prèvia (si n'hi ha)
            comarcaNode.concursants = null;
            // Obtenim l'arbre d'aspirants de la comarca
            AcbEnll arbre = (AcbEnll) comarcaNode.aspirants;
            // Cridem mètode auxiliar que afegeix concursants recorrent l'arbre
            comarcaNode.concursants = afegirConcursantsDesDeArbre(
                    arbre, puntuacio, comarcaNode.concursants
            );
            // passem a la següent comarca
            comarcaNode = comarcaNode.seg;
        }
    }
    // --- Mètode auxiliar privat ---
    private NodeC afegirConcursantsDesDeArbre(AcbEnll arbre, int puntuacio, NodeC llista) {
        try {
            if (!arbre.ArbreBuit()) {
                Aspirant info = (Aspirant) arbre.Arrel();
                if (info.getPuntuacio() >= puntuacio)
                    llista = new NodeC(info.getNumAspirant(), llista);
                llista = afegirConcursantsDesDeArbre((AcbEnll)arbre.FillDret(), puntuacio, llista);
                llista = afegirConcursantsDesDeArbre((AcbEnll)arbre.FillEsquerre(), puntuacio, llista);
            }
        } catch (Exception e) {
            return llista;
        }
        return llista;
    }

}
