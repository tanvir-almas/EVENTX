
import java.time.LocalDate;


public abstract class EventListing {
    private final int id;              // never changes after creation
    private final String name;
    private final LocalDate date;
    private final String venue;
    private final double price;
    private final String extra;

    protected Event(int id, String name, LocalDate date, String venue, double price, String extra) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.price = price;
        this.extra = extra;
    }


    public abstract String getType();
    public abstract String getExtraLabel();

    public String getDetails() {
        return getType() + ": " + name + " (ID " + id + ")\n"
                + date + " at " + venue + "\n"
                + "Ticket: " + price + " BDT\n"
                + getExtraLabel() + ": " + extra;
    }


    public static EventListing create(String type, int id, String name, LocalDate date,
                               String venue, double price, String extra) {
        return switch (type) {
            case "Concert" -> new ConcertEvent(id, name, date, venue, price, extra);
            case "Seminar" -> new SeminarEvent(id, name, date, venue, price, extra);
            case "Sports" -> new SportsEvent(id, name, date, venue, price, extra);
            default -> throw new IllegalArgumentException("Unknown event type: " + type);
        };

    public int getId() { return id; }
    public String getName() { return name; }
    public LocalDate getDate() { return date; }
    public String getVenue() { return venue; }
    public double getPrice() { return price; }
    public String getExtra() { return extra; }
}
