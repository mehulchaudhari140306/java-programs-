class Account{
    private String Accno;
    private String name;
    private String Address;
    private String Phno;
    protected long Balance;

    public Account(String acc,String n,String Address,String Phno,long Balance)
    {
        Accno=acc;
        name=n;
        this.Address=Address;
        this.Phno=Phno;
        this.Balance=Balance;
    }

    public String getAccno()
    {
        return Accno;
    }
    public String getname()
    {
        return name;
    }
    public String getAddress()
    {
        return Address;
    }
    public String getPhno()
    {
        return Phno;
    }
    public long getBalance()
    {
        return Balance;
    } 

}


class Savingacc extends Account{
    public Savingacc(String acc, String n, String address, String phno, long balance) {
        super(acc, n, address, phno, balance);
    }

    public void deposit(long amt)
    {
        Balance+=amt;

    }
    
    public void Withdraw(long amt)
    {
        Balance-=amt;
    }
}

class Loanacc extends Account{
    public Loanacc(String acc, String n, String address, String phno, long balance) {
        super(acc, n, address, phno, balance);
    }

    public void payEMI(long amt)
    {
        Balance-=amt;
    }
    public void repay(long amt)
    {
        if(Balance==amt)
            Balance=0;
    }

}



public class inheritance1 {
    public static void main(String[] args) {
        // Testing Savingacc
        Savingacc savingAcc = new Savingacc("S123", "John Doe", "123 Main St", "1234567890", 5000);
        savingAcc.deposit(1000);
        System.out.println("Saving Account Balance after deposit: " + savingAcc.getBalance());
        savingAcc.Withdraw(500);
        System.out.println("Saving Account Balance after withdrawal: " + savingAcc.getBalance());

        // Testing Loanacc
        Loanacc loanAcc = new Loanacc("L123", "Jane Doe", "456 Main St", "0987654321", 10000);
        loanAcc.payEMI(1000);
        System.out.println("Loan Account Balance after EMI payment: " + loanAcc.getBalance());
        loanAcc.repay(9000);
        System.out.println("Loan Account Balance after repay: " + loanAcc.getBalance());
    }

        
    }

