public class ContaBancaria {
    private double saldo;
    private double chequeEspecial;
    private boolean isActive;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;

        if(saldo <= 500.00) {
            setChequeEspecial(50);
        } else {
            setChequeEspecial(saldo * 0.5);
        }
        this.isActive = true;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getChequeEspecial() {
        return chequeEspecial;
    }

    public void setChequeEspecial(double chequeEspecial) {
        this.chequeEspecial = chequeEspecial;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public double consultarSaldo(){
        System.out.printf("O seu saldo é de: %.2f.\nLimite de cheque especial de: %.2f.\n", getSaldo(), getChequeEspecial());
        return this.getSaldo();
    }

    public void deposit(double valor){
        if(valor > 0) setSaldo(this.saldo += valor);

    }

    public void withdraw(double valor) throws Exception {
        if(this.getSaldo() >= valor) setSaldo(this.saldo -= valor);
                else throw new Exception("Saldo em conta menor que o valor para depósito");
    }

    public void payBills(double billsValue){
        if(this.getSaldo() >= billsValue) this.setSaldo(saldo -= billsValue);
    }
}
