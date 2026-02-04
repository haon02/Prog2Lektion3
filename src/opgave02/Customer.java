package opgave02;

public class Customer implements Comparable<Customer> {
    private String forNavn;
    private String efterNavn;
    private int alder;

    public Customer(String forNavn, String efterNavn, int alder) {
        this.forNavn = forNavn;
        this.efterNavn = efterNavn;
        this.alder = alder;
    }

    public String getForNavn() {
        return forNavn;
    }

    public void setForNavn(String forNavn) {
        this.forNavn = forNavn;
    }

    public String getEfterNavn() {
        return efterNavn;
    }

    public void setEfterNavn(String efterNavn) {
        this.efterNavn = efterNavn;
    }

    public int getAlder() {
        return alder;
    }

    public void setAlder(int alder) {
        this.alder = alder;
    }

    @Override
    public int compareTo(Customer otherCustomer) {
        int efterNavnResult = this.efterNavn.compareTo(otherCustomer.efterNavn);
        if (efterNavnResult != 0) {
            return efterNavnResult;
        }
        int forNavnResult = this.forNavn.compareTo(otherCustomer.forNavn);
        if (forNavnResult != 0) {
            return forNavnResult;
        }
        return Integer.compare(this.alder, otherCustomer.alder);
    }
}
