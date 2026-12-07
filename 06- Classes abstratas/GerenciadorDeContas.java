import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.ArrayList;

public class GerenciadorDeContas {
    ArrayList<Conta> contas = new ArrayList<>();
    ArrayList<ContaEspecial> contasEsp = new ArrayList<>();
    ArrayList<ContaPoupanca> contasPop = new ArrayList<>();

    File arquivo = new File("contas.csv");
    Scanner entrada = new Scanner(System.in);

    public void carregadados() {
        try {
            FileReader frReader = new FileReader(arquivo);
            BufferedReader bReader = new BufferedReader(frReader);
            String linha = bReader.readLine();

            while (linha != null) {
                String linhas[] = linha.split(",");
                String tipo = linhas[0];

                if (tipo.equals("Conta")) {
                    Conta c = new Conta(linhas[1], linhas[2], Float.parseFloat(linhas[3]), Float.parseFloat(linhas[4]));
                    contas.add(c);
                } else if (tipo.equals("ContaEspecial")) {
                    // Criação de Conta Especial
                    ContaEspecial ce = new ContaEspecial(linhas[1], linhas[2], Float.parseFloat(linhas[3]),Float.parseFloat(linhas[4]));
                    contasEsp.add(ce);
                } else if (tipo.equals("ContaPoupanca")) {
                    // Criação de Conta Poupança
                    ContaPoupanca cp = new ContaPoupanca(linhas[1], linhas[2], Float.parseFloat(linhas[3]));
                    contasPop.add(cp);
                }
                for (int i = 0; i < linhas.length; i++) {
                    System.out.println(linhas[i]);
                }
                linha = bReader.readLine();

            }
            bReader.close();
        } catch (Exception e) {
            System.out.println("erro");
        }

    }

    public void addConta(Conta c) {
        try {
            FileWriter fWriter = new FileWriter(arquivo, true);
            System.out.println("Conta");
            fWriter.write(c.getId() + "," + c.getNome() + "," + c.getRendimento() + "," + c.getSaldo());
            fWriter.flush();
            fWriter.close();
        } catch (Exception e) {
            System.out.println("erro");
        }
    }

    public void addConta(ContaEspecial cE) {
        try {
            FileWriter fWriter = new FileWriter(arquivo, true);
            System.out.println("Conta Especial");
            fWriter.write(cE.getId() + "," + cE.getNome() + "," + cE.getRendimento() + "," + cE.getSaldo() + ","
                    + cE.getLimite());
            fWriter.flush();
            fWriter.close();
        } catch (Exception e) {
            System.out.println("erro");
        }
    }

    public void addConta(ContaPoupanca cP) {
        try {
            FileWriter fWriter = new FileWriter(arquivo, true);
            System.out.println("Conta Poupança");
            fWriter.write(cP.getId() + "," + cP.getNome() + "," + cP.getRendimento() + "," + cP.getSaldo());
            fWriter.flush();
            fWriter.close();
        } catch (Exception e) {
            System.out.println("erro");
        }
    }

    public static void main(String[] args) {

    }
}