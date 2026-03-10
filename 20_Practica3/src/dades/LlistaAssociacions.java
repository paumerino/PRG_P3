package dades;

public class LlistaAssociacions {
    public Associacio[] associacionsList;
    private int nAssociacions;

    /** 
     * Constructor que rep per paràmetre el màxim d'associacions de la llista
     * @param max nombre màxim d'associacions
     */
    public LlistaAssociacions(int max) {
        this.associacionsList = new Associacio[max];
        nAssociacions = 0;
    }

    /** 
     * Getter per obtenir el número d'associacions
     * @return número d'associacions
     */
    public int getNAssociacions() {
        return nAssociacions;
    }

    /** 
	 * Mètode toString per mostrar tota la informació de la llista Associacions
	 * @return el contingut de l'objecte com una cadena
	 */
    public String toStringLlistaAssociacions() {
        String aux;
        aux = "\n\nLlista Associacions => numAssociacions: " +nAssociacions;
        for(int i = 0; i < nAssociacions; i++) {
            aux = aux + "\n\n\n\tAssociacio =>\t" +associacionsList[i];
        }
        return aux;
    }

    /** 
     * Mètode per afegir una associació a la llista
     * @param associacio associació que es vol afegir a la llista
     */
    public void afegirAssociacio(Associacio ass) {
        if (nAssociacions < associacionsList.length) {
            associacionsList[nAssociacions] = ass.copia();   // Cada cop que llegim del fitxer una nova associacio, l'afegim a la llista
            nAssociacions++;
        }
    }

    /**
     * Metode per saber si ja existeix X assocacio
     * @param ass associacio a comprovar
     */
    public void esAssociacio(Associacio ass){
        for(int i = 0; i < associacionsList.length; i++){
            if (associacionsList[i].equals(ass)){
                
            }
        }
    }
}