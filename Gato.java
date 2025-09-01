public class Gato extends Animal {
    
    public Gato(String nome){
        super(nome);

    System.out.println("Que belo que é seu gato chamado: " + getNome());
    }

    @Override
    public void emitirSom(){
        System.out.println("O gato " + getNome() + " emite o som: Miau miau!");
    }

    @Override
    public void alimentar(){
        System.out.println("O gato " + getNome() + " está comendo ração: Croc croc!");
    }

    public static void main(String[] args) {
        Gato cat = new Gato("Mingau");
        cat.emitirSom();
        cat.alimentar();
    }
}
