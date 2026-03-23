public class Main {
    public static void main(String[] args) {
        // Создаем аккаунт с начальным балансом 1000
        BankAccount myAccount = new BankAccount("Igor Lastochkin", 1000);

        // Создаем банкомат и передаем ему аккаунт
        ATM atm = new ATM(myAccount);

        // Запускаем цикл меню
        atm.showMenu();
    }
}
