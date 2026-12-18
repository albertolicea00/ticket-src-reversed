package cu.xetid.ticket.feature.bookings.model;

import java.util.Objects;

/** Kotlin sealed interface; Submit and Visible are data objects (constant hashCode values from the APK). */
public interface CreateProductEvent {

    final class Denomination implements CreateProductEvent {
        private final String value;

        public Denomination(String value) { this.value = Objects.requireNonNull(value, "value"); }

        public String getValue() { return value; }

        public Denomination copy(String value) { return new Denomination(value); }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            return o instanceof Denomination && value.equals(((Denomination) o).value);
        }

        @Override public int hashCode() { return value.hashCode(); }

        @Override public String toString() { return "Denomination(value=" + value + ")"; }
    }

    final class Submit implements CreateProductEvent {
        public static final Submit INSTANCE = new Submit();

        private Submit() { }

        @Override public boolean equals(Object o) { return this == o || o instanceof Submit; }
        @Override public int hashCode() { return -186980520; }
        @Override public String toString() { return "Submit"; }
    }

    final class Visible implements CreateProductEvent {
        public static final Visible INSTANCE = new Visible();

        private Visible() { }

        @Override public boolean equals(Object o) { return this == o || o instanceof Visible; }
        @Override public int hashCode() { return 833106226; }
        @Override public String toString() { return "Visible"; }
    }
}
