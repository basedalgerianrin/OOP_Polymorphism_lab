package ie.atu.productv4;

public class Music extends Product{
    private String Description;
    private String Label;
    private String code;
    private String Artist;
    private double price;
    protected static int count = 0;

    public Music() {
        super();
        Description = "";
        Label = "";
        code = "";
        Artist = "";
        price = 0.0;
        count++;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getLabel() {
        return Label;
    }

    public void setLabel(String label) {
        Label = label;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getArtist() {
        return Artist;
    }

    public void setArtist(String artist) {
        Artist = artist;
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
        Music.count = count;
    }

    @Override
    public String toString() {
        return "Music\n"+
                "Description='" + Description + "\n" +
                ", Label='" + Label + "\n" +
                ", code='" + code + "\n" +
                ", Artist='" + Artist + "\n" +
                ", price=" + price;
    }
}
