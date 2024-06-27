class ATM{
    synchronized public void checkbalance(String name){
         System.out.print(name+" Checking ");
         try {
             Thread.sleep(1000);
         } catch (Exception e) {}
         System.out.println("Balance");
     }
     synchronized public void Withdraw(String name,int amt){
         System.out.print(name+" Withdrawing ");
         try {
             Thread.sleep(1000);
         } catch (Exception e) {}
         System.out.println(amt);
     }
 }
 
 class Customer extends Thread
 {
     String name;
     int amount;
     ATM atm;
     
     Customer(String n,ATM a,int amt)
     {
         name=n;
         atm=a;
         amount=amt;
     }
     public void useATM()
     { 
         atm.checkbalance(name);
         atm.Withdraw(name, amount);
     }
     public void run()
     {
         useATM();
     }
 }
 
 public class SCThread1 {
     public static void main(String[] args) {
         ATM atm=new ATM();
         Customer c1=new Customer("Mehul",atm,2000);
         Customer c2=new Customer("John",atm,3000);
         c1.start();
         c2.start();
 
         
     }
 }
 