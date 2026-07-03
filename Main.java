public class Main {
    public static void main(String[] args) {
        Customer client = new Customer("David Okot");

        SavingsAccount sav = new SavingsAccount("SB-3001", 1200000, 8.0);
        CurrentAccount cur = new CurrentAccount("CB-4001", 450000, 200000);

        client.addAccount(sav);
        client.addAccount(cur);

        System.out.println("============================================");
        System.out.println("    ACCOUNT HOLDER: " + client.getName());
        System.out.println("============================================");

        for (Account acct : client.getAccounts()) {
            System.out.println("  -> " + acct.generateStatement());
        }

        System.out.println("\n--------------------------------------------");
        System.out.println("    TRANSACTION LOG");
        System.out.println("--------------------------------------------");

        System.out.println("[TXN 1] Deposit UGX 300,000 to Savings");
        sav.deposit(300000);
        System.out.println("  Result : OK — Balance now UGX " + sav.getBalance());

        System.out.println("[TXN 2] Deposit UGX 150,000 to Current");
        cur.deposit(150000);
        System.out.println("  Result : OK — Balance now UGX " + cur.getBalance());

        System.out.println("[TXN 3] Withdraw UGX 800,000 from Savings");
        boolean r1 = sav.withdraw(800000);
        System.out.println("  Result : " + (r1 ? "APPROVED" : "DENIED")
                + " — Balance now UGX " + sav.getBalance());

        System.out.println("[TXN 4] Withdraw UGX 3,000,000 from Savings");
        boolean r2 = sav.withdraw(3000000);
        System.out.println("  Result : " + (r2 ? "APPROVED" : "DENIED")
                + " — Balance now UGX " + sav.getBalance());

        System.out.println("[TXN 5] Withdraw UGX 600,000 from Current (overdraft)");
        boolean r3 = cur.withdraw(600000);
        System.out.println("  Result : " + (r3 ? "APPROVED" : "DENIED")
                + " — Balance now UGX " + cur.getBalance());

        System.out.println("\n--------------------------------------------");
        System.out.println("    POST-INTEREST UPDATE");
        System.out.println("--------------------------------------------");
        System.out.println("Savings before interest : UGX " + sav.getBalance());
        sav.addInterest();
        System.out.println("Savings after 8.0%      : UGX " + sav.getBalance());

        System.out.println("\n============================================");
        System.out.println("    PORTFOLIO SUMMARY");
        System.out.println("============================================");
        for (Account acct : client.getAccounts()) {
            System.out.println("  " + acct.generateStatement());
        }
        System.out.println("  -----------------------------------------");
        System.out.println("  TOTAL NET WORTH : UGX " + client.totalWorth());
        System.out.println("============================================");
    }
}
