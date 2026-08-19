import static java.lang.IO.*;

void main() {
    String titular = readln("Qual é o seu nome: ");
    double limite = Double.parseDouble(readln("Valor do limite aprovado: "));
    var myconta = new ContaBancaria(titular, limite );
    while (true) {
        //String nome = readln("Qual é o seu nome: ");
        //dinheiro.setTitular(nome);

        //Menu
        println("1 - Consultar Saldo");
        println("2 - Depositar");
        println("3 - Sacar");
        println("4 - Consultar Limite");
        println("5 - Encerrar programa");

        String digite = readln("O que você quer fazer: ");
        if (digite.equals("1")) {
            println("Saldo Atual: " + myconta.getSaldo());

        } else if (digite.equals("2")) {
            println("Quando você quer depositar:");
            double dinhero = Double.parseDouble(readln("R$"));
            myconta.depositar(dinhero);

        } else if (digite.equals("3")) {
            println("Quanto você deseja sacar");
            double saque = Double.parseDouble(readln("R$"));
            myconta.sacar(saque);

        } else if (digite.equals("4")) {
            println("Seu limite atual " + "R$" + myconta.getLimite());

        } else if (digite.equals("5")) {
            break;
        } else{
            println("Opção invalida cara");
        }
    }
}
