package cu.xetid.ticket.feature.bookings.model;

import java.util.Objects;

/** Kotlin data class; defaults: visible = false, denomination = "", requestId = 0. */
public final class CreateProductUi {
    private final boolean visible;
    private final String denomination;
    private final int requestId;

    public CreateProductUi() { this(false, "", 0); }

    public CreateProductUi(boolean visible, String denomination, int requestId) {
        this.visible = visible;
        this.denomination = Objects.requireNonNull(denomination, "denomination");
        this.requestId = requestId;
    }

    public boolean getVisible() { return visible; }
    public String getDenomination() { return denomination; }
    public int getRequestId() { return requestId; }

    public CreateProductUi copy(boolean visible, String denomination, int requestId) {
        return new CreateProductUi(visible, denomination, requestId);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CreateProductUi)) return false;
        CreateProductUi other = (CreateProductUi) o;
        return visible == other.visible && denomination.equals(other.denomination) && requestId == other.requestId;
    }

    @Override public int hashCode() { return (Boolean.hashCode(visible) * 31 + denomination.hashCode()) * 31 + requestId; }

    @Override public String toString() {
        return "CreateProductUi(visible=" + visible + ", denomination=" + denomination + ", requestId=" + requestId + ")";
    }
}
