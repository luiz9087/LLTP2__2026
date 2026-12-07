import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class PesquisaArquivo {
    public static void main(String[] args) {
        String arquivo;
        Scanner ler = new Scanner(System.in);
        String palavra;
        String linha = "";
        System.out.println("Digite a palavra que quer buscar: ");
        palavra = ler.nextLine();

        int contador = 1;
        arquivo = "Metal Contra as Nuvens.txt";
        try {
            FileReader fr = new FileReader(arquivo);
            BufferedReader buufer = new BufferedReader(fr);
            String line = buufer.readLine();
            while (line != null) {
                String result[] = line.split(" ");
                for (int i = 0; i < result.length; i++) {
                    if (result[i].equals(palavra)) {
                        linha+=contador+" ";
                        break;
                    }
                }
                contador++;
                line = buufer.readLine();
            }
            buufer.close();
        } catch (Exception e) {
            System.out.println("Erro");
        }

        System.out.println("A palavra " + palavra + " aparece nas linhas: " + linha);
    }
}