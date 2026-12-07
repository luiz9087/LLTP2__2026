public class ContaPoupanca extends Conta {
    float rendimento;

    public ContaPoupanca(int id, String nome, float saldo, float rendimento) {
        super(id, nome, saldo, rendimento);
    }

    public float getRendimento() {
        return rendimento;
    }

    public void setRendimento(float rendimento) {
        this.rendimento = rendimento;
    }

    public float calculaRendimento() {
        float rend = saldo*rendimento/100;
        return rend;
    }

    @Override
    public String toString() {
        return "ContaPoupanca [id=" + id + ", nome=" + nome + ", rendimento=" + rendimento + ", saldo=" + saldo + "]";
    }

    public static void main(String[] args) {

    }
}