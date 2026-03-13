/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Vista.frmGestio;

/**
 *
 * @author ruben
 */
public class Menu {
    
    /*

    public void afegirObjecte(FITXERS tipusFitxers) {
        FitxersObjecte obj = creacioObjecte(tipusFitxers);
        obj.constructorObjecte();
        int index = 0;
        if (tipusFitxers == FITXERS.RESERVA) {
           index = 1;         
        }
        Atribut atributID = (Atribut) obj.getAtribut(index);
            if (tipusFitxers == FITXERS.RESERVA) {
                ArrayList<String> llista = GestioFitxers.seleccionarLineas("reservas", atributID.getValor().toString(), 1);
                boolean valid = true;
                for (String string : llista) {
                    if (string.matches("EN_CURS")){
                        valid = false;
                    }
                } // FALTA ACABAR NO VALIDA BE LA RESERVA
                if (valid) {
                    GestioFitxers.insertarLinea(tipusFitxers.getNomFitxer(), obj.formatRegistre());
                    GestioFitxers.creacioLog("S'ha afegit un nou registre (" + tipusFitxers.getNomFitxer() + ") : [" + obj.formatRegistre() + "]");
                } else {
                    System.err.println("Reserva EN CURS del Client Selecionat");
                    GestioFitxers.creacioLog("No s'ha pogut afegir el registre (RESERVA) EN-CURS: (" + tipusFitxers.getNomFitxer() + ") : [" + obj.formatRegistre() + "]");
                    obj = null;
                }
            } else if (GestioFitxers.validarId(tipusFitxers.getNomFitxer(), atributID.getValor().toString(), index)) {
                System.err.println("Ja hi ha un registre amb aquesta (ID)");
                GestioFitxers.creacioLog("No s'ha pogut afegir el registre (ID) duplicadad: (" + tipusFitxers.getNomFitxer() + ") : [" + obj.formatRegistre() + "]");
                obj = null;
            } else {
                GestioFitxers.insertarLinea(tipusFitxers.getNomFitxer(), obj.formatRegistre());
                GestioFitxers.creacioLog("S'ha afegit un nou registre (" + tipusFitxers.getNomFitxer() + ") : [" + obj.formatRegistre() + "]");
            }
        
    }

    public FitxersObjecte creacioObjecte(FITXERS tipusFitxers) {
        FitxersObjecte obj = null;
        switch (tipusFitxers) {
            case FITXERS.CLIENT ->
                obj = new Client();
            case FITXERS.USUARI ->
                obj = new Usuari();
            case FITXERS.HABITACIO ->
                obj = new Habitacio();
            case FITXERS.RESERVA ->
                obj = new Reserva();
            case FITXERS.SERVEI ->
                obj = new Servei();
        }
        return obj;
    }

    public FitxersObjecte creacioObjecte(FITXERS tipusFitxers, String inputAtributs) {
        FitxersObjecte obj = null;
        switch (tipusFitxers) {
            case FITXERS.CLIENT ->
                obj = new Client(inputAtributs);
            case FITXERS.USUARI ->
                obj = new Usuari(inputAtributs);
            case FITXERS.HABITACIO ->
                obj = new Habitacio(inputAtributs);
            case FITXERS.RESERVA ->
                obj = new Reserva(inputAtributs);
            case FITXERS.SERVEI ->
                obj = new Servei(inputAtributs);
        }
        return obj;
    }

    private void finalitzarReserva() {

    }

    public void eliminarObjecte() {
        GestioFitxers.eliminarLineas(tipusFitxerSelecionat.getNomFitxer(), objecteSeleccionat.formatRegistre());
        GestioFitxers.creacioLog("S'ha eliminat un registre: [" + objecteSeleccionat.formatRegistre() + "]");
    }

    public void modificarObjecte() {
        ArrayList<String> llistaAtributs = objecteSeleccionat.getAtributs();
        for (int i = 0; i < llistaAtributs.size(); i++) {
            System.out.println(i + ". " + llistaAtributs.get(i));
        }
        Comandes.print("Seleciona la opcio que vols modificar:", false);
        Atribut atributSelecionat;
        atributSelecionat = (Atribut) objecteSeleccionat.getAtribut(Controlador.validarOpcio(Comandes.scanner(), llistaAtributs.size()));
        atributSelecionat.setValor(Controlador.validarInput(atributSelecionat.getTipus()));
        GestioFitxers.actualizarLineas(tipusFitxerSelecionat.getNomFitxer(), lineaSelecionada, objecteSeleccionat.formatRegistre());
        GestioFitxers.creacioLog("S'ha modificat el registre: [" + objecteSeleccionat.formatRegistre() + "]");

    }

    public void cercarObjecte(FITXERS tipusFitxers) {
        Comandes.print("Introdueix el " + tipusFitxers.getKeyId() + " de " + tipusFitxers.getNomFitxer().substring(0, tipusFitxers.getNomFitxer().length() - 1).toUpperCase() + " del fitxer (" + tipusFitxers.getNomFitxer().toUpperCase() + "): ", false);
        String linea = GestioFitxers.seleccionarLineas(tipusFitxers.getNomFitxer(), Comandes.scanner(), 0).get(0); // FALTA IMPLEMENTA CERCA

// tendria que ser un array
        if (linea == null) {
            System.out.println("-".repeat(100));
            System.err.println("No s'ha trobat el " + tipusFitxers.getNomFitxer().substring(0, tipusFitxers.getNomFitxer().length() - 1).toUpperCase());
            tornar(false);
        } else {
            System.out.println("-".repeat(100));
            System.out.println("S'ha trobat el seguent servei: (" + linea + ")");
            menuLlista(linea, tipusFitxers);
        }
    }
*/
}
