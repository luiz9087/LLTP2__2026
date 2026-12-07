interface Conta {
    double getSaldo();

    void deposita(double valor);

    void retira(double valor);

    void atualiza(double taxaSelic);
}

class ContaCorrente implements Conta {
    private double saldo;

    public ContaCorrente(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void deposita(double valor) {
        this.saldo += valor;
    }

    public void retira(double valor) {
        this.saldo -= valor;
    }

    public void atualiza(double taxaSelic) {
        this.saldo *= taxaSelic;
    }
}

class ContaPoupanca implements Conta {
    private double saldo;

    public ContaPoupanca(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return this.saldo;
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
}