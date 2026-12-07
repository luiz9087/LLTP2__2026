public class Conta {
    int id;
    String nome;
    float saldo;
    float rendimento;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public float getRendimento() {
        return rendimento;
    }

    public void setRendimento(float rendimento) {
        this.rendimento = rendimento;
    }

    public float verficaSaldo() {
        return getSaldo();
    }

    public boolean retira(float valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        } else {
            return false;
        }
    }

    public void deposita(float valor) {
        saldo += valor;
    }

    public Conta(int id, String nome, float saldo, float rendimento) {
        this.id = id;
        this.nome = nome;
        this.saldo = saldo;
        this.rendimento = rendimento;
    }

    @Override
    public String toString() {
        return "Conta [id=" + id + ", nome=" + nome + ", saldo=" + saldo + ", rendimento=" + rendimento + "]";
    }

    public static void main(String[] args) {

    }
}