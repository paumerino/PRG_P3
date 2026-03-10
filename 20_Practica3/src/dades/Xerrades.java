package dades;

public class Xerrades extends Accions {
    private Data dataConcreta; // No es pot repetir mai una xerrada
    private Membres[] membresXerrada; // Dades dels membres (màx 3) que han fet la xerrada
    private int nElem; // Numero de membres fent la xerrada
    private int nAssistents;
    private int[] valoracions; // Entre 0 i 10
    private int nValoracions;
    
    /** 
     * Constructor que rep les dades d'una xerrada
     * @param dataConcreta conté la data en què s'ha fet
     * @param nAssistents conté el número d'assistents a la xerrada
     * @param codi conté el codi identificador
     * @param titol conté el títol de l'acció
     */
    public Xerrades(Data dataConcreta, int nAssistents, String codi, String titol){
        super(codi, titol);
        this.dataConcreta = dataConcreta;
        this.nAssistents = nAssistents;
        valoracions = new int [100];
        nValoracions = 0;
        membresXerrada = new Membres[3];
        nElem = 0;
    }

    /** 
     * Getter per obtenir la data en què s'ha fet
     * @return la data en la que es va impartir una xerrada
     */
    public Data getDataConcreta() {
        return dataConcreta;
    }

    /** 
     * Getter per obtenir els membres de la xerrada
     * @return els membres d'una xerrada
     */
    public String getMembresXerrada() {
        String aux;
        aux = ", membres xerrada => total " +nElem;
        for(int i = 0; i < nElem; i++) {
            aux = aux + "\n\tMembres xerrada: " +membresXerrada[i]+ "\t";
        }
        return aux;
    }

    /** 
     * Getter per obtenir el número d'assistents a la xerrada
     * @return el nombre d'assistents
     */
    public int getNAssistents() {
        return nAssistents;
    }

    /** 
     * Getter per obtenir les valoracions individuals de la xerrada
     * @return les valoracions d'una xerrada
     */
    public String getValoracions() {
        String aux;
        aux = "Valoracions => total " +nValoracions;
        for(int i = 0; i < nValoracions; i++) {
            aux = aux + "\n\tValoracions: " +valoracions[i]+ "\t";
        }
        return aux;
    }

    /**
     * Setter per modificar les valoracions
     * @param x nova valoracio
     */
    public void setValoracions(int x){
        valoracions[nValoracions] = x;
        nValoracions++;
    }

    /**
     * Setter per modificar els membres de cada xerrada
     * @param m nou membre
     */
    public void setMembresXerrada(Membres m) {
        membresXerrada[nElem] = m.copia();
        nElem++;
    }
    
    /**
     * Mètode toString per mostrar tota la informació dels Professors
     * @return el contingut de l'objecte com una cadena
     */
    @Override
    public String toString() {
        return super.toString() + getInfoAccio();
    }

    /** 
     * Mètode toString per mostrar tota la informació de Xerrades
     * @return contingut de l'objecte com una cadena
     */
    @Override
    public String getInfoAccio() {
        return ("\nXerrada [Data concreta = " + dataConcreta + getMembresXerrada() + "\nassistents = " + nAssistents +", valoracions = " + getValoracions() + "]");
    }

    /**
     * Mètode que realitza un duplicat d'una xerrada
     */
    @Override
    public Accions copia() {
        Xerrades copia = new Xerrades(dataConcreta, this.nAssistents, this.codi, this.titol);
        copia.setResponsable(this.responsable.copia());
        for (int i = 0; i < this.totalAssociacions; i++) {
            copia.setAssociacions(this.associacions[i].copia());
        }
        for (int i = 0; i < this.nElem; i++) {
            copia.setMembresXerrada(this.membresXerrada[i].copia());
        }
        for (int i = 0; i < this.nValoracions; i++) {
            copia.setValoracions(this.valoracions[i]);
        }
        return copia;
    }

    /**
     * MENÚ 15
     * Metode per consultar i mostrar la xerrada que esta millor valorada
     * @return dades de la xerrada millor valorada
     */
    public double consultarMillorXerrada() {
        double millorMitjana = 0; 
        int sumaTotal = 0;
        double mitjanaValoracions;
    
        for (int i = 0; i < nValoracions; i++) {
            sumaTotal += valoracions[i];
            mitjanaValoracions = sumaTotal / nValoracions;
            if (mitjanaValoracions > millorMitjana) {
                millorMitjana = mitjanaValoracions;
            }
        }
        return millorMitjana;
    }
}



