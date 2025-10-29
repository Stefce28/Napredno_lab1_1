package lab1.first;

import java.util.Arrays;

public class Bank {

    private String name;
    private Account[] accounts;
    private double transfers;
    private double provisions;

    public Bank(String name, Account[] accounts){
        this.name = name;
        this.accounts = new Account[accounts.length];
        for(int i = 0; i < accounts.length; i++){
            this.accounts[i] = accounts[i];
        }
    }

    public boolean makeTransaction(Transaction t){
        Account fromAccount=null;
        Account toAccount=null;
        for(Account account : accounts) {
            if(account.getId()==t.getFromId())
                fromAccount=account;
            else if(account.getId()==t.getToId())
                toAccount=account;
        }
        if(fromAccount!=null && toAccount!=null)
        {
            if(t.getDescription().equals("FlatAmount")){
                FlatAmountProvisionTransaction transaction = (FlatAmountProvisionTransaction) t;
                if (fromAccount.getBalance()>=transaction.getFlatAmount()+t.getAmount()){
                    fromAccount.setBalance(fromAccount.getBalance()-(transaction.getAmount()+transaction.getFlatAmount()));
                    toAccount.setBalance(toAccount.getBalance()+t.getAmount());
                    transfers+=transaction.getAmount();
                    provisions+=transaction.getFlatAmount();
                    return true;
                }
            }
            if(t.getDescription().equals("FlatPercent")){
                FlatPercentProvisionTransaction transaction = (FlatPercentProvisionTransaction) t;
                if(fromAccount.getBalance()>=(transaction.getCentsPerDolar()+1)*transaction.getAmount()){
                    fromAccount.setBalance(fromAccount.getBalance()-(transaction.getCentsPerDolar()+1)*transaction.getAmount());
                    toAccount.setBalance(toAccount.getBalance()+t.getAmount());
                    transfers+=transaction.getAmount();
                    provisions+=transaction.getAmount()*transaction.getCentsPerDolar();
                    return true;
                }
            }

            return true;
        }
        return false;
    }

    public double totalTransfers(){
        return transfers;
    }

    public double totalProvisions(){
        return provisions;
    }


    @Override
    public String toString() {
        return "Name:" + name + '\n' +
                ", accounts:" + Arrays.toString(accounts) +
                ", transfers:" + transfers +
                ", provisions:" + provisions +
                '}';
    }
}
