package lab1.first;
import java.util.Random;

public abstract class Account {

    public static final Random random = new Random();
    public String name;
    public long id;
    public double balance;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.id = Math.abs(random.nextLong());
    }

    public double getBalance(){
        return balance;
    }

    public String getName(){
        return name;
    }

    public long getId(){
        return id;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    @Override
    public String toString() {
        return String.format("\nName:%s\nBalance:%.2f$\n");
    }
}
