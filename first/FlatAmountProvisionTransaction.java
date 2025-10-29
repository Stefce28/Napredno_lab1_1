package lab1.first;

public class FlatAmountProvisionTransaction extends Transaction {

    private double flatProvision;

    public FlatAmountProvisionTransaction(long fromId, long toId, double amount, double flatProvision) {
    super(fromId,toId,"FlatAmount",amount);
    this.flatProvision = flatProvision;
    }

    public double getFlatAmount() {
        return flatProvision;
    }

    public boolean equals(Object o){
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        FlatAmountProvisionTransaction other = (FlatAmountProvisionTransaction) o;

        return this.getFromId() == other.getFromId()
                && this.getToId() == other.getToId()
                && this.getAmount() == other.getAmount()
                && this.getFlatAmount() == other.getFlatAmount();

    }


}
