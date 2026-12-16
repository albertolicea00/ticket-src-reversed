package cu.xetid.ticket.feature.bookings.model;

import V8.w;
import Y4.u;
import java.util.List;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class TransportUiState {
    public static final int $stable = 8;
    private final List<u> conduces;
    private final boolean isConduceBSVisible;
    private final boolean isManageConduceBSVisible;
    private final int workId;

    public TransportUiState() {
        this(null, false, false, 0, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransportUiState copy$default(TransportUiState transportUiState, List list, boolean z10, boolean z11, int i, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = transportUiState.conduces;
        }
        if ((i8 & 2) != 0) {
            z10 = transportUiState.isConduceBSVisible;
        }
        if ((i8 & 4) != 0) {
            z11 = transportUiState.isManageConduceBSVisible;
        }
        if ((i8 & 8) != 0) {
            i = transportUiState.workId;
        }
        return transportUiState.copy(list, z10, z11, i);
    }

    public final List<u> component1() {
        return this.conduces;
    }

    public final boolean component2() {
        return this.isConduceBSVisible;
    }

    public final boolean component3() {
        return this.isManageConduceBSVisible;
    }

    public final int component4() {
        return this.workId;
    }

    public final TransportUiState copy(List<u> list, boolean z10, boolean z11, int i) {
        k.f(list, "conduces");
        return new TransportUiState(list, z10, z11, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransportUiState)) {
            return false;
        }
        TransportUiState transportUiState = (TransportUiState) obj;
        return k.a(this.conduces, transportUiState.conduces) && this.isConduceBSVisible == transportUiState.isConduceBSVisible && this.isManageConduceBSVisible == transportUiState.isManageConduceBSVisible && this.workId == transportUiState.workId;
    }

    public final List<u> getConduces() {
        return this.conduces;
    }

    public final int getWorkId() {
        return this.workId;
    }

    public int hashCode() {
        return (((((this.conduces.hashCode() * 31) + (this.isConduceBSVisible ? 1231 : 1237)) * 31) + (this.isManageConduceBSVisible ? 1231 : 1237)) * 31) + this.workId;
    }

    public final boolean isConduceBSVisible() {
        return this.isConduceBSVisible;
    }

    public final boolean isManageConduceBSVisible() {
        return this.isManageConduceBSVisible;
    }

    public String toString() {
        return "TransportUiState(conduces=" + this.conduces + ", isConduceBSVisible=" + this.isConduceBSVisible + ", isManageConduceBSVisible=" + this.isManageConduceBSVisible + ", workId=" + this.workId + ")";
    }

    public TransportUiState(List<u> list, boolean z10, boolean z11, int i) {
        k.f(list, "conduces");
        this.conduces = list;
        this.isConduceBSVisible = z10;
        this.isManageConduceBSVisible = z11;
        this.workId = i;
    }

    public /* synthetic */ TransportUiState(List list, boolean z10, boolean z11, int i, int i8, f fVar) {
        this((i8 & 1) != 0 ? w.f10723d : list, (i8 & 2) != 0 ? false : z10, (i8 & 4) != 0 ? false : z11, (i8 & 8) != 0 ? -1 : i);
    }
}
