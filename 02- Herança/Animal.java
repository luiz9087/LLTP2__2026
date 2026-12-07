public class Animal extends Zoologico{
    protected  int idade;
    protected String nome;

    public Animal (int idade,String nome){
        this.idade = idade;
        this.nome = nome;
    }

    public void emitirSom(){
        System.out.println(nome+"zzzzzzzzzzzzzzzzzzzzzzz");
    }
}