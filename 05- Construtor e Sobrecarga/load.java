package game;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.ArrayList;

public class load extends save{
    public static ArrayList<Object>lerArquivo(String save){
        ArrayList<Object> lista = new ArrayList();
        try {
            File saveArq = new File(save);
            if(saveArq.exists()){
                FileOutputStream file = new FileOutputStream(saveArq);
                ObjectInputStream object = new ObjectInputStream(file);
                lista = (ArrayList<Object>)object.readObject();
                object.close();
            }
        } catch (Exception e) {
            System.out.println("deu erro");
        }
    }
}
