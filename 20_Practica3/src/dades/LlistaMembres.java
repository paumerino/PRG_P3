package dades;



public class LlistaMembres {
    public Membres[] membresList;
    private int nMembres;

    /** 
     * Constructor que rep el màxim de la llista 
     * @param max nombre màxim de membres 
     */
    public LlistaMembres(int max) {
        this.membresList = new Membres[max];
        this.nMembres = 0;
    }

    /** 
     * Getter per obtenir el nombre total de membres
     * @return nombre de membres
     */
    public int getNMembres() {
        return nMembres;
    }

    /** 
	 * Mètode toString per mostrar tota la informació de la llista Membres
	 * @return el contingut de l'objecte com una cadena
	 */
    public String toStringLlistaMembres() {
        String aux;
        aux = "\nLlista Membres => numMembres: " +nMembres;
        for(int j = 0; j < nMembres; j++) {
            aux = aux + "\n\n\n\tMembre => " +membresList[j]+ "\t";
        }
        return aux;
    }

    /** 
     * Mètode per afegir un membre a la llista
     * @param m membre per afegir
     */
    public void afegirMembre (Membres m){
        if (nMembres < membresList.length){
            membresList[nMembres] = m.copia();  // Cada cop que llegim del fitxer un nou membre, l'afegim a la llista
            nMembres++;
        }
    }

    /**
     * Metode per buscar el total d'associacions a les que pertany un membre (max 3)
     * @param nom nom del membre
     * @return numero total d'associacions a les que pertany
     */
    public int buscarNumAssociacions (String nom){
        int total = 0;
        
        for (int i = 0; i < nMembres; i++){
            if (membresList[i].getAlies().equalsIgnoreCase(nom)){
                total++;
            }
        } 
        return total;
    }

    /**
     * Getter per saber el número total de memebres que te un associacio
     * @param ass
     * @return
     */
    public int getNumMembresDunaAss (String ass){
        int total = 0;
        for (int i = 0; i < nMembres; i++){
            if (membresList[i].getNomAssociacio().equalsIgnoreCase(ass) && membresList[i].getDataBaixa() == null){
                total++;
            }
        }
        return total;
    }

    /** 
     * Mètode per controlar el màxim d'associacions a les que pertany un membre
     * @return boleà si es pot o no afegir una associacio
     */
    public boolean esPotAfegirAssociacio(String alies) {
        int associacionsMembre = 0;
        for (int i = 0; i < nMembres ; i++){
            if (membresList[i].getAlies().equalsIgnoreCase(alies)){
                associacionsMembre++;
            }
        }
        if (associacionsMembre < 3) {
            return true;
        }
        else
            return false;
    }

    /**
     * Mètode per cercar un membre per àlies.
     * @param alies El àlies del membre que volem cercar.
     * @return l'objecte Membres si el troba, o null si no existeix.
     */
    public Membres cercaMembrePerAlies(String alies) {
        for (int i = 0; i < nMembres; i++) {
            if (membresList[i].getAlies().equalsIgnoreCase(alies)) {
                return membresList[i]; // Retorna el membre trobat
            }
        }
        return null; // No s'ha trobat cap membre amb l'àlies indicat
    }

    /**
     * OPCIO 2
     * Metode per mostrar les dades de la llista de membres que formen part d'una associacio,
     * afegint filtre per a professors, alumnes o ambdos
     * @param nomAssociacio nom de la associacio per comparar
     * @param tipusFiltre filtre de professor, alumne o ambdos
     * @return dades dels membres que compleixen la condicio en una nova LlistaMembres
     */
    public LlistaMembres mostrarMembresAssociacio(String nomAssociacio, String tipusFiltre) {
        LlistaMembres membresFiltrats = new LlistaMembres(nMembres);
        for(int i = 0; i < nMembres; i++) {
            // Filtrem per associació
            if (membresList[i].getNomAssociacio().equalsIgnoreCase(nomAssociacio)) {
                //Filtrem pel tipus de membre
                if (tipusFiltre.equalsIgnoreCase("professor") && membresList[i] instanceof Profes) {
                    // afegim professor a la llista
                    membresFiltrats.afegirMembre(membresList[i]);
                } else if (tipusFiltre.equalsIgnoreCase("alumne") && membresList[i] instanceof Alumnes) {
                    // afegim alumne a la llista
                    membresFiltrats.afegirMembre(membresList[i]);
                } else if (tipusFiltre.equalsIgnoreCase("ambdos") && (membresList[i] instanceof Profes || membresList[i] instanceof Alumnes)) {
                    // afegim membre filtrat a la llista
                    membresFiltrats.afegirMembre(membresList[i]);
                }
            }
        }
        return membresFiltrats;
    }

    /**
     * OPCIO 3
     * Metode per mostrar les dades de la llista de membres actius, que formen part de qualsevol 
     * associacio, afegint filtre per a professors, alumnes o ambdos
     * @param tipusFiltre filtre de professor, alumne o ambdos
     * @return dades dels membres que compleixen la condicio en una nova LlistaMembres
     */
    public LlistaMembres mostrarMembresActiusFiltre(String tipusFiltre) {
        LlistaMembres membresActius = new LlistaMembres(nMembres);
        for(int i = 0; i < nMembres; i++) {
            // estan actius si data de baixa es null
            if (membresList[i].getDataBaixa() == null) {
                //Filtrem pel tipus de membre
                if (tipusFiltre.equalsIgnoreCase("professor") && membresList[i] instanceof Profes) {
                    // afegim professor actiu a la llista
                    membresActius.afegirMembre(membresList[i]);
                } else if (tipusFiltre.equalsIgnoreCase("alumne") && membresList[i] instanceof Alumnes) {
                    // afegim alumne actiu a la llista
                    membresActius.afegirMembre(membresList[i]);
                } else if (tipusFiltre.equalsIgnoreCase("ambdos") && (membresList[i] instanceof Profes || membresList[i] instanceof Alumnes)) {
                    // afegim membre actiu a la llista
                    membresActius.afegirMembre(membresList[i]);
                }
            }
        }
        return membresActius;
    }

    /*
     * MENÚ 8
     */
    public void altaMembreAssociacio(Membres membre, String alies, String correuMembre, String nomAss, Data dataAlta, Data dataBaixa, String tipusMembre) {
        if (membre == null) { //Això es si el membre és nou.
            Membres nouMembre = null;
            if (tipusMembre.equalsIgnoreCase("professor")) {
                nouMembre = new Profes("DEIM", 101, alies, correuMembre, nomAss, dataAlta, dataBaixa);
            } else if (tipusMembre.equalsIgnoreCase("alumne")) {
                nouMembre = new Alumnes("GEI", 2, false, alies, correuMembre, nomAss, dataAlta, dataBaixa);
            }
            if (nouMembre != null) {
                nouMembre.setNumAssociacions(1); 
                afegirMembre(nouMembre);
                System.out.println("Nou membre afegit correctament!");
            } else {
                System.out.println("Error: Tipus de membre desconegut.");
            }
        } else if (membre.getNumAssociacions() >= 3) {
            System.out.println("ERROR, el membre ja està inscrit en 3 associacions.");
        } else {
            if (membre.getNomAssociacio().equalsIgnoreCase(nomAss)) {
                System.out.println("ERROR, el membre ja està inscrit en aquesta associació.");
            } else {
                membre.setNumAssociacions(membre.getNumAssociacions() + 1);
                membre.setDataAlta(dataAlta);
                membre.nomAssociacio = nomAss;
                System.out.println("El membre ha estat afegit a la nova associació.");
            }
        }
    }

    /**
     * OPCIO 12
     * Metode per calcular la persona mes activa, es a dir, la que participa en mes associacions.
     * @return dades del membre mes actiu
      */
    public Membres calcularPersonaMesActiva() {
        int majorAssociacions = 0;
        Membres personaMesActiva = null;
        Data dataMesAntiga = null;
    
        for (int i = 0; i < nMembres; i++) {
            Membres[] membres = membresList;
            int numeroAssociacionsParticipa = membres[i].getNumAssociacions();
            Data dataAntiga = membres[i].getDataAlta();
    
            if ((numeroAssociacionsParticipa > majorAssociacions) || (numeroAssociacionsParticipa == majorAssociacions && (dataMesAntiga == null || dataAntiga.esDataInferiorOigual(dataMesAntiga)))) {
                personaMesActiva = membres[i];
                majorAssociacions = numeroAssociacionsParticipa;
                dataMesAntiga = dataAntiga;
            }
        }
        return personaMesActiva;
    }
}
