package lab1.first;

public class FlatPercentProvisionTransaction extends Transaction{

    private int centsPerDolar;

    public FlatPercentProvisionTransaction(long fromId, long toId, double amount, int centsPerDolar) {
        super(fromId,toId,"FlatPercent",centsPerDolar);
        this.centsPerDolar = centsPerDolar;
    }

    public int getCentsPerDolar() {
        return centsPerDolar;
    }

    public boolean equals(Object o){
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        FlatPercentProvisionTransaction other = (FlatPercentProvisionTransaction) o;

        return this.getFromId() == other.getFromId()
                && this.getToId() == other.getToId()
                && this.getAmount() == other.getAmount()
                && this.getCentsPerDolar() == other.getCentsPerDolar();

    }

}
