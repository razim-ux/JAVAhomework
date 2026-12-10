package hw38;

public class Task8 {
    public static void main(String[] args) {
        Wallet wallet = new Wallet("Иван", 50000);
        wallet.deposit(10000);
        System.out.println("Баланс после пополнения: " + wallet.getBalance());
        wallet.withdraw(10000);
        System.out.println("Баланс после снятия: " + wallet.getBalance());
        wallet.withdraw(51000);//не хватает средств

    }

    public static class Wallet {
        private String owner;
        private double balance;

        Wallet(String owner, double balance) {
            this.owner = owner;
            this.balance = balance;
        }

        public void deposit(double sum) {
            balance += sum;
        }

        public double withdraw(double sum) {
            if (canWithdraw(sum)) {
                balance -= sum;
                System.out.println("Успешно снято " + sum);
            } else {
                System.out.println("Недостаточно средств ");
            }
            return balance - sum;
        }

        public double getBalance() {
            return balance;
        }

        private boolean canWithdraw(double sum) {
            return balance >= sum;
        }

    }
}
