package Gioco.personaggi;

//Classe che estende la classe personaggio
public class Mago extends Personaggio {
    public Mago(String nome, int livello, int punitiva) {
        super(nome, livello, punitiva);
    }

    // serve per modificare i metodi della classe personaggio
    @Override
    public void attacca() {
        System.out.println("OZ va all'attacco");
    }

    @Override
    public void difendi() {
        System.out.println("OZ si difende");
    }
}
