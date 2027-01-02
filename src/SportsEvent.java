import java.time.LocalDate;

public final class SportsEvent extends EventListing {
    SportsEvent(int id, String name, LocalDate date, String venue, double price, String extra) {
        super(id, name, date, venue, price, extra);
    }

    @Override
    public String getType() { return "Sports"; }

    @Override
    public String getExtraLabel() { return "Teams"; }
}
