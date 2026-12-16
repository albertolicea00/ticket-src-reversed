package cu.xetid.ticket.feature.bookings.model.drive;

import A.y;
import p072h1.b;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class PickUpPointUi {
    public static final int $stable = 0;
    private final String deliveryAssigned;
    private final String name;
    private final String uuid;

    public PickUpPointUi(String str, String str2, String str3) {
        k.f(str, "name");
        k.f(str2, "uuid");
        k.f(str3, "deliveryAssigned");
        this.name = str;
        this.uuid = str2;
        this.deliveryAssigned = str3;
    }

    public static /* synthetic */ PickUpPointUi copy$default(PickUpPointUi pickUpPointUi, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pickUpPointUi.name;
        }
        if ((i & 2) != 0) {
            str2 = pickUpPointUi.uuid;
        }
        if ((i & 4) != 0) {
            str3 = pickUpPointUi.deliveryAssigned;
        }
        return pickUpPointUi.copy(str, str2, str3);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.uuid;
    }

    public final String component3() {
        return this.deliveryAssigned;
    }

    public final PickUpPointUi copy(String str, String str2, String str3) {
        k.f(str, "name");
        k.f(str2, "uuid");
        k.f(str3, "deliveryAssigned");
        return new PickUpPointUi(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PickUpPointUi)) {
            return false;
        }
        PickUpPointUi pickUpPointUi = (PickUpPointUi) obj;
        return k.a(this.name, pickUpPointUi.name) && k.a(this.uuid, pickUpPointUi.uuid) && k.a(this.deliveryAssigned, pickUpPointUi.deliveryAssigned);
    }

    public final String getDeliveryAssigned() {
        return this.deliveryAssigned;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.deliveryAssigned.hashCode() + y.s(this.uuid, this.name.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.uuid;
        return b.H(b.J("PickUpPointUi(name=", str, ", uuid=", str2, ", deliveryAssigned="), this.deliveryAssigned, ")");
    }
}
