public interface Acb {
    void Inserir(Comparable e) throws Exception;
    // excepció si l’element a inserir ja està a l’arbre
    void Esborrar(Comparable e) throws Exception;
    // excepció si l’element a esborrar no està a l’arbre
    boolean Membre(Comparable e);
    // true si l’element està a l’arbre, fals en cas contrari
    Comparable Arrel() throws Exception;
    // Si no és buit, retorna el contingut de l’arrel, en cas
// contrari llança una excepció
    Acb FillEsquerre() throws Exception;
    // si l’arbre this està buit llança excepció
    Acb FillDret() throws Exception;
    // si l’arbre this està buit llança una excepció
    boolean ArbreBuit();
    void Buidar();
}
