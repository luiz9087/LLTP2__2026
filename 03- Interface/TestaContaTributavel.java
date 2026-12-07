interface Conta {
    double getSaldo();

    void deposita(double valor);

    void retira(double valor);

    void atualiza(double taxaSelic);
}

interface Tributavel {
    double calculaTributos();
}

interface ContaTributavel extends Conta, Tributavel {
}

class ContaCorrente implements ContaTributavel {
    private double saldo;

    public ContaCorrente(double saldo) {
        this.saldo = saldo;
    }

    public void deposita(double valor) {
        this.saldo += valor;
    }

    public void retira(double valor) {
        this.saldo -= valor;
    }

    public void atualiza(double taxaSelic) {
        this.saldo *= (1 + taxaSelic);
    }

    public double getSaldo() {
        return this.saldo;
    }

    public double calculaTributos() {
        return this.saldo * 0.01;
    }
}

public class TestaContaTributavel {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(1000);

        Conta c = cc;
        System.out.println("Saldo da Conta Corrente (via Conta): " + c.getSaldo());

        Tributavel t = cc;
        System.out.println("Tributos da Conta Corrente (via Tributavel): " + t.calculaTributos());

        ContaTributavel ct = cc;
        System.out.println("Saldo (via ContaTributavel): " + ct.getSaldo());
        System.out.println("Tributos (via ContaTributavel): " + ct.calculaTributos());
    }
}