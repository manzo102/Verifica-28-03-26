//Creare una classe astratta Personaggio con attributi generali (nome, livello, puntiVita) e metodi astratti come attacca() e difendi().
package Gioco.personaggi;

public abstract class Personaggio {

    public String nome;
    public int livello;
    public int punitiva;

    public Personaggio(String nome, int livello, int punitiva) {
        // Attributi generali
        this.nome = nome;
        this.livello = livello;
        this.punitiva = punitiva;
    }

    // metodi astratti
    public abstract void attacca();

    public abstract void difendi();

}