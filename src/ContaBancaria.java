public class ContaBancaria {
    private String titular;
    private double saldo;
    private double limite;

    // constructor: definir valores
    public ContaBancaria(String titular, double limite) {
        this.titular = titular;
        this.saldo = 0.00;
        this.limite = limite;
    }

    //metodo: ler informações da conta
    public String getTitular() {
        return this.titular;
    }

    public Double getSaldo() {
        return this.saldo;
    }

    public Double getLimite() {
        return this.limite;
    }

    //metodo: acões da conta bancaria
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            IO.println("Valor " + valor + " introduzido na conta");
        } else {
            IO.println("Valor indesejavel");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            IO.println("Digite um valor maior que zero!");
            return;
        }
        double somasaldo = this.limite + this.saldo;
        if(valor > somasaldo) {
            IO.println("Vai ficar devendo o banco");
        } else if (valor <= this.saldo){
            this.saldo -= valor;
            IO.println("Valor retirado seu miseravel!");
        }else{
            //parte feita por IA
            double restante = valor - this.saldo;
            this.saldo = 0.0;
            this.limite -= restante;
        }
    }

    //metodo:
    public void setTitular(String titular) {
        this.titular = titular;
    }
}
