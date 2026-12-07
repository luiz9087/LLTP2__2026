package game;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
public class save {
    public static void gravaArquivo(ArrayList<Object>lista,String save){
        File saveArq = new File(save);
        try {
            FileOutputStream arquivo = new FileOutputStream(saveArq);
            ObjectOutputStream object = new ObjectOutputStream(arquivo);
            object.writeObject(saveArq);
            object.close();
        } catch (Exception e) {
            System.out.println("Deu erro");
        }
    }
}