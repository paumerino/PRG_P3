package dades;

public class Associacio {
    private String nomId;
    private String correuAssociacio; // Les classes filles no hereten aquest atribut
    private String[] siglesTitulacions;
    private int totalTitulacions;
    private Membres[] carrecsMembres;  // càrrecs dels membres (president[0], secretari[1], tresorer[2])
    private int nMembres;

    /** 
     * Constructor que rep per paràmetre els atributs d'una associació
     * @param nomId conté el nom identificador
     * @param correuAssociacio conté el correu de contacte
     * @param siglesTitulacio conté les sigles de la titulació
     * @param totalTitulacions conté el total de titulacions
     */
    public Associacio (String nomId, String correuAssociacio){
        this.nomId = nomId;
        this.correuAssociacio = correuAssociacio;
        carrecsMembres = new Membres[3];
        nMembres = 0;
        siglesTitulacions = new String[100];
        totalTitulacions = 0;
    }

    /** 
     * Getter per obtenir el nom identificador
     * @return el nom identificador
     */
    public String getNomId() {
        return nomId;
    }
    
    /** 
     * Getter per obtenir el correu de contacte
     * @return el correu de l'associació
     */
    public String getCorreuAssociacio() {
        return correuAssociacio;
    }


    /**
     * Mètode per obtenir l'array de les titulacions 
     * @return el vector sencer de les titulacions 
     */
    public String[] getSiglesTitulacionsList() {
        return siglesTitulacions;
    }

    /**
     * Mètode per obtenir l'array dels carrecs membres
     * @return el vector sencer dels carrecs membres
     */
    public Membres[] getCarrecMembresList(){
        return carrecsMembres;
    }

    /** 
     * Getter per obtenir les sigles de les titulacions
     * @return les sigles de la titulacions dels membres de l'associació
     */
    public String getSiglesTitulacions() {
        String aux;         // suposem que no hi hauran titulacions repetides, si dos membres son GEI, a l'associació només sortirà una vegada "GEI"
        aux = "\ttotalTitulacions: " +totalTitulacions+ "\n\t\t\t\t\t\tTitulacions:";
        for(int i = 0; i < totalTitulacions; i++) {
            aux = aux + "\t" +siglesTitulacions[i]+ "\n\t\t\t\t\t\t\t";
        }
        return aux;
    }

    /** 
     * Getter per obtenir els membres de la xerrada (president, secretari, tresorer)
     * @return els membres d'una xerrada
     */
    public String getCarrecsMembres() {
        String aux;
        aux = "\tnMembres: " +3;
        aux = aux + "\n\n\tPresident: " +carrecsMembres[0]+ "\n\n\tSecretari: " +carrecsMembres[1]+ "\n\n\tTresorer: " +carrecsMembres[2]+ "\t";
        return aux;
    }

    /** 
     * Getter per obtenir el total de titulacions
     * @return el total de titulacions
     */
    public int getTotalTitulacions() {
        return totalTitulacions;
    }

    /**
     * Setter per modificar els carrecs dels membres
     * @param m membre al qual canviar-li el carrec
     */
    public void setCarrecsMembres(Membres m) {
        carrecsMembres[nMembres] = m.copia();
        nMembres++;
    }

    /**
     * Setter per modificar les sigles d'una titulacio
     * @param s noves sigles
     */
    public void setSiglesTitulacions(String s) {
        siglesTitulacions[totalTitulacions] = s;
        totalTitulacions++;
    }
    
    /** 
     * Mètode toString per mostrar tota la informació de la Associació
     * @return el contingut de l'objecte com una cadena
     */
    public String toString() {
        return ("\t\t\tNom: " + nomId + " \n\t\t\tCorreu associacio: " + correuAssociacio + "\n\t\t\tSigles titulacio => "
                + getSiglesTitulacions() + "\n\tCarrecs membres => " + getCarrecsMembres());
    }

    /**
     * Mètode que realitza un duplicat d'una associacio
     * @return
     */
    public Associacio copia() {
        Associacio aux = new Associacio(this.nomId, this.correuAssociacio);
        
        // Copiar les titulacions (còpia profunda)
        aux.siglesTitulacions = new String[this.totalTitulacions];
        for (int i = 0; i < this.totalTitulacions; i++) {
            aux.siglesTitulacions[i] = this.siglesTitulacions[i];
        }
        aux.totalTitulacions = this.totalTitulacions;
    
        // Copiar altres atributs si cal
        aux.carrecsMembres = this.carrecsMembres.clone();
        aux.nMembres = this.nMembres;
    
        return aux;
    }
}
