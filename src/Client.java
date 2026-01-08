public class Client {
    private int customerID;
    private String name;
    private Dates arrive;
    private Dates leave;
    private int locatedAt;

    public int getLocatedAt() {
        return locatedAt;
    }

    public void setLocatedAt(int locatedAt) {
        this.locatedAt = locatedAt;
    }

    public Client(int id, String c, Dates dateIn, Dates dateOut) {
        setCustomerID(id);
        setName(c);
        setArrive(dateIn);
        setLeave(dateOut);
    }

    public void setCustomerID(int id) {
        customerID = id;
    }

    public void setName(String c) {
        name = c;
    }

    public void setArrive(Dates dateIn) {
        arrive = dateIn;
    }

    public void setLeave(Dates dateOut) {
        leave = dateOut;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public Dates getArrive() {
        return arrive;
    }

    public Dates getLeave() {
        return leave;
    }
}