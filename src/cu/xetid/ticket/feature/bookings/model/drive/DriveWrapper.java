package cu.xetid.ticket.feature.bookings.model.drive;

import Y4.u;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class DriveWrapper {
    public static final int $stable = 8;
    private final u conduce;
    private final PickUpPointUi pickUpPointUi;

    public DriveWrapper(u uVar, PickUpPointUi pickUpPointUi) {
        k.f(uVar, "conduce");
        k.f(pickUpPointUi, "pickUpPointUi");
        this.conduce = uVar;
        this.pickUpPointUi = pickUpPointUi;
    }

    public static /* synthetic */ DriveWrapper copy$default(DriveWrapper driveWrapper, u uVar, PickUpPointUi pickUpPointUi, int i, Object obj) {
        if ((i & 1) != 0) {
            uVar = driveWrapper.conduce;
        }
        if ((i & 2) != 0) {
            pickUpPointUi = driveWrapper.pickUpPointUi;
        }
        return driveWrapper.copy(uVar, pickUpPointUi);
    }

    public final u component1() {
        return this.conduce;
    }

    public final PickUpPointUi component2() {
        return this.pickUpPointUi;
    }

    public final DriveWrapper copy(u uVar, PickUpPointUi pickUpPointUi) {
        k.f(uVar, "conduce");
        k.f(pickUpPointUi, "pickUpPointUi");
        return new DriveWrapper(uVar, pickUpPointUi);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveWrapper)) {
            return false;
        }
        DriveWrapper driveWrapper = (DriveWrapper) obj;
        return k.a(this.conduce, driveWrapper.conduce) && k.a(this.pickUpPointUi, driveWrapper.pickUpPointUi);
    }

    public final u getConduce() {
        return this.conduce;
    }

    public final PickUpPointUi getPickUpPointUi() {
        return this.pickUpPointUi;
    }

    public int hashCode() {
        return this.pickUpPointUi.hashCode() + (this.conduce.hashCode() * 31);
    }

    public String toString() {
        return "DriveWrapper(conduce=" + this.conduce + ", pickUpPointUi=" + this.pickUpPointUi + ")";
    }
}
