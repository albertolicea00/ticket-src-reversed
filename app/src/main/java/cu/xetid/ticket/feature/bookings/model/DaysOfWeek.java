package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.R;

public enum DaysOfWeek {
    SUNDAY(R.string.sunday, "domingo"), MONDAY(R.string.monday, "lunes"),
    TUESDAY(R.string.tuesday, "martes"), WEDNESDAY(R.string.wednesday, "miercoles"),
    THURSDAY(R.string.thursday, "jueves"), FRIDAY(R.string.friday, "viernes"),
    SATURDAY(R.string.saturday, "sabado");

    private final int label;
    private final String value;

    DaysOfWeek(int label, String value) { this.label = label; this.value = value; }
    public int getLabel() { return label; }
    public String getValue() { return value; }
}
