package dades;


public abstract class Membres {
    protected Data dataAlta;
    protected Data dataBaixa;
    protected String alies;
    protected String correuMembre;
    protected String nomAssociacio; 
    protected int numAssociacions; // Nombre d'associacions en què està la persona actualment
    protected static int maxAssociacions = 3; // Constant control restricció
    
    /** 
     * Constructor que rep les dades d'un membre
     * @param alies conté l'alies identificador
     * @param correuMembre conté l'adreça de correu electrònic
     * @param numAssociacions conté el número d'associacions
     * @param dataAlta conté la data d'alta de l'associació
     * @param dataBaixa conté la data de baixa de l'associació
     */
    public Membres(String alies, String correuMembre, String nomAssociacio, Data dataAlta, Data dataBaixa){
        this.alies = alies;
        this.correuMembre = correuMembre;
        this.nomAssociacio = nomAssociacio; 
        this.dataAlta = dataAlta; 
        this.dataBaixa = dataBaixa;
    }

    /** 
     * Getter per obtenir l'alies identificador
     * @return alies del membre
     */
    public String getAlies() {
        return alies;
    }

    /** 
     * Getter per obtenir l'adreça de correu electrònic
     * @return el correu del membre
     */
    public String getCorreuMembre() {
        return correuMembre;
    }

    /**
     * Getter per obtenir el nom de l'associacio
     * @return nom de l'associacio
     */
    public String getNomAssociacio() {
        return nomAssociacio;
    }

    /** 
     * Getter per obtenir el número d'associacions a les que pertanyen
     * @return el número d'associacions 
     */
    public int getNumAssociacions() {
        return numAssociacions;
    }

    /** 
     * Getter per obtenir la data d'alta del membre
     * @return la data d'alta 
     */
    public Data getDataAlta() {
        return dataAlta;
    }

    /** 
     * Getter per obtenir la data de baixa del membre
     * @return la data de baixa
     */
    public Data getDataBaixa() {
        return dataBaixa;
    }

    /** 
     * Getter per obtenir el número màxim d'associacions a les que pot pertanyer un membre
     * @return el número màxim d'associacions 
     */
    public static int getMaxAssociacions() {
        return maxAssociacions;
    }

    /** 
     * Setter per modificar la data de baixa
     * @param dataBaixa conté la data de baixa en la que el membre deixa de ser de l'associacio
     */
    public void setDataBaixa(Data dataBaixa) {
        this.dataBaixa = dataBaixa;
    }

    /**
     * Setter per modificar la data de alta
     * @param dataAlta conté la data de alta en la que el membre comença a ser de l'associacio
     */
    public void setDataAlta(Data dataAlta) {
        this.dataAlta = dataAlta;
    }

    /** 
     * Setter per modificar el número d'associacions
     * @param x nova associacio
     */
    public void setNumAssociacions (int x){
        numAssociacions = x;
    }

    /** 
	 * Mètode toString per mostrar tota la informació del Membre
	 * @return el contingut de l'objecte com una cadena
	 */
    public String toString() {
        return ("\tAlies: " + alies + " \n\t\t\tCorreu: " + correuMembre + " \n\t\t\tData alta: " + dataAlta + " \n\t\t\tData baixa: " + dataBaixa + " \n\t\t\tNom associacio: " + nomAssociacio);
    }

    public abstract String getInfoMembre();

    public abstract Membres copia();
}
