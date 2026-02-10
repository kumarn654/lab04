public class Accountbalance {

    int AccountNumber;
    String name;
    int IntialBalance;

    public Accountbalance(int AccountNumber , String name , int IntialBalance){

        this.AccountNumber = AccountNumber;
        this.name = name;
        this.IntialBalance = IntialBalance;
    }
    public Accountbalance(){
        AccountNumber = 3456;
        name = "Nikhil";
        IntialBalance = 0;
    }

    public static void main(String[] args) {
        Accountbalance obj = new Accountbalance(4190, "Sohail" , 50000);
        System.out.println(obj.AccountNumber);
        System.out.println(obj.name);
        System.out.println(obj.IntialBalance);
        Accountbalance obj2 = new Accountbalance();
        System.out.println(obj2.AccountNumber);
        System.out.println(obj2.name);
        System.out.println(obj2.IntialBalance);
    }
}
