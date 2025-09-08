public class ContaBancaria {
    private double saldo;
    private double limiteChequeEspecial;
    private double valorUsadoChequeEspecial;
    private boolean ativa;

    public ContaBancaria(double depositoInicial) {
        if(depositoInicial <= 500.00) {
            this.limiteChequeEspecial = 50;
        } else {
            this.limiteChequeEspecial = depositoInicial * 0.5;
        }
        this.saldo = depositoInicial;
        this.valorUsadoChequeEspecial = 0.0;
        this.ativa = true;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getChequeEspecial() {
        return limiteChequeEspecial - valorUsadoChequeEspecial;
    }

    public boolean isActive() {
        return ativa;
    }

    public boolean estaUsandoChequeEspecial() {
        return valorUsadoChequeEspecial > 0;
    }

    public double consultarSaldoDisponivel(){
        System.out.printf("O seu saldo é de: %.2f.\nLimite de cheque especial de: %.2f.\n", getSaldo(), getChequeEspecial());
        return this.getSaldo() + this.getChequeEspecial();
    }

    public void deposit(double valor) throws Exception {
        if(valor <= 0) throw new Exception("Saldo em conta menor que o valor para depósito");

        if(estaUsandoChequeEspecial()) {
            double taxa = valorUsadoChequeEspecial * 0.2;
            double valorTotalDevido = valorUsadoChequeEspecial + taxa;

            if(valor >= valorTotalDevido) {
                valor -= valorTotalDevido;
                valorUsadoChequeEspecial = 0;
            } else {
                valorUsadoChequeEspecial -= (valor / 1.2);
                valor = 0;
            }
        }

        saldo += valor;

    }

    public void withdraw(double valor) throws Exception {
        if(valor <= 0) throw new Exception("Saldo em conta menor que o valor para depósito");

        if(valor <= saldo) this.saldo -= valor;
        else if(valor <= saldo + getChequeEspecial()) {
            double restante = valor - saldo;
            saldo = 0;
            valorUsadoChequeEspecial -= restante;
        } else {
            throw new Exception("Saldo insuficiente (mesmo com cheque especial)");
        }
    }

    public void payBills(double billsValue) throws Exception {
        this.withdraw(billsValue);
        System.out.println("Conta paga no valor de: ");
    }
}
