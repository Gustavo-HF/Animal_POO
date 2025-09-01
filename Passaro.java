public class Passaro extends Animal {
    public Passaro(String nome){
        super(nome);
    }

    @Override
    public  void emitirSom(){
        System.out.println("O pássaro " + getNome() + " emite o som: Piu piu!");
    }

    @Override
    public void alimentar(){
        System.out.println("O pássaro " + getNome() + " está comendo ração: Croc croc!");
    }

}
