public class Mago extends Combatente {

    public Mago(String nome, int nivel) {
        super(nome, nivel);
    }

    @Override
    public void atacar(Combatente alvo) {
        
        if (this.nome.equalsIgnoreCase("Gandalf")) {
            System.out.println("\n🔥 ... O chão começa a tremer violentamente ... 🔥");
            try { Thread.sleep(1000); } catch (Exception e) {}
            
            System.out.println("Depois de muitos e muitos anos perdido nas profundezas...");
            System.out.println("Gandalf retorna com seu novo companheiro, Baurog foi domesticado!");
            
            System.out.println("\nO Balrog ruge e incinera " + alvo.getNome() + " com chamas sombrias!");
            
            alvo.defender(99999);
            return;
        }

        int danoArma = (this.arma != null) ? this.arma.getDanoBase() : 0;
        
        int sorte = rolarD20("Magia");
        int danoTotal = this.ataque + danoArma + sorte;
        
        System.out.println(this.nome + " conjura uma Bola de Fogo causando " + danoTotal + " de dano!");
        alvo.defender(danoTotal);
    }
}