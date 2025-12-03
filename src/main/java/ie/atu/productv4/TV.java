package ie.atu.productv4;

public class TV extends Product {
    private String Description;
    private String Manufacturer;
    private String code;
    private String Screensize;
    private double price;
    protected static int count = 0;

    public TV() {
        super();
        Description = "";
        Manufacturer = "";
        code = "";
        Screensize = "";
        price = 0.0;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getManufacturer() {
        return Manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        Manufacturer = manufacturer;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getScreensize() {
        return Screensize;
    }

    public void setScreensize(String screensize) {
        Screensize = screensize;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        TV.count = count;
    }

    @Override
    public String toString() {
        return "TV\n" +
                "Description='" + Description + "\n" +
                ", Manufacturer='" + Manufacturer + "\n" +
                ", code='" + code + "\n" +
                ", Screensize='" + Screensize + "\n" +
                ", price=" + price;
    }
}
