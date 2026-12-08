package contabancaria;

public class ContaBancaria {
    //atributos privados. Diferente do que aprendemos antes que eles eram sempre public

    private String titular;
    private double saldo;


    //getter e setter - metodos padrões para acessar e modificar os atributos;

    public String getTitular(){
        return titular;
        //metodo para obter a variável
    }

    public void setTitular(String titular){
        this.titular = titular;
    // metodo para modificar a variável
    };

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
//constructor já passando os parametros
    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;

    }

    public ContaBancaria(String titular){
        this.titular = titular;
        this.saldo = 0;
    }


}
