package cu.xetid.ticket.feature.bookings.model;

import R.a;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public interface CreateProductEvent {

    public static final class Denomination implements CreateProductEvent {
        public static final int $stable = 0;
        private final String value;

        public Denomination(String str) {
            k.f(str, "value");
            this.value = str;
        }

        public static /* synthetic */ Denomination copy$default(Denomination denomination, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = denomination.value;
            }
            return denomination.copy(str);
        }

        public final String component1() {
            return this.value;
        }

        public final Denomination copy(String str) {
            k.f(str, "value");
            return new Denomination(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Denomination) && k.a(this.value, ((Denomination) obj).value);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return a.l("Denomination(value=", this.value, ")");
        }
    }

    public static final class Submit implements CreateProductEvent {
        public static final int $stable = 0;
        public static final Submit INSTANCE = new Submit();

        private Submit() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Submit);
        }

        public int hashCode() {
            return -186980520;
        }

        public String toString() {
            return "Submit";
        }
    }

    public static final class Visible implements CreateProductEvent {
        public static final int $stable = 0;
        public static final Visible INSTANCE = new Visible();

        private Visible() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Visible);
        }

        public int hashCode() {
            return 833106226;
        }

        public String toString() {
            return "Visible";
        }
    }
}
