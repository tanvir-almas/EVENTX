import java.time.LocalDate;

public final class ConcertEvent extends EventListing {
    ConcertEvent(int id, String name, LocalDate date, String venue, double price, String extra) {
        super(id, name, date, venue, price, extra);
    }

    @Override
    public String getType() { return "Concert"; }

    @Override
    public String getExtraLabel() { return "Artist"; }
}
