package cu.xetid.ticket.feature.bookings.model.drive;

import V8.w;
import java.util.List;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class DrivePoints {
    public static final int $stable = 8;
    private final List<String> deliveryIds;
    private final String originId;

    /* JADX WARN: Multi-variable type inference failed */
    public DrivePoints() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DrivePoints copy$default(DrivePoints drivePoints, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = drivePoints.originId;
        }
        if ((i & 2) != 0) {
            list = drivePoints.deliveryIds;
        }
        return drivePoints.copy(str, list);
    }

    public final String component1() {
        return this.originId;
    }

    public final List<String> component2() {
        return this.deliveryIds;
    }

    public final DrivePoints copy(String str, List<String> list) {
        k.f(str, "originId");
        k.f(list, "deliveryIds");
        return new DrivePoints(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrivePoints)) {
            return false;
        }
        DrivePoints drivePoints = (DrivePoints) obj;
        return k.a(this.originId, drivePoints.originId) && k.a(this.deliveryIds, drivePoints.deliveryIds);
    }

    public final List<String> getDeliveryIds() {
        return this.deliveryIds;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public int hashCode() {
        return this.deliveryIds.hashCode() + (this.originId.hashCode() * 31);
    }

    public String toString() {
        return "DrivePoints(originId=" + this.originId + ", deliveryIds=" + this.deliveryIds + ")";
    }

    public DrivePoints(String str, List<String> list) {
        k.f(str, "originId");
        k.f(list, "deliveryIds");
        this.originId = str;
        this.deliveryIds = list;
    }

    public /* synthetic */ DrivePoints(String str, List list, int i, f fVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? w.f10723d : list);
    }
}
