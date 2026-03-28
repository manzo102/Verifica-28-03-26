package Gioco.utilis;

import Gioco.personaggi.*;

public class GiocoUtilis {
    public static void gioco(Personaggio h) {
        System.out.println(
                "Il personaggio:" + h.nome + ", un livello di: " + h.livello + " e " + h.punitiva + " punti vita");
        h.attacca();
        h.difendi();

    }

}
