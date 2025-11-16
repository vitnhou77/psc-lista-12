public class TesteEncapsulamento {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        conta.setNumeroConta("12345-9");
        conta.setTitular("Maria Silva");

        conta.depositar(1000);      
        conta.depositar(-50);       

        conta.sacar(300);           
        conta.sacar(2000);          
        conta.sacar(-100);       

        System.out.println("Saldo final: R$" + conta.getSaldo());
    }
}
