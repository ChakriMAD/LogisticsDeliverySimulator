package Model;

public class Customer extends Location {


    public Customer(String id, String name) {
        super(id, name, LocationType.CUSTOMER);
    }

    @Override
    public void displayInfo() {
        System.out.println("===== Customer Information =====");
        System.out.println("ID : " + getId());
        System.out.println("Name : " + getName());
        System.out.println("Type : " + getType());
        System.out.println("================================");
    }
}
