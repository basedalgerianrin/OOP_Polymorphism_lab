package ie.atu.productv4;



public class ProductDB {

    public static Product getProduct(String productCode) {
        // In a more realistic application, this code would get the data for the product from a file or database
        // For now, this code just uses if/else statements to return the correct product data

        //We need all the book and software objects, but what kind of object do we return?


        Product myProduct = null;
        Book myBook = null;
        Software mySoftware = null;
        Music myMusic = null;
        TV myTV = null;

        if (productCode.equalsIgnoreCase("java")) {
            myBook = new Book();
            myBook.setCode(productCode);
            myBook.setDescription("ATU Java Programming");
            myBook.setPrice(57.50);
            myBook.setAuthor("Joe Brown");
        } else if (productCode.equalsIgnoreCase("jsp")) {
            myBook = new Book();
            myBook.setCode(productCode);
            myBook.setDescription("Java Servlets and JSP");
            myBook.setPrice(57.50);
            myBook.setAuthor("Mike White");
        } else if (productCode.equalsIgnoreCase("mysql")) {
            myBook = new Book();
            myBook.setCode(productCode);
            myBook.setDescription("Lennon's MySQL");
            myBook.setPrice(54.50);
            myBook.setAuthor("Jim Lennon");
            myProduct = myBook;
        }

        else if (productCode.equalsIgnoreCase("studios")) {
            mySoftware = new Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Visual Studios");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Microsoft 1.1");
        } else if (productCode.equalsIgnoreCase("eclipse")) {
            mySoftware = new Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Build Java apps");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Eclipse Neon");
        } else if (productCode.equalsIgnoreCase("oracle")) {
            mySoftware = new Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Latest MySQL");
            mySoftware.setPrice(54.50);
            mySoftware.setVersion("Oracle 3.0");
            myProduct = mySoftware;
        } else if(productCode.equalsIgnoreCase("xxx")) {
            myMusic = new Music();
            myMusic.setCode(productCode);
            myMusic.setDescription("MySQL");
            myMusic.setPrice(57.50);
            myMusic.setLabel("Empire");
            myMusic.setArtist("XXXTENTACTION");
            myProduct = myMusic;

        } else if(productCode.equalsIgnoreCase("pan")) {
            myTV = new TV();
            myTV.setCode(productCode);
            myTV.setDescription("MySQL");
            myTV.setPrice(57.50);
            myTV.setManufacturer("Panasonic");
            myTV.setScreensize("60'");

            myProduct = myTV;

        }

        return myProduct;

    }
}