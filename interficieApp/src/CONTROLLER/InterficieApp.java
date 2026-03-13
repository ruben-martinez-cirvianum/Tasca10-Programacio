/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CONTROLLER;
import VIEW.*;
import java.util.ArrayList;
import java.util.Arrays;

/**
 *
 * @author ruben
 */
public class InterficieApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        animalsFiltre();
    }
    
    public static void animalsFiltre(){
        GestioFitxers.crearFitxer("animals", "src/FITXERS/");
        GestioFitxers.crearFitxer("especies", "src/FITXERS/");

        frmAnimals animals = new frmAnimals();
        animals.setVisible(true);
    }
    
    public static void calculGraus(){
        frmGraus g = new frmGraus();
        g.setVisible(true);
    }
    
    public static void calculadora(){
        frmCalculadora calc = new frmCalculadora();
        calc.setVisible(true);
    }
    
    public static void cotxesList(){
        GestioFitxers.crearFitxer("cotxes", "src/FITXERS/");
        GestioFitxers.crearFitxer("motos", "src/FITXERS/");

        frmCotxes cotxes = new frmCotxes();
        cotxes.setVisible(true);
    }
    
    public static void iniciarLogin(){
        crearFitxers();
        frmValidator f = new frmValidator();
        f.setVisible(true);
    }
    
    public static void crearFitxers(){
        GestioFitxers.crearFitxer("usuaris");
    }
    
    public static boolean tryLogin(String nom, String contrasenya) {
        boolean loginCorrecte = false;
        ArrayList<String> usuariLogin = GestioFitxers.seleccionarLineas("usuaris", nom, 0);// Cerca el usuari
        if (usuariLogin != null) { // Verifica que no es null, si es null vol dir que no s'ha trobat
            if (validarContrasenya(usuariLogin.get(0), contrasenya)) { // Valida que la contrasenya es correcte
                loginCorrecte = true;
            }
        }
        return loginCorrecte; // Retorna si el login s'ha fet sense problemes
    }
    
    private static boolean validarContrasenya(String usuari, String contrasenya) {
        boolean esValida = false;
        String[] atributs = Comandes.stringToArray(usuari);
        if (atributs[1].equals(contrasenya)) {
            esValida = true;
        }
        return esValida;
    }
}
