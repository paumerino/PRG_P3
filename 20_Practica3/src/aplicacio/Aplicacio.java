package aplicacio;
import java.util.Random;
//import java.util.NoSuchElementException;
import java.util.Scanner;
import java.io.*;



import dades.*;

public class Aplicacio {
    static Scanner teclat = new Scanner(System.in);
    
    public static void main(String[] args) {
        try {
            // Inicialización de listas
            LlistaMembres MembresLlista = new LlistaMembres(200); 
            LlistaAssociacions AssociacionsLlista = new LlistaAssociacions(200); 
            LlistaAccions AccionsLlista = new LlistaAccions(200);

            // Lectura de los ficheros
            llegirFitxerMembres("membres.txt", MembresLlista);
            llegirFitxerAssociacions("associacions.txt", AssociacionsLlista, MembresLlista);
            llegirFitxerAccions("accions.txt", AccionsLlista, AssociacionsLlista, MembresLlista);
            // Mostrar resultados para comprobar que las listas están bien generadas
            //Membres
            //System.out.println("\n\nLlista de Membres:");
            //System.out.println(MembresLlista.toStringLlistaMembres());
            //Associacions
            System.out.println("\n\nLlista d'Associacions:");
            System.out.println(AssociacionsLlista.toStringLlistaAssociacions());
            crearFitBinari(AssociacionsLlista, MembresLlista);
            //Accions
            //System.out.println("\n\nLlista d'Accions:"); 
            //System.out.println(AccionsLlista.toStringLlistaAccions());

            int opcio = 0;
            do{
                mostrarMenu();
                // Leer la opción del usuario
                try {
                    System.out.println("\nSelecciona una opció: (entre 1 i 18)");
                    opcio = Integer.parseInt(teclat.nextLine());
                }
                catch (NumberFormatException e) {
                    System.out.println("\nIntrodueix un número vàlid.");
                    
                }
                    switch (opcio) {
                        case 1:
                            System.out.println(AssociacionsLlista.toStringLlistaAssociacions());
                            break; 
                        
                        case 2: 
                            opcio2(MembresLlista, AssociacionsLlista);
                            break; 
                        
                        case 3: 
                            opcio3(MembresLlista);
                            break;
                        
                        case 4: 
                            opcio4(AccionsLlista);
                            break; 

                        case 5: 
                            opcio5(AccionsLlista, AssociacionsLlista);
                            break;

                        case 6: 
                            opcio6(AccionsLlista);
                            break;

                        
                        case 7: 
                            opcio7(AssociacionsLlista);
                            break;

                        case 8: 
                            opcio8(MembresLlista, AssociacionsLlista); 
                            break;
                            
                        case 9: 
                            opcio9(AccionsLlista, MembresLlista, AssociacionsLlista);
                            break;

                        case 10: 
                            opcio10(AccionsLlista, MembresLlista, AssociacionsLlista);
                            break;

                        case 11: 
                            opcio11(AccionsLlista);
                            break;

                        case 12: 
                            opcio12(MembresLlista); 
                            break;

                        case 13: 
                            opcio13(AccionsLlista);
                            break;

                        /*case 14: 
                            opcio14(dades);
                            break;*/

                        case 15: 
                            opcio15(AccionsLlista);
                            break;

                        case 16: 
                            opcio16(AccionsLlista, MembresLlista);
                            break;

                        case 17: 
                            opcio17(AccionsLlista);
                            break;
                    }    
                } while (opcio != 18);         
            }
            catch (IOException e) {
                System.out.println("Error al llegir els fitxers: " + e.getMessage());
                e.printStackTrace();
            }      
        }

    //FITXER MEMBRES

    private static void llegirFitxerMembres(String nomFitxer, LlistaMembres MembresLlista) throws IOException{
        BufferedReader fitxer = new BufferedReader(new FileReader("membres.txt"));
        String linia, tipusPesona, alies, correuMembre, nomAssociacio, siglesEnsenyament = null, nomDep = null;
        int anys = -1, numDesp = -1, dia, mes, any;
        boolean graduat = false;
        Data dataAlta = null, dataBaixa = null;
        String[] trossos, dataList, dataList2;

        String capçalera = fitxer.readLine();
        System.out.println(capçalera);

        linia = fitxer.readLine();
        while (linia != null) {
            
            trossos = linia.split(";");
            tipusPesona = trossos[0];
            alies = trossos[1];
            correuMembre = trossos[2];
            nomAssociacio = trossos[3];

            if (!trossos[4].equalsIgnoreCase("NULL"))
                siglesEnsenyament = trossos[4];
            if (!trossos[5].equalsIgnoreCase("NULL"))
                anys = Integer.parseInt(trossos[5]);
            if (!trossos[6].equalsIgnoreCase("NULL"))
                numDesp = Integer.parseInt(trossos[6]);
            if (!trossos[7].equalsIgnoreCase("NULL"))
                nomDep = trossos[7];
            if (!trossos[8].equalsIgnoreCase("NULL")){
                dataList = trossos[8].split("-");
                dia = Integer.parseInt(dataList[0]);
                mes = Integer.parseInt(dataList[1]);
                any = Integer.parseInt(dataList[2]);
                dataAlta = new Data (dia, mes, any);
            }
            else
                dataAlta = null;

            if (!trossos[9].equalsIgnoreCase("NULL")){
                dataList2 = trossos[9].split("-");
                dia = Integer.parseInt(dataList2[0]);
                mes = Integer.parseInt(dataList2[1]);
                any = Integer.parseInt(dataList2[2]);
                dataBaixa = new Data (dia, mes, any);
            }
            else
                dataBaixa = null;


            if (!trossos[10].equalsIgnoreCase("NULL")) 
                graduat = Boolean.parseBoolean(trossos[10]);
            

            if (tipusPesona.equals("alumne")){
                Membres alumne = new Alumnes(siglesEnsenyament, anys, graduat, alies, correuMembre, nomAssociacio, dataAlta, dataBaixa);
                alumne.setNumAssociacions(MembresLlista.buscarNumAssociacions(alumne.getAlies()));
                MembresLlista.afegirMembre(alumne);
            }
            else if (tipusPesona.equals("professor")){
                Membres profes = new Profes(nomDep, numDesp, alies, correuMembre, nomAssociacio, dataAlta, dataBaixa);
                profes.setNumAssociacions(MembresLlista.buscarNumAssociacions(profes.getAlies()));
                MembresLlista.afegirMembre(profes);
            }

            linia = fitxer.readLine();
        }

        fitxer.close();
    }


    //LLEGIR FITXER ASSOCIACIONS DE TEXT

    private static void llegirFitxerAssociacions (String nomFitxer, LlistaAssociacions AssociacionsLlista, LlistaMembres MembresLlista){
        BufferedReader lectura; 
        String linia, nomId, correuAssociacio;
        int i;
        String[] trossos, siglesTitulacions, membres;
    
        try {
            lectura = new BufferedReader(new FileReader(nomFitxer));
        
            String capçalera = lectura.readLine();
            System.out.println(capçalera);

            linia = lectura.readLine();
            while (linia != null) {
                Associacio ass;
                trossos = linia.split(";");
                nomId = trossos[0];
                correuAssociacio = trossos[1];
                ass = new Associacio(nomId, correuAssociacio);

                siglesTitulacions = trossos[2].split(",");
                for (i = 0; i < siglesTitulacions.length; i++){
                    ass.setSiglesTitulacions(siglesTitulacions[i]);
                }

                membres = trossos[3].split(",");
                for (i = 0; i < membres.length; i++){
                    ass.setCarrecsMembres(assignarMembre(membres[i], MembresLlista));
                }

                AssociacionsLlista.afegirAssociacio(ass);

                linia = lectura.readLine();
            }
            lectura.close();
        

		} catch (FileNotFoundException e) {
			System.out.println("El fitxer d'entrada no existeix");
		} catch (IOException e) {
			System.out.println("Algun error amb els fitxers");
		}
    }

    // A PARTIR DE LA LLISTA, CREAR EL FITXER D'ASSOCIACIONS BINARI
    private static void crearFitBinari (LlistaAssociacions associacionsLlista, LlistaMembres MembresLlista){
        try {
            // Abrir el fichero de salida binario
            DataOutputStream fitxerSortida = new DataOutputStream(new FileOutputStream("associacions.bin"));
            
            // Recorrer la lista de asociaciones y escribir sus datos en el fichero binario
            for (int i = 0; i < associacionsLlista.getNAssociacions(); i++) {
                Associacio ass = associacionsLlista.associacionsList[i];
                
                // Escribir el 'nomId' 
                fitxerSortida.writeUTF(ass.getNomId());
                
                // Escribir el 'correuAssociacio'
                fitxerSortida.writeUTF(ass.getCorreuAssociacio());
                
                // Escribir las siglas de titulaciones (accediendo directamente al array)
                String[] siglesTitulacions = ass.getSiglesTitulacionsList(); 
                for (int j = 0; j < siglesTitulacions.length; j++) {
                    fitxerSortida.writeUTF(siglesTitulacions[j]);  // Escribimos cada sigla
                }
            
                // Escribir los càrrecs membres 
                Membres[] carrrecMembres = ass.getCarrecMembresList(); 
                for (int j = 0; j < carrrecMembres.length; j++) {
                    fitxerSortida.writeUTF(carrrecMembres[j].getAlies()); 
                }
            }
            
            // Cerrar fichero bin
            fitxerSortida.close();
            System.out.println("El archivo binario se ha creado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo binario: " + e.getMessage());
        }
    }


    /*
     *       fitxerSortida = new ObjectOutputStream(new FileOutputStream("associacions.bin"));
     *                 ObjectOutputStream fitxerSortida;
     *                 fitxerSortida.writeObject(ass); //escrivim la instancia al fitxer serialitzat
     *  fitxerSortida.close();
     */

    //FITXER ACCIONS

    private static void llegirFitxerAccions (String nomFitxer, LlistaAccions AccionsLlista, LlistaAssociacions AssociacionsLlista, LlistaMembres MembresLlista) throws IOException {
        BufferedReader fitxer = new BufferedReader(new FileReader("accions.txt"));
        String linia, accio, codi, titol, responsable;
        int i, vegadesOfert = -1, nAssistents = -1, costCreacio = -1, totalAssociacions, dia, mes, any;
        Data dataAccio = null;
        boolean esVigent = false;
        int [] valoracions;
        String[] trossos, associacions, membresXerrada, valoracionsString, dataList;

        String capçalera = fitxer.readLine();
        System.out.println(capçalera);

        linia = fitxer.readLine();
        while (linia != null) {
            trossos = linia.split(";");
            accio = trossos[0];
            codi = trossos[1];
            titol = trossos[2];

            if (!trossos[5].equalsIgnoreCase("NULL")){
                dataList = trossos[5].split("-");
                dia = Integer.parseInt(dataList[0]);
                mes = Integer.parseInt(dataList[1]);
                any = Integer.parseInt(dataList[2]);
                dataAccio = new Data (dia, mes, any);
            }
            else
                dataAccio = null;

            if (!trossos[6].equalsIgnoreCase("NULL"))
                vegadesOfert = Integer.parseInt(trossos[6]);
            if (!trossos[7].equalsIgnoreCase("NULL"))
                esVigent = Boolean.parseBoolean(trossos[7]);
            if (!trossos[8].equalsIgnoreCase("NULL"))
                costCreacio = Integer.parseInt(trossos[8]);
            if (!trossos[10].equalsIgnoreCase("NULL"))
                nAssistents = Integer.parseInt(trossos[10]);
            totalAssociacions = 0;

            if (accio.equalsIgnoreCase("Demostracio")){
                Accions acc1 = new Demostracions(dataAccio, vegadesOfert, esVigent, costCreacio, codi, titol);
                
                responsable = trossos[3];
                acc1.setResponsable(assignarMembre(responsable, MembresLlista));
                associacions = trossos[4].split(",");
                for (i = 0; i < associacions.length; i++){
                    totalAssociacions++;
                    acc1.setAssociacions(assignarAssociacio(associacions[i], AssociacionsLlista));
                }
                acc1.setTotalAssociacions(totalAssociacions);

                AccionsLlista.afegirAccio(acc1);
            }
            else if (accio.equalsIgnoreCase("Xerrades")){
                Accions acc2 = new Xerrades(dataAccio, nAssistents, codi, titol);
                
                responsable = trossos[3];
                acc2.setResponsable(assignarMembre(responsable, MembresLlista));

                associacions = trossos[4].split(",");
                for (i = 0; i < associacions.length; i++){
                    totalAssociacions++;
                    acc2.setAssociacions(assignarAssociacio(associacions[i], AssociacionsLlista));
                }
                acc2.setTotalAssociacions(totalAssociacions);

                membresXerrada = trossos[9].split(",");
                for (i = 0; i < membresXerrada.length; i++){
                    ((Xerrades)acc2).setMembresXerrada(assignarMembre(membresXerrada[i], MembresLlista));
                }
                
                valoracionsString = trossos[11].split(",");
                valoracions = new int[valoracionsString.length];
                // Convertir cada elemento a entero
                for (i = 0; i < valoracionsString.length; i++) {
                    valoracions[i] = Integer.parseInt(valoracionsString[i]);
                }

                for (i = 0; i < valoracions.length; i++){
                    ((Xerrades)acc2).setValoracions(valoracions[i]);
                }

                AccionsLlista.afegirAccio(acc2);
            }

            linia = fitxer.readLine();
        }
        fitxer.close();
    }


    // METODES PER GUARDAR A LLISTES

    private static Membres assignarMembre(String alies, LlistaMembres membresList) {
        for (int i = 0; i < membresList.getNMembres(); i++) {
            if (membresList.membresList[i].getAlies().equalsIgnoreCase(alies)) {
                return (membresList.membresList[i]).copia();
            }
        }
        return null; // Si no es troba el membre, retorna null
    }

    private static Associacio assignarAssociacio(String nomId, LlistaAssociacions associacionsList) {
        for (int i = 0; i < associacionsList.getNAssociacions(); i++) {
            if (associacionsList.associacionsList[i].getNomId().equalsIgnoreCase(nomId)) {
                return (associacionsList.associacionsList[i]).copia();
            }
        }
        return null; // Si no es troba l'associació, retorna null
    }

    /*
    Metodes per: 
        Consultes: COMPROVAR VALIDESA DELS PARAMETRES ESCRITS PEL TECLAT.
        Quan afegim: COMPROVAR QUE NO EXISTEIXEN.
    */

    public static boolean associacioExisteix (LlistaAssociacions llista, String nom){
        boolean trobat = false;

        for (int i = 0; i < llista.getNAssociacions() && !trobat; i++){
            if (llista.associacionsList[i].getNomId().equalsIgnoreCase(nom)){
                trobat = true;
            }
        }

        return trobat;
    }

    public static boolean correuAssociacioExisteix (LlistaAssociacions llista, String correu){
        boolean trobat = false;

        for (int i = 0; i < llista.getNAssociacions() && !trobat; i++){
            if (llista.associacionsList[i].getCorreuAssociacio().equalsIgnoreCase(correu)){
                trobat = true;
            }
        }

        return trobat;
    }

    public static boolean correuMembreExisteix (LlistaMembres llista, String correu){
        boolean trobat = false;

        for (int i = 0; i < llista.getNMembres() && !trobat; i++){
            if (llista.membresList[i].getCorreuMembre().equalsIgnoreCase(correu)){
                trobat = true;
            }
        }

        return trobat;
    }

    public static boolean siglesDepartamentExisteix (LlistaMembres llista, String sigles) {
        boolean trobat = false;

        for (int i = 0; i < llista.getNMembres() && !trobat; i++) {
            if (llista.membresList[i] instanceof Profes) {
                String siglesOriginals = ((Profes) llista.membresList[i]).getNomDep();
                if (siglesOriginals.equalsIgnoreCase(sigles)) {
                    trobat = true;
                }
            }
        }
        return trobat;
    }

    public static boolean numeroDespatxExisteix (LlistaMembres llista, int numDespatx) {
        boolean trobat = false;

        for (int i = 0; i < llista.getNMembres() && !trobat; i++) {
            if (llista.membresList[i] instanceof Profes) {
                int numDesp = ((Profes) llista.membresList[i]).getNumDesp();
                if (numDesp == numDespatx) {
                    trobat = true;
                }
            }
        }
        return trobat;
    }

    public static boolean siglesCarreraEstudiantExisteix(LlistaAssociacions llista, String sigles){
        boolean trobat = false;
        String[] siglesList;

        for (int i = 0; i < llista.getNAssociacions() && !trobat; i++){
            siglesList = llista.associacionsList[i].getSiglesTitulacionsList();
            for (int j = 0; j < siglesList.length; j++){
                if (siglesList[j].equalsIgnoreCase(sigles)){
                    trobat = true;
                }
            }
        }

        return trobat;
    }

    public static boolean codiAccionsExisteix (LlistaAccions llista, String codi) {
        boolean trobat = false;

        for (int i = 0; i < llista.getNAccions() && !trobat; i++) {
            if (llista.accionsList[i].getCodi().equalsIgnoreCase(codi)) {
                trobat = true;
            }
        }

        return trobat;
    }

    public static boolean titolXerradaExisteix (LlistaAccions llista, String titol) {
        boolean trobat = false;

        for (int i = 0; i < llista.getNAccions() && !trobat; i++) {
            if ((llista.accionsList[i].getTitol().equalsIgnoreCase(titol)) && (llista.accionsList[i] instanceof Xerrades)) {
                trobat = true;
            }
        }

        return trobat;
    }

    public static boolean titolDemostracioExisteix (LlistaAccions llista, String titol) {
        boolean trobat = false;

        for (int i = 0; i < llista.getNAccions() && !trobat; i++) {
            if ((llista.accionsList[i].getTitol().equalsIgnoreCase(titol)) && (llista.accionsList[i] instanceof Demostracions)) {
                trobat = true;
            }
        }

        return trobat;
    }

    public static boolean membreExisteix (LlistaMembres llista, String nom){
        boolean trobat = false;

        for (int i = 0; i < llista.getNMembres() && !trobat; i++){
            if (llista.membresList[i].getAlies().equalsIgnoreCase(nom)){
                trobat = true;
            }
        }

        return trobat;
    }

    public static String responsableFormaPart (LlistaMembres llista, String[] associacions, String responsable) {
        boolean trobat = false;
        String ass = null;
        int i;

        for (i = 0; i < llista.getNMembres() && !trobat; i++) {
            for (int j = 0; j < associacions.length && !trobat; j++) {
                if ((llista.membresList[i].getAlies().equalsIgnoreCase(responsable)) && (llista.membresList[i].getNomAssociacio().equalsIgnoreCase(associacions[j]))) {
                    trobat = true;
                }
            }
        }

        if (trobat)
            ass = llista.membresList[i].getNomAssociacio();

        return ass;
    }

    public static boolean responsablePresent (LlistaMembres llista, String responsable, String[] noms) {
        boolean trobat = false;

        for (int i = 0; i < noms.length && !trobat; i++) {
            if (noms[i].equalsIgnoreCase(responsable)) {
                trobat = true;
            }
        }

        return trobat;
    }

    // metodes auxiliars per opcio8
    public static String[] quinesAssociacionsPersona(LlistaMembres llista, String persona) {
        int index = 0;
        int numAss = llista.buscarNumAssociacions(persona);
        String[] associacionsFormaPart = new String[numAss];
        
        for (int i = 0; i < llista.getNMembres(); i++) {
            if (llista.membresList[i].getAlies().equalsIgnoreCase(persona)) {
                associacionsFormaPart[index] = llista.membresList[i].getNomAssociacio();
                index++;
            }
        }
        return associacionsFormaPart;
    }

    /*public static boolean siglesEnAssociacio(LlistaAssociacions llista, String ass, String sigles){
        String[] siglesList;
        boolean trobat = true;
        for (int i = 0; i < llista.getNAssociacions(); i++){
            if (llista.associacionsList[i].getNomId().equalsIgnoreCase(ass)){
                siglesList = llista.associacionsList[i].getSiglesTitulacionsList();
                for (int j = 0; j < siglesList.length; j++){
                    if (siglesList[j].equalsIgnoreCase(sigles)){

                    }
            }
        }
        return trobat;
    }*/

    //MOSTRAR MENU

    private static void mostrarMenu() {
        System.out.println("\n\nMenú:");
        System.out.println("\n\t1. Mostrar les dades de la llista d'associacions.");
        System.out.println("\t2. Mostrar les dades dels membres que formen part d'una associació.");
        System.out.println("\t3. Mostrar les dades dels membres actius.");
        System.out.println("\t4. Mostrar les dades de la llista d'accions.");
        System.out.println("\t5. Obtenir i mostrar la llista d'accions que ofereix una associació.");
        System.out.println("\t6. Obtenir i mostrar la llista de xerrades en una franja de temps.");
        System.out.println("\t7. Afegir una nova associació");
        System.out.println("\t8. Donar d'alta un membre a una associació.");
        System.out.println("\t9. Afegir una nova xerrada.");
        System.out.println("\t10. Afegir una nova demostració");
        System.out.println("\t11. Consultar i mostrar les dades de demostracions no actives.");
        System.out.println("\t12. Calcular la persona més activa.");
        System.out.println("\t13. Consultar i mostrar les dades de xerrades amb més assistència.");
        System.out.println("\t14. Valorar una xerrada per part d'un assistent.");
        System.out.println("\t15. Consultar i mostrar la xerrada millor valorada");
        System.out.println("\t16. Mostrar dades de la xerrada d'una certa persona.");
        System.out.println("\t17. Donar de baixa demostracions no actives i dissenyades abans d'una certa data.");
        System.out.println("\t18. Sortir de l'aplicació.");
    }

    //Metodes per demanar les DATES
    
    private static Data demanarDataAlta() {
        Data dataAlta;
        int dia, mes, any;
        
        System.out.println("Data Alta: (dd-mm-yyyy)");
        do{
            System.out.println("Dia?");
            dia = Integer.parseInt(teclat.nextLine());
            if (dia < 1 || dia > 31)
                System.out.println("\nDia incorrecte");
        } while(dia < 1 || dia > 31);
        do{
            System.out.println("Mes?");
            mes = Integer.parseInt(teclat.nextLine());
            if (mes < 1 || mes > 12)
                System.out.println("\nMes incorrecte");
        } while(mes < 1 || mes > 12);
        do{
            System.out.println("Any?");
            any = Integer.parseInt(teclat.nextLine());
            if (any < 1 || any > 2024)
                System.out.println("\nAny incorrecte");
        } while(any < 1 || any > 2024);
        
        dataAlta = new Data (dia, mes, any);
        return dataAlta;
    }

    private static Data demanarDataIniciConsultes() {
        Data dataInici;
        int diaI, mesI, anyI;
        
        System.out.println("Data inici: (dd-mm-yyyy)");
        do{
            System.out.println("Dia?");
            diaI = Integer.parseInt(teclat.nextLine());
            if (diaI < 1 || diaI > 31)
                System.out.println("\nDia incorrecte");
        } while(diaI < 1 || diaI > 31);
        do{
            System.out.println("Mes?");
            mesI = Integer.parseInt(teclat.nextLine());
            if (mesI < 1 || mesI > 12)
                System.out.println("\nMes incorrecte");
        } while(mesI < 1 || mesI > 12);
        do{
            System.out.println("Any?");
            anyI = Integer.parseInt(teclat.nextLine());
            if (anyI < 1 || anyI > 2024)
                System.out.println("\nAny incorrecte");
        } while(anyI < 1 || anyI > 2024);
        
        dataInici = new Data (diaI, mesI, anyI);
        return dataInici;
    }

    private static Data demanarDataFiConsultes() {
        Data dataFi;
        int diaF, mesF, anyF;
        
        System.out.println("\nData fi: (dd-mm-yyyy)");
        do{
            System.out.println("Dia?");
            diaF = Integer.parseInt(teclat.nextLine());
            if (diaF < 1 || diaF > 31)
                System.out.println("\nDia incorrecte");
        } while(diaF < 1 || diaF > 31);
        do{
            System.out.println("Mes?");
            mesF = Integer.parseInt(teclat.nextLine());
            if (mesF < 1 || mesF > 12)
            System.out.println("\nMes incorrecte");
        } while(mesF < 1 || mesF > 12);
        do{
            System.out.println("Any?");
            anyF = Integer.parseInt(teclat.nextLine());
            if (anyF < 1 || anyF > 2024)
            System.out.println("\nAny incorrecte");
        } while(anyF < 1 || anyF > 2024);
        
        dataFi = new Data (diaF, mesF, anyF);
        return dataFi;
    }

    private static Data demanarDataXerrada() {
        Data dataXerrada;
        int diaX, mesX, anyX;
        
        System.out.println("\nData de la xerrada: (dd-mm-yyyy)");
        do{
            System.out.println("Dia?");
            diaX = Integer.parseInt(teclat.nextLine());
            if (diaX < 1 || diaX > 31)
                System.out.println("\nDia incorrecte");
        } while(diaX < 1 || diaX > 31);
        do{
            System.out.println("Mes?");
            mesX = Integer.parseInt(teclat.nextLine());
            if (mesX < 1 || mesX > 12)
            System.out.println("\nMes incorrecte");
        } while(mesX < 1 || mesX > 12);
        do{
            System.out.println("Any?");
            anyX = Integer.parseInt(teclat.nextLine());
            if (anyX < 1)
            System.out.println("\nAny incorrecte");
        } while(anyX < 1);
        
        dataXerrada = new Data (diaX, mesX, anyX);
        return dataXerrada;
    }

    private static Data demanarDataDemostracio() {
        Data dataDemostracio;
        int diaD, mesD, anyD;
        
        System.out.println("\nData de la xerrada: (dd-mm-yyyy)");
        do{
            System.out.println("Dia?");
            diaD = Integer.parseInt(teclat.nextLine());
            if (diaD < 1 || diaD > 31)
                System.out.println("\nDia incorrecte");
        } while(diaD < 1 || diaD > 31);
        do{
            System.out.println("Mes?");
            mesD = Integer.parseInt(teclat.nextLine());
            if (mesD < 1 || mesD > 12)
            System.out.println("\nMes incorrecte");
        } while(mesD < 1 || mesD > 12);
        do{
            System.out.println("Any?");
            anyD = Integer.parseInt(teclat.nextLine());
            if (anyD < 1)
            System.out.println("\nAny incorrecte");
        } while(anyD < 1);
        
        dataDemostracio = new Data (diaD, mesD, anyD);
        return dataDemostracio;
    }

    private static Data demanarDataReferencia() {
        Data dataReferencia;
        int diaR, mesR, anyR;
        
        System.out.println("\nData de la xerrada: (dd-mm-yyyy)");
        do{
            System.out.println("Dia?");
            diaR = Integer.parseInt(teclat.nextLine());
            if (diaR < 1 || diaR > 31)
                System.out.println("\nDia incorrecte");
        } while(diaR < 1 || diaR > 31);
        do{
            System.out.println("Mes?");
            mesR = Integer.parseInt(teclat.nextLine());
            if (mesR < 1 || mesR > 12)
            System.out.println("\nMes incorrecte");
        } while(mesR < 1 || mesR > 12);
        do{
            System.out.println("Any?");
            anyR = Integer.parseInt(teclat.nextLine());
            if (anyR < 1)
            System.out.println("\nAny incorrecte");
        } while(anyR < 1);
        
        dataReferencia = new Data (diaR, mesR, anyR);
        return dataReferencia;
    }

    // OPCIONS DEL MENU
    
    public static void opcio2(LlistaMembres llista, LlistaAssociacions llista2){
        System.out.println("Associacio?");
        String nom = teclat.nextLine();

        while (!associacioExisteix(llista2, nom))
        {
            System.out.println("Aquesta associacio no existeix. Indica una associacio");
            nom = teclat.nextLine();
        }

        System.out.println("Filtre? (professor/alumne/ambdos)");
        String filtre = teclat.nextLine();

        while ((!filtre.equalsIgnoreCase("professor")) && (!filtre.equalsIgnoreCase("alumne")) && (!filtre.equalsIgnoreCase("ambdos")))
        {
            System.out.println("Filtre incorrecte. Indica un filtre");
            filtre = teclat.nextLine();
        }

        LlistaMembres subllista = llista.mostrarMembresAssociacio(nom, filtre);
        System.out.println(subllista.toStringLlistaMembres());
    }

    public static void opcio3(LlistaMembres llista){
        System.out.println("Filtre? (professor/alumne/ambdos)");
        String filtre = teclat.nextLine();
        
        while ((!filtre.equalsIgnoreCase("professor")) && (!filtre.equalsIgnoreCase("alumne")) && (!filtre.equalsIgnoreCase("ambdos")))
        {
            System.out.println("Filtre incorrecte. Indica un filtre");
            filtre = teclat.nextLine();
        }

        LlistaMembres subllista = llista.mostrarMembresActiusFiltre(filtre);
        System.out.println(subllista.toStringLlistaMembres());
    }

    public static void opcio4(LlistaAccions llista){
        System.out.println("Filtre? (Xerrades/Demostracio/sense)");
        String filtre = teclat.nextLine();

        while ((!filtre.equalsIgnoreCase("Xerrades")) && (!filtre.equalsIgnoreCase("Demostracio")) && (!filtre.equalsIgnoreCase("sense")))
        {
            System.out.println("Filtre incorrecte. Indica un filtre");
            filtre = teclat.nextLine();
        }
        LlistaAccions subllista = llista.mostrarAccionsFiltre(filtre);
        System.out.println(subllista.toStringLlistaAccions());
    }

    public static void opcio5(LlistaAccions llista, LlistaAssociacions llista2){
        System.out.println("Associacio?");
        String nom = teclat.nextLine();

        while (!associacioExisteix(llista2, nom))
        {
            System.out.println("Aquesta associacio no existeix, indica una associacio");
            nom = teclat.nextLine();
        }

        LlistaAccions subllista = llista.obtenirAccionsPerAssociacio(nom);
        System.out.println(subllista.toStringLlistaAccions());
    }

    public static void opcio6(LlistaAccions llista) {

        Data dataInici, dataFi;
        do{
            dataInici = demanarDataIniciConsultes();
            dataFi = demanarDataFiConsultes();
            if (dataFi.esDataInferiorOigual(dataInici))
                System.out.println("La data final no pot ser anterior a la data inicial. Torna a introduir les dates");
        } while(dataFi.esDataInferiorOigual(dataInici));
        
        LlistaAccions subllista = llista.obtenirXerradesDates(dataInici, dataFi);

        if (subllista.getNAccions() > 0) {
            System.out.println("Xerrades dins de la franja de dates:");
            System.out.println(subllista.toStringLlistaAccions());
        } else {
            System.out.println("No hi ha xerrades dins de la franja de dates especificada.");
        }
    }
    
    public static void opcio7(LlistaAssociacions llista) {
        System.out.println("Afegir una nova associació:");
        System.out.println("Nom de l'associació?");
        String nom = teclat.nextLine();

        while (associacioExisteix(llista, nom)) // Per veure si ja existeix una associacio amb aquest nom
        {
            System.out.println("Aquesta associacio ja existeix. Indica una nova associacio");
            nom = teclat.nextLine();
        }
        System.out.println("Correu de l'associació?");
        String correuAssociacio = teclat.nextLine();

        while (correuAssociacioExisteix(llista, correuAssociacio)) // Per veure si ja existeix una associacio amb aquest correu.
        {
            System.out.println("Aquest correu d'associacio ja existeix. Indica un correu");
            correuAssociacio = teclat.nextLine();
        }

        // Crear i afegir l'associació
        Associacio novaAssociacio = new Associacio(nom, correuAssociacio);
        llista.afegirAssociacio(novaAssociacio);
        System.out.println("Associació afegida correctament!");
        // per comprovar per pantalla que s'afegia bé l'associació
        //System.out.println("\n\nLlista d'Associacions:");
        //System.out.println(llista.toStringLlistaAssociacions());

        System.out.println(llista.toStringLlistaAssociacions());
    }

    public static void opcio8(LlistaMembres llista, LlistaAssociacions llista2) {
            Data dataAlta;
            System.out.println("Introdueix el membre que s'ha de donar d'alta: ");
            String persona = teclat.nextLine();
            Membres membreAlta = llista.cercaMembrePerAlies(persona);
            if (membreAlta == null) { // Membre nou
                System.out.println("El membre no existeix. Creant un nou membre...");
                System.out.println("Nom de l'associació en la que et vols donar d'alta: ");
                String associacioAlta = teclat.nextLine();
                while (!associacioExisteix(llista2, associacioAlta)) // Per veure si existeix alguna associacio amb aquest nom
                {
                    System.out.println("Aquesta associacio no existeix. Indica una nova associacio");
                    associacioAlta = teclat.nextLine();
                }
                dataAlta = demanarDataAlta();
                System.out.println("Introdueix el correu del membre: ");
                String correu = teclat.nextLine();
                // mirem si ja existeix una associacio amb aquest correu.
                while (correuMembreExisteix(llista, correu)) {
                    System.out.println("Aquest correu de membre ja existeix. Indica un correu");
                    correu = teclat.nextLine();
                }

                System.out.println("El membre és un professor o un alumne? (professor/alumne): ");
                String tipusMembre = teclat.nextLine();
                // mirem si el que escriu l'usuari es correcte
                while ((!tipusMembre.equalsIgnoreCase("professor")) && (!tipusMembre.equalsIgnoreCase("alumne"))) {
                    System.out.println("Filtre incorrecte. Indica un filtre");
                    tipusMembre = teclat.nextLine();
                }

                if (tipusMembre.equalsIgnoreCase("professor")) {
                    System.out.println("Introdueix les sigles del departament del professor: ");
                    String departament = teclat.nextLine();
                    // mirem si les sigles del departament son correctes
                    while (!siglesDepartamentExisteix(llista, departament)) {
                        System.out.println("Aquest departament no existeix. Indica un departament");
                        departament = teclat.nextLine();
                    }
                    
                    System.out.println("Introdueix el despatx del professor: ");
                    int despatx = Integer.parseInt(teclat.nextLine());
                    // mirem si el despatx ja esta ocupat (utilitzat per un altre profe / numero utilitzat)
                    while (numeroDespatxExisteix(llista, despatx)) {
                        System.out.println("Aquest despatx ja esta ocupat. Introdueix un altre numero de despatx");
                        despatx = Integer.parseInt(teclat.nextLine());
                    }
                    membreAlta = new Profes(departament, despatx, persona, correu, associacioAlta, dataAlta, null);
                
                } else if (tipusMembre.equalsIgnoreCase("alumne")) {
                    System.out.println("Introdueix les sigles de la carrera de l'estudiant: ");
                    String sigles = teclat.nextLine();
                    // mirem si les sigles existeixen
                    while (!siglesCarreraEstudiantExisteix(llista2, sigles)) {
                        System.out.println("Aquesta carrera no existeix. Indica unes altres sigles");
                        sigles = teclat.nextLine();
                    }

                    System.out.println("Està graduat l'estudiant? (true/false): ");
                    String respostaGraduat = teclat.nextLine();
                    // mirem si el que escriu l'usuari es correcte
                    while ((!respostaGraduat.equalsIgnoreCase("true")) && (!respostaGraduat.equalsIgnoreCase("false"))) {
                        System.out.println("Estat incorrecte. Indica si esta graduat (true/false)");
                        respostaGraduat = teclat.nextLine();
                    }
                    boolean estaGraduat = false;
                    if (respostaGraduat.equalsIgnoreCase("true")) {
                        estaGraduat = true;
                    }

                    System.out.println("Quants anys porta l'estudiant a l'ETSE?: ");
                    int anysETSE = Integer.parseInt(teclat.nextLine());
                    // mirem que el numero no sigui negatiu i que no porti mes de 15 anys a la universitat
                    while (anysETSE < 0 || anysETSE > 15) {
                        System.out.println("Anys incorrectes. Introdueix un numero valid");
                        anysETSE = Integer.parseInt(teclat.nextLine());
                    }
                    membreAlta = new Alumnes(sigles, anysETSE, estaGraduat, persona, correu, associacioAlta, dataAlta, null);

                    // Comprovar si les sigles de la titulacio existeixen en la associacio indicada, si no, afegir-les

                    /*if (siglesEnAssociacio (llista, associacioAlta, sigles)){

                    }*/

                }
                llista.afegirMembre(membreAlta);
                
                System.out.println("Nou membre ( " + membreAlta.getAlies() + " ) afegit correctament!");
                System.out.println(llista.toStringLlistaMembres());
            } else { // Membre existent
                if (llista.esPotAfegirAssociacio(membreAlta.getAlies())){ // esta en menys de 3 associacions
                    String novaAss;
                    boolean jaInscrit;
                    do {
                        System.out.println("A quina associacio es vol donar d'alta?");
                        novaAss = teclat.nextLine();
                        // mirem si l'associacio existeix
                        while (!associacioExisteix(llista2, novaAss))
                        {
                            System.out.println("Aquesta associacio no existeix, indica una associacio");
                            novaAss = teclat.nextLine();
                        }
                        // mirem en quines associacions ja esta inscrit el membre
                        String[] associacionsPersona = quinesAssociacionsPersona(llista, persona);
                        jaInscrit = false;
                        for (int j = 0; j < associacionsPersona.length && !jaInscrit; j++) {
                            if (associacionsPersona[j].equalsIgnoreCase(novaAss)) {
                                jaInscrit = true;
                            }
                        }
                        if (jaInscrit) {
                            System.out.println("Error, el membre ja esta inscrit en aquesta associacio. Introdueix una diferent");
                        }
                    } while(jaInscrit);
                    dataAlta = demanarDataAlta();

                    membreAlta.setNumAssociacions(membreAlta.getNumAssociacions() + 1);
                    if (membreAlta instanceof Alumnes){
                        String siglesEnsenyament = ((Alumnes)membreAlta).getSiglesEnsenyament();
                        int anys = ((Alumnes)membreAlta).getAnys();
                        boolean graduat = ((Alumnes)membreAlta).getGraduat();
                        Membres nouAlumne = new Alumnes(siglesEnsenyament, anys, graduat, membreAlta.getAlies(), membreAlta.getCorreuMembre(), novaAss, dataAlta, null);
                        llista.afegirMembre(nouAlumne);
                    }
                    else if (membreAlta instanceof Profes){
                        String nomDep = ((Profes)membreAlta).getNomDep();
                        int numDesp = ((Profes)membreAlta).getNumDesp();
                        Membres nouProfe = new Profes(nomDep, numDesp, membreAlta.getAlies(), membreAlta.getCorreuMembre(), novaAss, dataAlta, null);
                        llista.afegirMembre(nouProfe);
                    }
                    System.out.println("Nova associacio ( " + novaAss + " ) afegida correctament a " + membreAlta.getAlies() + " !");
                    System.out.println(llista.toStringLlistaMembres());
                } else { // ja esta en 3
                    System.out.println("Error, el membre ja esta inscrit en 3 associacions.");
                }
            }
    }

    public static void opcio9(LlistaAccions llista, LlistaMembres llista2, LlistaAssociacions llista3) {
        System.out.println("Afegir una nova xerrada");
        System.out.println("Títol de la xerrada?");
        String titol = teclat.nextLine();
        // mirem si el titol de la xerrada existeix
        while (titolXerradaExisteix(llista, titol)) {
            System.out.println("Aquest titol de xerrada ja existeix, introdueix un altre titol");
            titol = teclat.nextLine();
        }

        System.out.println("Data de la xerrada: ");
        Data dataXerrada = demanarDataXerrada();
        
        System.out.println("Nombre d'assistents?");
        int nAssistents = Integer.parseInt(teclat.nextLine());
        // mirem que el nombre d'assistents no sigui negatiu ni major que 50
        while (nAssistents < 0 || nAssistents > 50) {
            System.out.println("Numero incorrecte, introdueix un numero positiu <= 50");
            nAssistents = Integer.parseInt(teclat.nextLine());
        }

        System.out.println("Quantes associacions organitzaran la xerrada? (1, 2, o 3)");
        int numAss = Integer.parseInt(teclat.nextLine());
        while (numAss < 1 || numAss > 3) {
            System.out.println("Quantitat d'associacions incorrecta, introdueix un numero entre 1 i 3");
            numAss = Integer.parseInt(teclat.nextLine());
        }

        System.out.println("Quines associacions organitzaran la xerrada?");
        String[] novaAss = new String[numAss];
        for(int i = 0; i < novaAss.length; i++) {
            System.out.println("Associacio " +(i + 1));
            novaAss[i] = teclat.nextLine();
            // mirem si l'associacio existeix
            while (!associacioExisteix(llista3, novaAss[i]))
            {
                System.out.println("Aquesta xerrada no existeix, indica una altra xerrada");
                novaAss[i] = teclat.nextLine();
            }
        }
        
        String responsable; 
        String associacioFormaPart;
        do {
            System.out.println("Responsable de la xerrada?");
            responsable = teclat.nextLine();
            while (!membreExisteix(llista2, responsable)) {
                System.out.println("Aquest membre no existeix, introdueix un altre membre existent");
                responsable = teclat.nextLine();
            }
            associacioFormaPart = responsableFormaPart(llista2, novaAss, responsable);
            if (associacioFormaPart == null) {
                System.out.println("El responsable no forma part de cap de les associacions especificades anteriorment");
            }
        } while (responsableFormaPart(llista2, novaAss, responsable) == null);

        String lletresCodi = associacioFormaPart.substring(0, 3).toUpperCase();

        Random random = new Random();
        int numAleatori = 100 + random.nextInt(Integer.MAX_VALUE - 100);

        // codi generat automaticament a partir de la associacio i un numero random
        String codi = lletresCodi + numAleatori;

        Accions novaXerrada = new Xerrades(dataXerrada, nAssistents, codi, titol);
        // FALLA AQUI
        novaXerrada.setResponsable(assignarMembre(responsable, llista2));

        // guardem associacions que participen a la xerrada
        for (int i = 0; i < novaAss.length; i++) {
            novaXerrada.setAssociacions(assignarAssociacio(novaAss[i], llista3));
        }

        System.out.println("Quants membres impartiran la xerrada? (1, 2, o 3)");
        int numMembres = Integer.parseInt(teclat.nextLine());
        while (numMembres < 1 || numMembres > 3) {
            System.out.println("Quantitat d'associacions incorrecta, introdueix un numero entre 1 i 3");
            numMembres = Integer.parseInt(teclat.nextLine());
        }

        String[] membresXerrada;
        do {
            System.out.println("Quins membres impartiran la xerrada?");
            membresXerrada = new String[numMembres];
            for(int i = 0; i < membresXerrada.length; i++) {
                System.out.println("Membre " +(i + 1));
                membresXerrada[i] = teclat.nextLine();
                // mirem si l'associacio existeix
                while (!membreExisteix(llista2, membresXerrada[i]))
                {
                    System.out.println("Aquest membre no existeix, indica un membre existent");
                    membresXerrada[i] = teclat.nextLine();
                }
            }

            if (!responsablePresent(llista2, responsable, membresXerrada)) {
                System.out.println("Un dels membres ha de ser el responsable! Introdueix un altre membre");
            }
        } while (!responsablePresent(llista2, responsable, membresXerrada));

        for (int i = 0; i < membresXerrada.length; i++) {
            ((Xerrades)novaXerrada).setMembresXerrada(assignarMembre(membresXerrada[i], llista2));
        }
        int valoracioAleatoria;
        for (int i = 0; i < nAssistents; i++) {
            Random random2 = new Random();
            valoracioAleatoria = random2.nextInt(11);
            ((Xerrades)novaXerrada).setValoracions(valoracioAleatoria);
        }

        llista.afegirAccio(novaXerrada);
        System.out.println("Xerrada afegida correctament!");
        System.out.println(llista.toStringLlistaAccions());
    }

    public static void opcio10(LlistaAccions llista, LlistaMembres llista2, LlistaAssociacions llista3){
        System.out.println("Afegir una nova demostracio");
        System.out.println("Títol de la demostracio?");
        String titol = teclat.nextLine();
        // mirem si el titol de la xerrada existeix
        while (titolDemostracioExisteix(llista, titol)) {
            System.out.println("Aquest titol de demostracio ja existeix, introdueix un altre titol");
            titol = teclat.nextLine();
        }

        System.out.println("Data de la demostracio: ");
        Data dataDemostracio = demanarDataXerrada();
        
        System.out.println("Vegades ofert?");
        int numVegOfert = Integer.parseInt(teclat.nextLine());
        // mirem que el nombre d'assistents no sigui negatiu ni major que 50
        while (numVegOfert < 0) {
            System.out.println("Numero incorrecte, introdueix un numero positiu");
            numVegOfert = Integer.parseInt(teclat.nextLine());
        }

        System.out.println("La demostracio segueix vigent? (true/false): ");
        String respostaEsVigent = teclat.nextLine();
        // mirem si el que escriu l'usuari es correcte
        while ((!respostaEsVigent.equalsIgnoreCase("true")) && (!respostaEsVigent.equalsIgnoreCase("false"))) {
            System.out.println("Estat incorrecte. Indica si esta graduat (true/false)");
            respostaEsVigent = teclat.nextLine();
        }
        boolean vigencia = false;
        if (respostaEsVigent.equalsIgnoreCase("true")) {
            vigencia = true;
        }

        System.out.println("Cost de la demostracio?");
        int costTotalCreacio = Integer.parseInt(teclat.nextLine());
        while (costTotalCreacio < 0) {
            System.out.println("Numero incorrecte, introdueix un numero positiu");
            costTotalCreacio = Integer.parseInt(teclat.nextLine());
        }

        System.out.println("Quantes associacions organitzaran la demostracio? (1, 2, o 3)");
        int numAss = Integer.parseInt(teclat.nextLine());
        while (numAss < 1 || numAss > 3) {
            System.out.println("Quantitat d'associacions incorrecta, introdueix un numero entre 1 i 3");
            numAss = Integer.parseInt(teclat.nextLine());
        }

        System.out.println("Quines associacions organitzaran la demostracio?");
        String[] novaAss = new String[numAss];
        for(int i = 0; i < novaAss.length; i++) {
            System.out.println("Associacio " +(i + 1));
            novaAss[i] = teclat.nextLine();
            // mirem si l'associacio existeix
            while (!associacioExisteix(llista3, novaAss[i]))
            {
                System.out.println("Aquesta associacio no existeix, indica una associacio");
                novaAss[i] = teclat.nextLine();
            }
        }
        
        String responsable; 
        String associacioFormaPart;
        do {
            System.out.println("Responsable de la demostracio?");
            responsable = teclat.nextLine();
            while (!membreExisteix(llista2, responsable)) {
                System.out.println("Aquest membre no existeix, introdueix un altre membre existent");
                responsable = teclat.nextLine();
            }
            associacioFormaPart = responsableFormaPart(llista2, novaAss, responsable);
            if (associacioFormaPart == null) {
                System.out.println("El responsable no forma part de cap de les associacions especificades anteriorment");
            }
        } while (responsableFormaPart(llista2, novaAss, responsable) == null);

        String lletresCodi = associacioFormaPart.substring(0, 3).toUpperCase();

        Random random = new Random();
        int numAleatori = 100 + random.nextInt(Integer.MAX_VALUE - 100);

        // codi generat automaticament a partir de la associacio i un numero random
        String codi = lletresCodi + numAleatori;

        Accions novaDemostracio = new Demostracions(dataDemostracio, numVegOfert, vigencia, costTotalCreacio,codi, titol);
        // FALLA AQUI
        novaDemostracio.setResponsable(assignarMembre(responsable, llista2));

        // guardem associacions que participen a la xerrada
        for (int i = 0; i < novaAss.length; i++) {
            novaDemostracio.setAssociacions(assignarAssociacio(novaAss[i], llista3));
        }

        llista.afegirAccio(novaDemostracio);
        System.out.println("Xerrada afegida correctament!");
        System.out.println(llista.toStringLlistaAccions());
    }

    public static void opcio11(LlistaAccions llista){
        LlistaAccions subllista = llista.consultarDemostracionsNoActives();
        System.out.println(subllista.toStringLlistaAccions());
        
        System.out.println("Cost total de totes les demostracions no actives: \n" +llista.consultarPreuDemostracionsNoActives()+ " euros");
    }

    public static void opcio12(LlistaMembres llista) {
        System.out.println(llista.calcularPersonaMesActiva());
    }

    public static void opcio13(LlistaAccions llista) {
        System.out.println("Numero minim d'assistents?");
        int minimAssistents = Integer.parseInt(teclat.nextLine());
        LlistaAccions subllista = llista.consultarXerradesNumAssistents(minimAssistents);    
        System.out.println(subllista.toStringLlistaAccions());
    }

    /*public static void opcio14();*/

    public static void opcio15(LlistaAccions llista) {
        Xerrades millorXerrada = llista.consultarMillorXerrada();
        System.out.println("La millor Xerrada es: \n" +millorXerrada);
    }
    
    public static void opcio16(LlistaAccions llista, LlistaMembres llista2){
        System.out.println("Nom de la persona ?");
        String nom = teclat.nextLine();
        Membres aliesPersona = llista2.cercaMembrePerAlies(nom);
        while (aliesPersona == null) {
            System.out.println("El membre no existeix. Introdueix un altre membre...");
            nom = teclat.nextLine();
            aliesPersona = llista2.cercaMembrePerAlies(nom);
        }

        LlistaAccions subllista = llista.obtenirXerradesPerPersona(aliesPersona);
        System.out.println(subllista.toStringLlistaAccions());
    }

    // donar de baixa  == eliminar accio de la llista
    public static void opcio17(LlistaAccions llista) {
        Data dataReferencia = demanarDataReferencia();

        // RESULTAT
        String demostracionsAbans = llista.subllistaDemostracions(dataReferencia);
        System.out.println("\nDemostracions ABANS d'eliminar: \n" +demostracionsAbans);
        llista.donarBaixaDemostracionsNoActives(dataReferencia);
        String demostracionsDespres = llista.subllistaDemostracions(dataReferencia);
        System.out.println("\n\n\n\nDemostracions DESPRES d'eliminar: \n" +demostracionsDespres);
        System.out.println("\n\nDemostracio donada de baixa correctament!");
    }
}