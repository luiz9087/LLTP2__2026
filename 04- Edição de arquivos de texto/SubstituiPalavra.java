import java.io.*;
import java.util.Scanner;

public class SubstituiPalavra {
    public static void main(String[] args) {

        String arquivo = "Metal Contra as Nuvens.txt";

        Scanner entrada = new Scanner(System.in);

        System.out.println("Escreva a palavra que quer substituir:");
        String palavra = entrada.nextLine();

        System.out.println("Escreva a nova palavra:");
        String palavra_nova = entrada.nextLine();

        String conteudo = "";

        try {
            FileReader fr = new FileReader(arquivo);
            BufferedReader buffer = new BufferedReader(fr);

            String line = buffer.readLine();

            while (line != null) {

                String[] palavras = line.split(" ");
                String novaLinha = "";

                for (int i = 0; i < palavras.length; i++) {
                    if (palavras[i].equals(palavra)) {
                        novaLinha += palavra_nova + " ";
                    } else {
                        novaLinha += palavras[i] + " ";
                    }
                }

                conteudo += novaLinha + "\n";

                line = buffer.readLine();
            }
            buffer.close();

            FileWriter fw = new FileWriter(arquivo);
            PrintWriter printW = new PrintWriter(fw);
            printW.print(conteudo);
            printW.close();

        } catch (Exception e) {
            System.out.println("Deu erro" );
        }
    }
}