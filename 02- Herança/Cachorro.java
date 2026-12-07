public class Cachorro extends Mamifero{ 
    public Cachorro(){
    }
    public Cachorro(String novoNome){
        nome = novoNome;
    }
    @Override
    public void emitirSom(){
        System.out.println("Au, Au, rrrrrrrrr");
    }
}