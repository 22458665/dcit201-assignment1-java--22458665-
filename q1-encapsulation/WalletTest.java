// Nana Kwame Owusu-Forfie, 22458665, Question 1 (Encapsulation)

public class WalletTest {

    static void check(String label, boolean actual, boolean expected) {
        String result = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(result + " | " + label + " -> " + actual + " (expected " + expected + ")");
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Owusu", "0201234567", "4321");

        System.out.println("--- Deposits ---");
        check("deposit 6000 (valid)", ama.deposit(6000), true);
        check("deposit -50 (invalid)", ama.deposit(-50), false);
        check("deposit 0 (invalid)", ama.deposit(0), false);

        System.out.println("\n--- Withdrawals ---");
        check("withdraw 100 with wrong PIN", ama.withdraw(100, "0000"), false);
        check("withdraw 200 with correct PIN", ama.withdraw(200, "1234"), true);

        System.out.println("\n--- Transfers ---");
        check("Ama -> Kofi 300", ama.transfer(kofi, 300, "1234"), true);
        check("transfer to null receiver", ama.transfer(null, 100, "1234"), false);
        check("transfer to self", ama.transfer(ama, 100, "1234"), false);
        check("transfer with wrong PIN", ama.transfer(kofi, 100, "9999"), false);

        System.out.println("\n--- Balance and daily limit ---");
        check("Kofi withdraws 400 (balance is 300)", kofi.withdraw(400, "4321"), false);
        check("Ama withdraws 4000 (total today 4500)", ama.withdraw(4000, "1234"), true);
        check("Ama withdraws 600 (would reach 5100, over limit)", ama.withdraw(600, "1234"), false);
        check("Ama withdraws 500 (total exactly 5000)", ama.withdraw(500, "1234"), true);
        check("Ama withdraws 1 more (over limit)", ama.withdraw(1, "1234"), false);

        System.out.println("\n--- PIN change ---");
        check("changePin with wrong old PIN", kofi.changePin("0000", "8765"), false);
        check("changePin with 2-digit new PIN", kofi.changePin("4321", "87"), false);
        check("changePin 4321 -> 8765", kofi.changePin("4321", "8765"), true);
        check("withdraw 50 with old PIN", kofi.withdraw(50, "4321"), false);
        check("withdraw 50 with new PIN", kofi.withdraw(50, "8765"), true);

        System.out.println("\n--- Invalid wallets ---");
        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
            System.out.println("FAIL | short phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS | caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Phone", "1241234567", "1234");
            System.out.println("FAIL | phone not starting with 0 was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS | caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0241234568", "12a4");
            System.out.println("FAIL | non-digit PIN was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS | caught: " + e.getMessage());
        }

        System.out.println("\n--- Final state ---");
        System.out.println(ama + " | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | transactions: " + kofi.getTransactionCount());
    }
}
