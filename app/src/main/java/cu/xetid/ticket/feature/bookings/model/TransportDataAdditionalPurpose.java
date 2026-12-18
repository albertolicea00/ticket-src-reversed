package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.R;

public enum TransportDataAdditionalPurpose {
    PickUp(1, R.string.pick_up), Delivery(2, R.string.delivery), Check(3, R.string.check);

    private final int code;
    private final int text;

    TransportDataAdditionalPurpose(int code, int text) { this.code = code; this.text = text; }
    public int getCode() { return code; }
    public int getText() { return text; }
}
