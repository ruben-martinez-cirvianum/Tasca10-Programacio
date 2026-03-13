/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controlador;

import DATA.*;
import Vista.*;
import Model.*;
import java.util.ArrayList;
/**
 *
 * @author ruben
 */

public class Main {

    // INICIALITZACIO DE ATRIBUTS
    private static FitxersObjecte sessioActual;

    public static void main(String[] args) {
        iniciarAPP();
    }

    //JUNTA ELS METODES NECESARIS PER INICIAR LA APP CORRECTAMENT Y LA MANTE OBERTA FINS QUE DECIDEIXIS SORTIR
    private static void iniciarAPP() {
        crearFitxers();
        ferLogin();
    }

    //AQUEST METODE GENERARA EL FITXERS NECESARIS PER LA PERSISTENCIA
    public static void crearFitxers() {
        GestioFitxers.crearFitxer("usuaris");
        GestioFitxers.crearFitxer("clients");
        GestioFitxers.crearFitxer("serveis");
        GestioFitxers.crearFitxer("reservas");
        GestioFitxers.crearFitxer("habitacions");
    }

    // MENU LOGIN
    public void menuLogin() {

    }

    //GESTIO DE USUARIS Y LOGIN
    public static void ferLogin() {
        frmValidator loginUI = new frmValidator();
        loginUI.setVisible(true);
    }
    

    public static boolean tryLogin(String nom, String contrasenya) {
        boolean loginCorrecte = false;
        String usuariLogin = cercarUsuari(nom); // Cerca el usuari
        if (usuariLogin != null) { // Verifica que no es null, si es null vol dir que no s'ha trobat
            if (validarContrasenya(usuariLogin, contrasenya)) { // Valida que la contrasenya es correcte
                loginCorrecte = true;
                carregarSessio(usuariLogin); // Carrega el Usuari en la APP
            }
        }
        return loginCorrecte; // Retorna si el login s'ha fet sense problemes
    }

    private static String cercarUsuari(String nom) {
        String usuariTrobat = null;
        try {
            ArrayList<String> liniaActual = GestioFitxers.seleccionarLineas(FITXERS.USUARI.getNomFitxer(), nom, 0);
            if (!(liniaActual == null)) {
                usuariTrobat = liniaActual.get(0);
            }
        } catch (Exception e) {
        }
        System.out.println("-".repeat(100));
        return usuariTrobat;
    }

    private static boolean validarContrasenya(String usuari, String contrasenya) {
        boolean esValida = false;
        String[] atributs = Comandes.stringToArray(usuari);
        if (atributs[1].equals(contrasenya)) {
            esValida = true;
        }
        return esValida;
    }

    private static void carregarSessio(String usuari) {
        sessioActual = new Usuari(usuari);
    }
    
    public static void carregarMenu() {
        frmGestio frm = new frmGestio();
        frm.startMenu((ROLS)sessioActual.getLlistaAtributs().get(2).getValor());
        frm.setVisible(true);
    }
}
