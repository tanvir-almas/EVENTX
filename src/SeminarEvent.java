import java.time.LocalDate;

public final class SeminarEvent extends EventListing {
    SeminarEvent(int id, String name, LocalDate date, String venue, double price, String extra) {
        super(id, name, date, venue, price, extra);
    }

    @Override
    public String getType() { return "Seminar"; }

    @Override
    public String getExtraLabel() { return "Speaker"; }
}
