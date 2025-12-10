
import java.util.Random;
// package entidades;

public class Humano extends Combatente {

    public Humano(String nome, int nivel) {
        super(nome, nivel);
    }

    @Override
    public void atacar(Combatente alvo) {
        
        boolean temEspada = (this.arma instanceof Espada);
        boolean alvoEhSauron = (alvo instanceof Sauron);

        if (temEspada && alvoEhSauron) {
            Random r = new Random();
            int sorte = r.nextInt(100);
            
            boolean ehIsildur = this.nome.equalsIgnoreCase("isildur");

            if (ehIsildur || sorte < 10) {
                System.out.println("\n⚔️ !!! MOMENTO ÉPICO !!! ⚔️");
                
                if (ehIsildur) {
                    System.out.println("Você é ISILDUR, herdeiro de Elendil! O destino se cumpre!");
                } else {
                    System.out.println("A lâmina da espada brilha com uma sorte incrível!");
                }
                
                System.out.println(this.nome + " desfere um golpe desesperado e CORTA O DEDO DE SAURON!");
                System.out.println("O Um Anel se separa de seu mestre...");
                
                alvo.defender(99999); 
                return; 
            }
        }

        int danoArma = 0;
        if (this.arma != null) {
            danoArma = this.arma.calcularDanoExtra();
        }

        int danoTotal = this.ataque + danoArma + rolarD20("Ataque");
        
        System.out.println(this.nome + " atacou com sua espada causando " + danoTotal + " de dano.");
        alvo.defender(danoTotal);
    }
}