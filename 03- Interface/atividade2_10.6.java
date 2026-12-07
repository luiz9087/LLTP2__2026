interface Tributavel {
    double calculaTributos();
}

class Conta implements Tributavel {
    protected double saldo;

    public Conta(double saldo) {
        this.saldo = saldo;
    }

    public double calculaTributos() {
        return this.saldo;
    }

    public double getSaldo() {
        return this.saldo;
    }
}

class ContaCorrente extends Conta implements Tributavel {
    public ContaCorrente(double saldo) {
        super(saldo);
    }

    public double calculaTributos() {
        return this.saldo * 0.01;
    }

    void deposita(double valor) {
        this.saldo += valor;
    }
}

class SeguroDeVida implements Tributavel {
    public double calculaTributos() {
        return 42;
    }
}

class TestaTributavel {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(200);
        cc.deposita(100);
        Tributavel t = cc;
        System.out.println(t.calculaTributos());
    }
}