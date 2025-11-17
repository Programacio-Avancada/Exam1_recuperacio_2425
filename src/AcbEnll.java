public class AcbEnll implements Acb {

    private class NodeA{
        Comparable inf;
        NodeA esq, dret;

        public NodeA(Comparable e) {
            this.inf = e;
            this.esq = null;
            this.dret = null;
        }

        // Exercici 1 – dins NodeA
        public int quants(Comparable e) {
            int quants = 0;
            int a = inf.compareTo(e);
            if (a != 0)
                quants++;
            if (esq != null)
                quants += esq.quants(e);
            if (dret != null)
                quants += dret.quants(e);
            return quants;
        }

        // Mètode afegit per Ej 6
        public int punts(Aspirant e) {
            int a = ((Aspirant) inf).compareTo(e);
            if (a == 0)
                return ((Aspirant) inf).getPuntuacio();
            if (a > 0) {
                if (esq != null)
                    return esq.punts(e);
                return -1;
            } else {
                if (dret != null)
                    return dret.punts(e);
                return -1;
            }
        }
    }

    private NodeA arrel;

    public AcbEnll() {
        arrel = null;
    }

    // Exercici 1
    public int quants(Comparable c) {
        if (arrel == null)
            return 0;
        return arrel.quants(c);
    }

    // Mètode afegit per exercici 6
    public int quantsPunts(int numAspirant) {
        if (arrel == null)
            return -1;
        return arrel.punts(new Aspirant(" ", 0, numAspirant, " "));
    }


    // ------- Implementació bàsica ACB  -------- //

    @Override
    public void Inserir(Comparable e) throws Exception {
        arrel = inserirRec(arrel, e);
    }

    private NodeA inserirRec(NodeA node, Comparable e) throws Exception {
        if (node == null) return new NodeA(e);
        int cmp = e.compareTo(node.inf);
        if (cmp == 0) throw new Exception("Element repetit");
        if (cmp < 0) node.esq = inserirRec(node.esq, e);
        else node.dret = inserirRec(node.dret, e);
        return node;
    }

    @Override
    public boolean Membre(Comparable e) {
        return membreRec(arrel, e);
    }

    private boolean membreRec(NodeA node, Comparable e) {
        if (node == null) return false;
        int cmp = e.compareTo(node.inf);
        if (cmp == 0) return true;
        if (cmp < 0) return membreRec(node.esq, e);
        return membreRec(node.dret, e);
    }

    @Override
    public void Esborrar(Comparable e) throws Exception {
        arrel = esborrarRec(arrel, e);
    }

    private NodeA esborrarRec(NodeA node, Comparable e) throws Exception {
        if (node == null) throw new Exception("No existeix");
        int cmp = e.compareTo(node.inf);

        if (cmp < 0) node.esq = esborrarRec(node.esq, e);
        else if (cmp > 0) node.dret = esborrarRec(node.dret, e);
        else {
            if (node.esq == null) return node.dret;
            if (node.dret == null) return node.esq;

            NodeA min = node.dret;
            while (min.esq != null) min = min.esq;

            node.inf = min.inf;
            node.dret = esborrarRec(node.dret, min.inf);
        }
        return node;
    }

    @Override
    public boolean ArbreBuit() {
        return arrel == null;
    }

    @Override
    public Comparable Arrel() throws Exception {
        if (arrel == null) throw new Exception("Buit");
        return arrel.inf;
    }

    @Override
    public Acb FillEsquerre() throws Exception {
        if (arrel == null) throw new Exception("Buit");
        AcbEnll ae = new AcbEnll();
        ae.arrel = arrel.esq;
        return ae;
    }

    @Override
    public Acb FillDret() throws Exception {
        if (arrel == null) throw new Exception("Buit");
        AcbEnll ae = new AcbEnll();
        ae.arrel = arrel.dret;
        return ae;
    }

    @Override
    public void Buidar() {
        arrel = null; //Garbage Collector ja s'encarregarà d'esborrar tot
    }
}
