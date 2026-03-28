package Gioco.personaggi;

//Classe che estende la classe personaggio
public class Guerriero extends Personaggio {
    public Guerriero(String nome, int livello, int punitiva) {
        super(nome, livello, punitiva);
    }

    // serve per modificare i metodi della classe personaggio
    @Override
    public void attacca() {
        System.out.println("Marco Aurelio attacca");
    }

    @Override
    public void difendi() {
        System.out.println("Marco Aurelio si defende");
    }
}
