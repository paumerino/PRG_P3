package dades;

public class Alumnes extends Membres {
    private String siglesEnsenyament;
    private int anys;
    private boolean graduat;

    /**
     * Constructor que rep per paràmetre les dades dels alumnes
     * @param siglesEnsenyament conté les sigles de l'ensenyament on estan matriculats
     * @param anys conté els anys que porten a l'ETSE
     * @param alies conté l'alies identificador
     * @param correuMembre conté l'adreça de correu electrònic
     * @param nomAssociacio conté el nom de l'associacio
     * @param dataAlta conté la data d'alta de l'associació
     * @param dataBaixa conté la data de baixa de l'associació
     */
    public Alumnes (String siglesEnsenyament, int anys, boolean graduat, String alies, String correuMembre, String nomAssociacio, Data dataAlta, Data dataBaixa){
        super(alies, correuMembre, nomAssociacio, dataAlta, dataBaixa);
        this.siglesEnsenyament = siglesEnsenyament;
        this.anys = anys;
        this.graduat = graduat;
    }

    /**
     * Getter per obtenir les sigles de l'ensenyament on estan matriculats
     * @return sigles de l'ensenyament
     */
    public String getSiglesEnsenyament() {
        return siglesEnsenyament;
    }

    /**
     * Getter per obtenir els anys que porten a l'ETSE
     * @return anys a l'ETSE
     */
    public int getAnys() {
        return anys;
    }

    /**
     * Getter per obtenir si l'alumne esta graduat o no
     * @return true/false
     */
    public boolean getGraduat(){
        return graduat;
    }

    /**
     * Mètode toString per mostrar tota la informació d'Alumnes
     * @return el contingut de l'objecte com una cadena
     */
    @Override
    public String toString() {
        return super.toString() + getInfoMembre();
    }

    /** 
	 * Mètode toString per mostrar tota la informació dels Alumnes
	 * @return el contingut de l'objecte com una cadena
	 */
    @Override
    public String getInfoMembre() {
        return "\n\t\t\tAlumne =>\tSigles Ensenyament: " + siglesEnsenyament + " \n\t\t\t\t\tAnys: " + anys + " \n\t\t\t\t\tGraduat: " + graduat;
    }

    /**
     * Mètode que realitza un duplicat de l'alumne
     */
    public Membres copia() {
        return new Alumnes(siglesEnsenyament, anys, graduat, alies, correuMembre, nomAssociacio, dataAlta, dataBaixa);
    }
}
