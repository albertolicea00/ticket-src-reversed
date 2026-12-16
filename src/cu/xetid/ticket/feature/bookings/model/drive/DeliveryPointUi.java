package cu.xetid.ticket.feature.bookings.model.drive;

import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class DeliveryPointUi {
    public static final int $stable = 0;
    private final String name;
    private final String uuid;

    public DeliveryPointUi(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "uuid");
        this.name = str;
        this.uuid = str2;
    }

    public static /* synthetic */ DeliveryPointUi copy$default(DeliveryPointUi deliveryPointUi, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deliveryPointUi.name;
        }
        if ((i & 2) != 0) {
            str2 = deliveryPointUi.uuid;
        }
        return deliveryPointUi.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.uuid;
    }

    public final DeliveryPointUi copy(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "uuid");
        return new DeliveryPointUi(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeliveryPointUi)) {
            return false;
        }
        DeliveryPointUi deliveryPointUi = (DeliveryPointUi) obj;
        return k.a(this.name, deliveryPointUi.name) && k.a(this.uuid, deliveryPointUi.uuid);
    }

    public final String getName() {
        return this.name;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.uuid.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "DeliveryPointUi(name=" + this.name + ", uuid=" + this.uuid + ")";
    }
}
