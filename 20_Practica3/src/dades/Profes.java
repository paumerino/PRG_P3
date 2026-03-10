package dades;

public class Profes extends Membres {
    private String nomDep;
    private int numDesp;

    /** 
     * Constructor que rep les dades d'un professor
     * @param nomDep conté el nom del departament
     * @param numDesp conté el número de despatx
     * @param alies conté l'alies identificador
     * @param correuMembre conté l'adreça de correu electrònic
     * @param nomAssociacions conté el número d'associacions
     * @param dataAlta conté la data d'alta de l'associació
     * @param dataBaixa conté la data de baixa de l'associació
     */
    public Profes (String nomDep, int numDesp, String alies, String correuMembre, String nomAssociacio, Data dataAlta, Data dataBaixa){
        super(alies, correuMembre, nomAssociacio, dataAlta, dataBaixa);
        this.nomDep = nomDep;
        this.numDesp = numDesp;
    }

    /** 
     * Getter per obtenir el nom del departament
     * @return el nom del departament
     */
    public String getNomDep() {
        return nomDep;
    }

    /** 
     * Getter per obtenir el número de despatx
     * @return el númeo de despatx
     */
    public int getNumDesp() {
        return numDesp;
    }
    
    /**
     * Mètode toString per mostrar tota la informació dels Professors
     * @return el contingut de l'objecte com una cadena
     */
    @Override
    public String toString() {
        return super.toString() + getInfoMembre();
    }

    /** 
	 * Mètode toString per mostrar tota la informació dels Professors
	 * @return el contingut de l'objecte com una cadena
	 */
    @Override
    public String getInfoMembre() {
        return "\n\t\t\tProfe =>\tNom Departament: " + nomDep + " \n\t\t\t\t\tNúmero Despatx: " + numDesp;
    }

    /**
     * Mètode que realitza un duplicat del professor
     */
    public Membres copia() {
        return new Profes(nomDep, numDesp, alies, correuMembre, nomAssociacio, dataAlta, dataBaixa);
    }
}

