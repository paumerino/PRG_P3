package dades;

public class LlistaAccions {
    public Accions[] accionsList;
    private int nAccions;

    /** 
     * Constructor que rep per paràmetre el nombre màxim d'accions
     * @param maxAccions màxim d'accions de la llista
     */
    public LlistaAccions(int max) {
        this.accionsList = new Accions[max];
        nAccions = 0;
    }

    /** 
     * Getter per obtenir el número d'accions
     * @return número d'accions
     */
    public int getNAccions() {
        return nAccions;
    }

    /** 
	 * Mètode toString per mostrar tota la informació de la llista Accions
	 * @return el contingut de l'objecte com una cadena
	 */
    public String toStringLlistaAccions() {
        String aux;
        aux = "\nLlista Accions => numAccions: " +nAccions;
        for(int i = 0; i < nAccions; i++) {
            aux = aux + "\n\n\tAccio =>\t" + accionsList[i];
        }
        return aux;
    }

    /** 
     * Mètode per afegir una acció a la llista
     * @param acc acció que es vol afegir a la llista
     */
    public void afegirAccio (Accions acc) {
        if (nAccions < accionsList.length) {
            accionsList[nAccions] = acc.copia();   // Cada cop que llegim del fitxer una nova associacio, l'afegim a la llista
            nAccions++;
        }
    }

    /**
     * OPCIO 4
     * Metode per mostar les dades de la llista d'accions, afegint filtre o no per tipus d'accio
     * @param tipusFiltre filtre de xerrades o demostracio
     * @return dades de les accions que compleixen la condicio en una nova LlistaAccions
     */
    public LlistaAccions mostrarAccionsFiltre(String tipusFiltre) {
        LlistaAccions accionsFiltrades = new LlistaAccions(nAccions);
        for(int i = 0; i < nAccions; i++) {
            // si l'usuari no vol aplicar filtre
            if (tipusFiltre.equalsIgnoreCase("sense")) {
                accionsFiltrades.afegirAccio(accionsList[i]);
                // mirem si l'usuari vol filtrar per xerrades
            } else if (tipusFiltre.equalsIgnoreCase("Xerrades") && accionsList[i] instanceof Xerrades) {
                accionsFiltrades.afegirAccio(accionsList[i]);
                // mirem si l'usuari vol filtrar per demostracio
            } else if (tipusFiltre.equalsIgnoreCase("Demostracio") && accionsList[i] instanceof Demostracions) {
                accionsFiltrades.afegirAccio(accionsList[i]);
            }
        }
        return accionsFiltrades;
    }

    /**
     * OPCIO 5
     * Metode per obtenir i mostrar la llista d'accions que ofereix una associacio concreta
     * @param associacio nom de l'associacio que especifica l'usuari
     * @return dades de les accions que compleixen la condicio en una nova LlistaAccions
     */
    public LlistaAccions obtenirAccionsPerAssociacio(String nomAssociacio) {
        LlistaAccions accionsOferta = new LlistaAccions(nAccions);
        for (int i = 0; i < nAccions; i++) {
            for (int j = 0; j < accionsList[i].getTotalAssociacions(); j++) {
                if (accionsList[i].associacions[j].getNomId().equalsIgnoreCase(nomAssociacio)){
                    accionsOferta.afegirAccio(accionsList[i]);
                }
            }
        }
        return accionsOferta;
    }

    /**
     * OPCIO 6
     * Metode per obtenir i mostrar la llista de xerrades que es duen a terme 
     * en una franja de Datas indicada per teclat
     * @param dataI data inicial de l'usuari
     * @param dataF data final de l'usuari
     * @return dades de les xerrades que compleixen la condicio en una nova LlistaAccions
     */
    public LlistaAccions obtenirXerradesDates(Data dataI, Data dataF) {
        LlistaAccions xerradesFiltrades = new LlistaAccions(nAccions);
        for(int i = 0; i < nAccions; i++) {
            if (accionsList[i] instanceof Xerrades) {
                Xerrades xerrada = (Xerrades) accionsList[i];
                if (xerrada.getDataConcreta().esDataInferiorOigual(dataI) && xerrada.getDataConcreta().esDataInferiorOigual(dataF)) {
                    xerradesFiltrades.afegirAccio(xerrada);
                }
            }
        }
        return xerradesFiltrades;
    }

    /**
     * OPCIO 9
     * Metode per afegir una nova xerrada
     * @param dataExacta data de la xerrada per comprovar que no coincideixi amb cap altra
     * @param nAssistents num d'assistents a la xerrada
     * @param codi codi identificador de la xerrada
     * @param titol titol de la xerrada
     * @param membresXerrada membres que participen a la xerrada
     */
    /*public void afegirXerrada(Data dataExacta, int nAssistents, String codi, String titol, Membres[] membresXerrada) {
        // Mirar si hi ha una xerrada amb el mateix títol
        for(int i = 0; i < nAccions; i++) {
            if(accionsList[i] instanceof Xerrades) {
                Xerrades xerradaActual = (Xerrades) accionsList[i];
                if (xerradaActual.getDataConcreta().equals(dataExacta)) {
                    // Si hi ha una altra xerrada amb la mateixa data, mirem que els membres que presenten no coincideixin
                    String membresExistents = xerradaActual.getMembresXerrada();
                    for(int x = 0; x < membresXerrada.length; x++) {
                        if(!membresExistents.contains(membresXerrada[x].getAlies())) {
                            Xerrades novaXerrada = new Xerrades(dataExacta, nAssistents, codi, titol);
                            // afegim membres
                            for(int y = 0; y < nAccions; y++) {
                                novaXerrada.setMembresXerrada(membresXerrada[i]);
                            }
                            afegirAccio(novaXerrada);
                        }
                    }
                }
            }
        }
    }*/

    /**
     * OPCIO 10
     * Metode per afegir una nova demostracio
     * @param dataDisseny data de disseny de la nova demostracio
     * @param numOfert numero de vegades oferta
     * @param segueixVigent vigencia de la nova demostracio
     * @param costTot cost total de la nova demostracio
     * @param codiident codi identificador de la nova demostracio
     * @param titol titol de la nova demostracio
     * @param responsable membre responsable de la nova demostracio
     */
    public void afegirDemostracio(Data dataDisseny, int numOfert, boolean segueixVigent, int costTot, String codiident, String titol, Membres responsable) {
        // Mirar si hi ha una demostració amb el mateix títol
        for(int i = 0; i < nAccions; i++) {
            if (accionsList[i] instanceof Demostracions) {
                Demostracions demostracioActual = (Demostracions) accionsList[i];
                if (demostracioActual.getTitol().equalsIgnoreCase(titol) && demostracioActual.getEsVigent()) {
                    System.out.println("ERROR, ja existeix una demostracio vigent amb aquest titol");
                } else if (demostracioActual.getDataDisseny().equals(dataDisseny)) {
                    // Si hi ha una altra demostracio amb la mateixa data, mirem que el responsable no coincideixi
                    Membres responsableActual = demostracioActual.getResponsables();
                    if (responsableActual != null && responsableActual.getAlies().equalsIgnoreCase(responsable.getAlies())) {
                        System.out.println("ERROR, el responsable ja té una altra demostracio en aquesta data");
                    } else {
                        Demostracions novaDemostracio = new Demostracions(dataDisseny, numOfert, segueixVigent, costTot, codiident, titol);
                        novaDemostracio.setResponsable(responsable);
                        afegirAccio(novaDemostracio);
                    }
                }
            }
        }
    }

    /**
     * OPCIO 11 a)
     * Metode per consultar i mostrar les dades de les demostracions que es consideren no actives.
     * Calcular el cost economic total que va suposar preparar totes aquestes demostracions
     * @return dades de les demostracions que compleixen la condicio en una nova LlistaAccions
     */
    public LlistaAccions consultarDemostracionsNoActives() {
        int costTotal = 0;
        boolean hihaDemostracionsNoActives = false;
        LlistaAccions demostracionsNoActives = new LlistaAccions(nAccions);
        
        for(int i = 0; i < nAccions; i++) {
            if (accionsList[i] instanceof Demostracions) {
                Demostracions demostracio = (Demostracions) accionsList[i];
                if (demostracio.getEsVigent() == false) {
                    demostracionsNoActives.afegirAccio(accionsList[i]);
                    costTotal += demostracio.getCostCreacio();
                    hihaDemostracionsNoActives = true;
                }
            }
        }

        // preu calcular al main (no printf als metodes)
        if (hihaDemostracionsNoActives) {
            System.out.println("Cost total: " +costTotal);
        } else {
            System.out.println("No hi ha demostracions no actives");
        }
        return demostracionsNoActives;
    }

    /**
     * OPCIO 11 b)
     * Metode per consultar i mostrar les dades de les demostracions que es consideren no actives.
     * Calcular el cost economic total que va suposar preparar totes aquestes demostracions
     * @return dades de les demostracions que compleixen la condicio en una nova LlistaAccions
     */
    public double consultarPreuDemostracionsNoActives() {
        double costTotal = 0;
        LlistaAccions demostracionsNoActives = new LlistaAccions(nAccions);
        
        for(int i = 0; i < nAccions; i++) {
            if (accionsList[i] instanceof Demostracions) {
                Demostracions demostracio = (Demostracions) accionsList[i];
                if (demostracio.getEsVigent() == false) {
                    demostracionsNoActives.afegirAccio(accionsList[i]);
                    costTotal += demostracio.getCostCreacio();
                
                }
            }
        }
        return costTotal;
    }

    /**
     * OPCIO 13
     * Metode per consultar i mostrar les dades de les xerrades que ha tingut més d'un cert nombre
     * indicat d'assistets
     * @param minimAssistents assistents minims que ha de tenir una xerrada per comparar
     * @return dades de les xerrades que compleixen la condicio en una nova LlistaAccions
     */
    public LlistaAccions consultarXerradesNumAssistents(int minimAssistents) {
        LlistaAccions xerradesNumAssistents = new LlistaAccions(nAccions);
        for(int i = 0; i < nAccions; i++) {
            if (accionsList[i] instanceof Xerrades) {
                Xerrades xerrades = (Xerrades) accionsList[i];
                if (xerrades.getNAssistents() >= minimAssistents) {
                    xerradesNumAssistents.afegirAccio(accionsList[i]);
                }
            }
        }
        return xerradesNumAssistents;
    }

        /**
     * MENÚ 15
     * Metode per consultar i mostrar la xerrada que esta millor valorada
     * @return dades de la xerrada millor valorada
     */
    public Xerrades consultarMillorXerrada() {
        Xerrades millorXerrada = null; 
        double millorMitjana = -1;
        int sumaTotal;
        double mitjanaValoracions;
        
        // recorrem tota la llista d'accions
        for (int i = 0; i < nAccions; i++) {
            // verificar si es una Xerrada
            if (accionsList[i] instanceof Xerrades) {
                Xerrades xerrades = (Xerrades) accionsList[i];
                String valoracions = xerrades.getValoracions();
    
                // mirem si la xerrada te valoracions
                if (valoracions != null && valoracions.length() > 0) {
                    sumaTotal = 0;
                    
                    // Separem els numeros del String un per un
                    String[] valoracionsSeparades = valoracions.split("\n"); // Suponemos que las valoraciones están separadas por saltos de línea
    
                    // sumem les valoracions 
                    for (int j = 0; j < valoracionsSeparades.length; j++) {
                        // Agafem el número de cada posicio j
                        String valor = valoracionsSeparades[j];
                        String[] parts = valor.split(":");
                        if (parts.length > 1) {
                            try {
                                int valorNumerico = Integer.parseInt(parts[1].trim());
                                sumaTotal += valorNumerico;
                            } catch (NumberFormatException e) {
                                System.out.println("Valoración no válida: " + valor);
                            }
                        }
                    }
    
                    // calculem la mitjana
                    mitjanaValoracions = (double) sumaTotal / valoracionsSeparades.length;
    
                    // si la mitjana es millor, actualitzem
                    if (mitjanaValoracions > millorMitjana) {
                        millorMitjana = mitjanaValoracions;
                        // guardem la xerrada amb la millor valoracio
                        millorXerrada = xerrades;
                    }
                }
            }
        }
        return millorXerrada;
    }

    /**
     * OPCIO 16
     * Metode per mostrar les dades de les xerrades que fara una persona concreta
     * @param persona membre a buscar
     * @param membresXerrada 
     * @return
     */
    public LlistaAccions obtenirXerradesPerPersona(Membres persona) {
        LlistaAccions aux = new LlistaAccions(200);
        for (int i = 0; i < nAccions; i++) {
            if (accionsList[i] instanceof Xerrades) {
                Xerrades xerrada = (Xerrades) accionsList[i];
                Membres xerradesPersona = xerrada.getResponsables();
                if (xerradesPersona.getAlies().equalsIgnoreCase(persona.getAlies())) {
                    aux.afegirAccio(xerrada);
                }
            }
        }
        return aux;
    }

    /**
     * MENÚ 17
     * Metode per donar de baixa les demostracions que no estiguin actives i que es van dissenyar abans
     * d'una certa data
     * @param dataReferencia data de referencia per comparar
     */
    public void donarBaixaDemostracionsNoActives(Data dataReferencia) {
        int i = 0;
        while(i < nAccions) {
            if (accionsList[i] instanceof Demostracions) {
                Demostracions demostracio = (Demostracions) accionsList[i];
                // Verificar si la demostracio no esta activa i si es va dissenyar abans de dataReferencia
                if ((demostracio.getEsVigent() == false) && (demostracio.getDataDisseny().esDataInferiorOigual(dataReferencia))) {
                    // Donar de baixa
                    for(int j = i; j < nAccions - 1; j++) {
                        accionsList[j] = accionsList[j + 1];
                    }
                    nAccions--;
                } else
                    i++;
            } else
                i++;
        }
    }

    public String subllistaDemostracions(Data dataReferencia) {
        String resultat = "";
        int comptador = 0;
        for(int i = 0; i < nAccions; i++) {
            if (accionsList[i] instanceof Demostracions) {
                Demostracions dem = (Demostracions) accionsList[i];
                if (dem.getDataDisseny().esDataInferiorOigual(dataReferencia)) {
                    resultat += dem.toString() + "\n";
                    comptador++;
                }
            }
        }
        resultat += "\n\nNumero de demostracions trobades" +comptador;
        return resultat;
    }
}