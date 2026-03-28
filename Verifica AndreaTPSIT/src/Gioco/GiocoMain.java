//Programma principale
package Gioco;

import Gioco.personaggi.*;
import Gioco.utilis.GiocoUtilis;

public class GiocoMain {
    // serve per creare due personaggi con i loro attributi
    public static void main(String[] args) {
        Guerriero guerriero = new Guerriero("Marco Aurelio", 67, 23);
        Mago mago = new Mago("OZ", 90, 69);

        Personaggio[] personaggi = { guerriero, mago };
        for (int i = 0; i < personaggi.length; i++) {
            GiocoUtilis.gioco(personaggi[i]);
        }

    }
}