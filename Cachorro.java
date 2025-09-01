


public class Cachorro extends Animal {
    
    public Cachorro(String nome){
        super(nome);
    }
        @Override
        public void emitirSom(){
            System.out.println("O cachorro " + getNome() + " emite o som: Au au!");
    }
        @Override
        public void alimentar(){
            System.out.println("O cachorro " + getNome() + " está comendo ração: Chrunch!");
        }
   
}



