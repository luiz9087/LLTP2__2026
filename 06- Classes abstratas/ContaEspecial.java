public class ContaEspecial extends Conta {
    float limite;

    public ContaEspecial(int id, String nome, float saldo, float rendimento, float limite) {
        super(id, nome, saldo, rendimento);
        this.limite = limite;
    }

    public float getLimite() {
        return limite;
    }

    public void setLimite(float limite) {
        this.limite = limite;
    }
    
    public boolean retira(float valor) {
        float saldolim = saldo + limite;
        if (valor <= saldolim) {
            saldolim -= valor;
            return true;
        } else {
            return false;
        }
    }

    public float verficaSaldo(){
        return getSaldo();
    }

    @Override
    public String toString() {
        return "ContaEspecial [id=" + id + ", nome=" + nome + ", limite=" + limite + ", saldo=" + saldo + "]";
    }

    public static void main(String[] args) {

    }
}