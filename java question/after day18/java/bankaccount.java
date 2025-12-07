public class bankaccount {
    private String accname;
    private int accnumber;
    private double balance;

    public void setaccname(String accname){
        this.accname = accname;
    }
    public String getaccholdername(){
        return accname;
    }

    public void setaccnumber(int accnumber){

        if(accnumber > 99999){
            this.accnumber = accnumber;
        } else{
            System.out.println("account dosenot exist");

        }


        // this.accnumber = number;
    }
    public int getaccrnumber(){
        return accnumber;
    }

    public bankaccount(String accname ,int accnumber, double balance ){
        this.accname = accname;
        setaccnumber(accnumber);;
        this.balance = balance;
    }

    public void displayaccdetails(){
        System.out.println("account name: " + accname);
        System.out.println("account number: " + accnumber);
        System.out.println("balance: " +  balance ) ;
    }

    public void deposit(double m){
        if (m > 0){
            balance += m;
            
        System.out.println("total balance " + balance);
        }
        
    }
    public void withdraw(double m){
        if (m > 0 && m <= balance){
            balance -= m ;
        }else{
            
        System.out.println("insufficient balance");
        }
    }






    public static void main(String[] args) {

        bankaccount bank = new bankaccount("visible", 5674, 7000.99);
        bank.displayaccdetails();

        bank.withdraw(200);
        bank.displayaccdetails();
        bank.deposit(5000);
        bank.displayaccdetails();


        
    }
    
}
