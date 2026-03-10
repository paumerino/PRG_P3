package dades;

public class Demostracions extends Accions {
    private Data dataDisseny;
    private int vegadesOfert;
    private boolean esVigent; // Si és vàlida encara es seguirà oferint.
    private int costCreacio;

    /** 
     * Constructor que rep per paràmetre les dades d'una demostració
     * @param dataDisseny conté la data en què es va dissenyar
     * @param vegadesOfert conté la quantitat de vegades que s'ha ofert la demostració
     * @param esVigent conté si es considera vàlida o no
     * @param costCreacio conté el cost total que suposa
     * @param codi conté el codi identificador
     * @param titol conté el títol de l'acció
     */
    public Demostracions(Data dataDisseny, int vegadesOfert, boolean esVigent, int costCreacio, String codi, String titol){
        super(codi, titol);
        this.dataDisseny = dataDisseny;
        this.vegadesOfert = vegadesOfert;
        this.esVigent = esVigent;
        this.costCreacio = costCreacio;
    }

    /** 
     * Getter per obtenir la data en què es va dissenyar
     * @return la data del disseny de la demostració
     */
    public Data getDataDisseny() {
        return dataDisseny;
    }

    /** 
     * Getter per obtenir la quantitat de vegades que s'ha ofert
     * @return número de vegades oferida
     */
    public int getVegadesOfert() {
        return vegadesOfert;
    }

    /** 
     * Getter per obtenir la validesa
     * @return boleà en funció de si es o no vigent
     */
    public boolean getEsVigent() {
        return esVigent;
    }

    /** 
     * Getter per obtenir el cost total suposat
     * @return el cost total de la creació
     */
    public double getCostCreacio() {
        return costCreacio;
    }

    /**
     * Setter per modificar l'estat de vigencia d'una demostracio
     * @param e nou estat (true/false)
     */
    public void setEsVigent(boolean novaVigencia) {
        esVigent = novaVigencia;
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
     * Mètode toString per mostrar tota la informació de Demostracions
     * @return contingut de l'objecte com una cadena
     */
    @Override
    public String getInfoAccio(){
        return ("\nDemostracio [Data diseny = " + dataDisseny + ", vegades ofert = " + vegadesOfert + ", esVigent = " + esVigent +", cost creacio = " + costCreacio + "]");
    }

    /**
     * Mètode que realitza un duplicat de la demostracio
     */
    public Accions copia() {
        Demostracions copia = new Demostracions(dataDisseny, vegadesOfert, esVigent, costCreacio, codi, titol);
        for (int i = 0; i < this.totalAssociacions; i++) {
            copia.setAssociacions(this.associacions[i].copia());
        }
        return copia;
    }
}
