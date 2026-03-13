/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CONTROLLER;

import MODEL.*;
import VIEW.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import javax.swing.ImageIcon;


/**
 *
 * @author ruben
 */

public class MemoryGame {

    public static MemoryCard[][] board = null; // Array de targetes, representa la taula
    public static int mRow = 3; // Detemina el nombre de files
    public static int mColumn = 4; // Determina el nombre de Column
    public static int mColorRepeat = 2; // Vegades que es repeteixen les cartes
    public static ArrayList<ImageIcon> mImageArray = new ArrayList<>(); // Array de iconos para las diferentes targetas
    public static ArrayList<Card> countList = new ArrayList<>(); 
    public static void main(String[] args) {
        initImagesArray(20); // Busca las imagenes en la carpeta opteniendo las direntes iconos utilizados en las cartas.
        boardGeneration(mRow, mColumn, mColorRepeat); // Genera la tabla con las diferentes cartas, Se puede configurar tama?o y cantidad de cartas repetidas.
        frmMemory memoryFrame = new frmMemory(mRow, mColumn); // Inicializa la interfaz que muestra las cartas
    }
    
    public static void controllerCard(Card card){
        card.changeState(STATE.SELECT);
        if(!countList.isEmpty()){
            if(card.getCard().getImage() == countList.get(0).getCard().getImage()){
                countList.add(card);
                if (countList.size() >= mColorRepeat) {
                    countList.clear();
                }
            } else { 

                for (Card cardItem : countList) {
                    cardItem.changeState(STATE.NORMAL);
                }
                card.changeState(STATE.NORMAL);

               
                countList.clear();
            }
        } else {
            countList.add(card);
        }
        
    }
    
    public static void initImagesArray(Integer count){
        ImageIcon imageTemplate;
        for (int i = 0; i < count; i++) {
            try {
                imageTemplate = new ImageIcon("src/ICONS/" + i + ".png");
                if (imageTemplate != null) {
                    mImageArray.add(imageTemplate);
                }
            } catch (Exception e) {
                System.err.println("Error al cargar imagen");
            }
        }
    }

    public static void boardGeneration(int row, int column, int iconRepeatCards) {
        if (validBoard(row, column, iconRepeatCards)) {
            int iconDiferentCards = (row * column) / iconRepeatCards;
            ArrayList<Integer> iconList = iconGenerationNum(iconRepeatCards, iconDiferentCards);
            board = new MemoryCard[row][column];
            int contador = 0;
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < column; j++) {
                    board[i][j] = new MemoryCard(i, j, mImageArray.get(iconList.get(contador)));
                    contador++;
                }
            }
        }
    }

    public static ArrayList<Integer> iconGenerationNum(int iconRepeatCards, int iconDiferentCards) {
        ArrayList<Integer> icons = new ArrayList<>();
        for (int i = 0; i < iconRepeatCards; i++) { // Repite segun la cantidad de cartas repetidas que hay
            for (int j = 0; j < iconDiferentCards; j++) { // A?ade al array segun el numero de cartas diferente
                icons.add(j);
            }
        }
        Collections.shuffle(icons);
        return icons;
    }

    public static boolean validBoard(int row, int column, int colorRepeat) {
        boolean valid = false;
        double numCards = ((double) row * column) / colorRepeat;
        if ((numCards % 1) == 0) {
            valid = true;
        }
        return valid;
    }

}
