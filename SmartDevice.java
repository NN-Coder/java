public class SmartDevice {
    private String brand;

    public SmartDevice(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brandNew) {
        this.brand = brandNew;
    }

    public String toString() {
        return this.getBrand();
    }

    public static void main(String[] args) {
        Smartphone p1 = new Smartphone("Samsung", 1234567890);
        Smartphone p2 = new Smartphone("Apple", 2137426521);
        p1.setPhone(1098765432);
        p2.setBrand("Google");
        System.out.println(p1.toString());
        System.out.println(p2.toString());
    }
}

class Smartphone extends SmartDevice {
    private int phoneNumber;

    public Smartphone(String brand, int phoneNumber) {
        super(brand);
        this.phoneNumber = phoneNumber;
    }

    public int getPhone() {
        return phoneNumber;
    }

    public void setPhone(int phoneNew) {
        this.phoneNumber = phoneNew;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + this.getPhone();
    }
}