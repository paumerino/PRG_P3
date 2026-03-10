package dades;



public abstract class Accions {
    protected String codi; // 3 primeres lletres nomId + num aleatori >=100
    protected String titol;
    protected Membres responsable;
    protected Associacio[] associacions; // Associacio/ns que organitza l'acció
    protected int totalAssociacions; // Numero d'associacions implicades


    /** 
     * Constructor que rep per paràmetre les dades d'una acció
     * @param codi conté el codi identificador
     * @param titol conté el títol de l'acció
     */
    public Accions(String codi, String titol) {
        this.codi = codi;
        this.titol = titol;
        associacions = new Associacio[100];
        totalAssociacions = 0;
    }

    /** 
     * Getter per obtenir el codi identificador
     * @return el codi de l'acció
     */
    public String getCodi() {
        return codi;
    }

    /** 
     * Getter per obtenir el títol de l'acció
     * @return el títol de l'acció
     */
    public String getTitol() {
        return titol;
    }

    /** 
     * Getter per obtenir el membre responsable de l'acció
     * @return el membre representant de l'acció
     */
    public Membres getResponsables() {
        return responsable;
    }

    /**
     * Getter per obtenir el número total de Associacions
     * @return total d'associacions
     */
    public int getTotalAssociacions() {
        return totalAssociacions;
    }

    /** 
     * Getter per obtenir les associacions que organitzen l'acció
     * @return les associacions de l'acció
     */
    public String getAssociacionsOrganitzen() {
        String aux = "Associacions implicades => " + totalAssociacions;
        for (int i = 0; i < totalAssociacions; i++){
            aux = aux + "\n" +associacions[i];
        }
        return aux;
    }
    
    /**
     * Setter per modificar les associacions
     * @param a nova associacio
     */
    public void setAssociacions(Associacio a){
        associacions[totalAssociacions] = a.copia();
        totalAssociacions++;
    }

    /**
     * Setter per indicar les associacions implicades
     * @param x total associacions implicades
     */
    public void setTotalAssociacions(int x){
        totalAssociacions = x;
    }

    /**
     * Setter per modificar el responsable
     * @param m nou membre responsable
     */
    public void setResponsable (Membres m){
        responsable = m.copia();
    }
    
    /** 
     * Mètode toString per mostrar tota la informació de l'Acció
	 * @return el contingut de l'objecte com una cadena
	 */
    public String toString() {
        return ("Codi: " + codi + " \n\t\t\tTitol: " + titol + " \n\tResponsable => " + getResponsables() + "\n\t\t\t" + getAssociacionsOrganitzen());
    }

    public abstract String getInfoAccio(); // Método que deben implementar las subclases

    public abstract Accions copia();

    /** 
     * Métode que valida si es pot o no afegir una associació
     * @param associacio objecte que es vol afegir a la llista
     * @return boleà en funció de si es pot afegir o no
     */
    public boolean esPotAfegirAssociacio(Associacio associacio){
        if (totalAssociacions < associacions.length) {
            associacions[totalAssociacions] = associacio;
            totalAssociacions++;
            return true;
        }
        return false; // Si ja hi ha 3 asociacions, no es poden afegir méss
    }

    public void afegirAssociacio(Associacio a){

    }
}
