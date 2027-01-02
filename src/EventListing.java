public abstract class EventListing {
    // private: other classes must use the getters
    private final int id;
    private String name;
    private String date;
    private String venue;
    private double price;
    private String extra;

    public EventListing(int id, String name, String date, String venue, double price, String extra) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.price = price;
        this.extra = extra;
    }

    // every child class must write these two
    public abstract String getType();
    public abstract String getExtraLabel();

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDate() { return date; }
    public String getVenue() { return venue; }
    public double getPrice() { return price; }
    public String getExtra() { return extra; }
}
