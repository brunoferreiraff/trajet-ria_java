package contabancaria;

public class Agencia {
    public static void main(String []args){
        ContaBancaria minhaConta = new ContaBancaria("Bruno", 120);

        minhaConta.setTitular("José carlos");
        minhaConta.setSaldo(minhaConta.getSaldo()+ 500);

        String titularDaConta = minhaConta.getTitular();
        double saldoTitular = minhaConta.getSaldo();

        System.out.println("O saldo da conta do " + titularDaConta + " é de R$ "+ saldoTitular);

        ContaBancaria contaDaMinhaMae = new ContaBancaria("Inês", 300);
        System.out.println(contaDaMinhaMae.getTitular()+ contaDaMinhaMae.getSaldo());


    }
}
