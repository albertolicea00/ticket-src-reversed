package cu.xetid.ticket.feature.bookings.model;

import C8.f;
import cu.xetid.ticket.R;
import p021b9.a;

/* JADX INFO: loaded from: classes.dex */
public enum TransportDataAdditionalPurpose {
    PickUp(1, R.string.pick_up),
    Delivery(2, R.string.delivery),
    Check(3, R.string.check);

    private static final /* synthetic */ a $ENTRIES = f.n(values());
    private final int code;
    private final int text;

    TransportDataAdditionalPurpose(int i, int i8) {
        this.code = i;
        this.text = i8;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getText() {
        return this.text;
    }
}
