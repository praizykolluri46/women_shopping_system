import java.util.*;

class ClothingItem {
    protected String category;
    protected String name;
    protected String details;
    protected String color;
    protected int quantity;
    protected double price;

    public ClothingItem(String category, String name, String details,
                        String color, int quantity, double price) {
        this.category = category;
        this.name = name;
        this.details = details;
        this.color = color;
        this.quantity = quantity;
        this.price = price;
    }

    public double getTotal() {
        return price * quantity;
    }
}

/* ===============================
   MAIN CLASS
   =============================== */
public class GirlsShoppingSystem {

    static final double GST_RATE = 0.18;
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    static ArrayList<ClothingItem> cart = new ArrayList<>();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            System.out.println("\n===== WOMEN FASHION STORE =====");
            System.out.println("1. Western Wear");
            System.out.println("2. Traditional Wear");
            System.out.println("3. Daily Wear");
            System.out.println("4. Footwear");
            System.out.println("5. Fabrics");
            System.out.println("6. Exit & Generate Bill");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> westernWear();
                case 2 -> traditionalWear();
                case 3 -> dailyWear();
                case 4 -> footwear();
                case 5 -> fabrics();
                case 6 -> {
                    generateBill();
                    running = false;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    /* ===============================
       WESTERN WEAR
       =============================== */
    static void westernWear() {

        System.out.println("\n1. Long Frock  - 1500");
        System.out.println("2. Tops        - 800");
        System.out.println("3. Jeans       - 1400");

        int ch = sc.nextInt();
        sc.nextLine();

        String item = "";
        double price = 0;
        String details = "";
        int availableQty = 10;

        if (ch == 1 || ch == 2) {
            item = (ch == 1) ? "Long Frock" : "Top";
            price = (ch == 1) ? 1500 : 800;
            details = selectSize() + ", " + selectSleeve();
        } else if (ch == 3) {
            item = "Jeans";
            price = 1400;
            availableQty = 8;

            System.out.println("Select Size: 26 28 30 32 34");
            String size = sc.nextLine();

            System.out.println("Type: 1.Skinny 2.Regular 3.Baggy");
            int t = sc.nextInt();
            sc.nextLine();
            String type = (t == 1) ? "Skinny" : (t == 2) ? "Regular" : "Baggy";

            details = "Size " + size + ", " + type;
        }

        String color = selectColor(
                ch == 3 ?
                        new String[]{"Black","Blue","SkyBlue","Brown","Grey"}
                        : defaultColors()
        );

        System.out.println("Available Quantity: " + availableQty);
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        if (qty > availableQty) {
            System.out.println("❌ Exceeds available quantity!");
            return;
        }

        cart.add(new ClothingItem("Western Wear", item, details, color, qty, price));
    }

    /* ===============================
       TRADITIONAL WEAR
       =============================== */
    static void traditionalWear() {

        System.out.println("\n1. Saree       - 3000");
        System.out.println("2. Half Saree  - 3500");
        System.out.println("3. Lehanga     - 4500");
        System.out.println("4. Blouse      - 1200");

        int ch = sc.nextInt();
        sc.nextLine();

        String item = "";
        String details = "";
        double price = 0;
        int availableQty = 6;

        if (ch == 1) {
            item = "Saree";
            price = 3000;
            details = selectSareeType();
        } else if (ch == 2) {
            item = "Half Saree";
            price = 3500;
            details = "Traditional";
        } else if (ch == 3) {
            item = "Lehanga";
            price = 4500;
            details = selectSize();
        } else if (ch == 4) {
            item = "Blouse";
            price = 1200;

            System.out.print("Waist Size: ");
            String waist = sc.nextLine();
            System.out.print("Shoulder Length: ");
            String shoulder = sc.nextLine();

            details = "Waist " + waist + ", Shoulder " + shoulder + ", " + selectSleeve();
        }

        String color = selectColor(defaultColors());

        System.out.println("Available Quantity: " + availableQty);
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        if (qty > availableQty) {
            System.out.println("❌ Exceeds available quantity!");
            return;
        }

        cart.add(new ClothingItem("Traditional Wear", item, details, color, qty, price));
    }

    /* ===============================
       DAILY WEAR
       =============================== */
    static void dailyWear() {

        System.out.println("\n1. T-Shirt     - 700");
        System.out.println("2. Jeggings    - 900");
        System.out.println("3. Night Dress - 1100");
        System.out.println("4. Kurta Set   - 1800");
        System.out.println("5. Plazo Set   - 2000");

        int ch = sc.nextInt();
        sc.nextLine();

        String item = "";
        double price = 0;
        String details = "";
        int availableQty = 12;

        switch (ch) {
            case 1 -> { item="T-Shirt"; price=700; details=selectSize()+", "+selectSleeve(); }
            case 2 -> { item="Jeggings"; price=900; details=selectSize(); }
            case 3 -> {
                item="Night Dress"; price=1100;
                System.out.println("1.Round Neck 2.Collar");
                details = (sc.nextInt()==1)?"Round Neck":"Collar";
                sc.nextLine();
            }
            case 4 -> { item="Kurta Set"; price=1800; details=selectSize()+", "+selectSleeve(); }
            case 5 -> { item="Plazo Set"; price=2000; details=selectSize(); }
        }

        String color = selectColor(defaultColors());

        System.out.println("Available Quantity: " + availableQty);
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        if (qty > availableQty) {
            System.out.println("❌ Exceeds available quantity!");
            return;
        }

        cart.add(new ClothingItem("Daily Wear", item, details, color, qty, price));
    }

    /* ===============================
       FOOTWEAR
       =============================== */
    static void footwear() {

        System.out.println("\n1. Heels  - 1200");
        System.out.println("2. Flats  - 800");
        System.out.println("3. Shoes  - 1500");

        int ch = sc.nextInt();
        sc.nextLine();

        String item = (ch==1)?"Heels":(ch==2)?"Flats":"Shoes";
        double price = (ch==1)?1200:(ch==2)?800:1500;
        int availableQty = 5;

        System.out.println("Sizes: 5 6 7 8");
        String size = sc.nextLine();

        String color = selectColor(defaultColors());

        System.out.println("Available Quantity: " + availableQty);
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        if (qty > availableQty) {
            System.out.println("❌ Exceeds available quantity!");
            return;
        }

        cart.add(new ClothingItem("Footwear", item, "Size "+size, color, qty, price));
    }

    /* ===============================
       FABRICS
       =============================== */
    static void fabrics() {

        System.out.println("\n1.Cotton(200/m)\n2.Silk(500/m)\n3.Denim(300/m)\n4.Georgette(400/m)");
        int ch = sc.nextInt();
        sc.nextLine();

        String fabric = (ch==1)?"Cotton":(ch==2)?"Silk":(ch==3)?"Denim":"Georgette";
        double rate = (ch==1)?200:(ch==2)?500:(ch==3)?300:400;

        System.out.print("Meters required: ");
        int meters = sc.nextInt();
        sc.nextLine();

        String color = selectColor(defaultColors());

        cart.add(new ClothingItem("Fabric", fabric, meters+" meters", color, 1, rate*meters));
    }

    /* ===============================
       BILL
       =============================== */
    static void generateBill() {

        double subtotal = 0;
        System.out.println("\n=========== FINAL BILL ===========");

        for (ClothingItem i : cart) {
            subtotal += i.getTotal();
            System.out.println(i.category+" | "+i.name);
            System.out.println(" "+i.details);
            System.out.println(" Color: "+i.color);
            System.out.println(" Qty: "+i.quantity);
            System.out.println(" Price: "+i.getTotal());
            System.out.println("---------------------------------");
        }

        double gst = subtotal * GST_RATE;
        double total = subtotal + gst;

        System.out.println("Subtotal : "+subtotal);
        System.out.println("GST 18%  : "+gst);
        System.out.println("TOTAL    : "+total);
        System.out.println("Invoice  : "+(rand.nextInt(900000)+100000));
        System.out.println("=================================");
    }

    /* ===============================
       HELPERS
       =============================== */
    static String selectSize() {
        System.out.println("Select Size: XS S M L XL XXL XXXL");
        return sc.nextLine();
    }

    static String selectSleeve() {
        System.out.println("1.Sleeve 2.Sleeveless");
        return (sc.nextInt()==1)?"Sleeve":"Sleeveless";
    }

    static String selectSareeType() {
        System.out.println("1.Silk 2.Cotton 3.Banarasi 4.Georgette");
        int ch = sc.nextInt();
        sc.nextLine();
        return (ch==1)?"Silk Saree":(ch==2)?"Cotton Saree":(ch==3)?"Banarasi Saree":"Georgette Saree";
    }

    static String selectColor(String[] colors) {
        for (int i=0;i<colors.length;i++)
            System.out.println((i+1)+". "+colors[i]);
        int c = sc.nextInt();
        sc.nextLine();
        return colors[c-1];
    }

    static String[] defaultColors() {
        return new String[]{"Red","Blue","Black","Green","Pink","Yellow","White","Purple"};
    }
}
