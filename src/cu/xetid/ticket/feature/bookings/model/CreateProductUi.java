package cu.xetid.ticket.feature.bookings.model;

import A.y;
import R.a;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class CreateProductUi {
    public static final int $stable = 0;
    private final String denomination;
    private final int requestId;
    private final boolean visible;

    public CreateProductUi() {
        this(false, null, 0, 7, null);
    }

    public static /* synthetic */ CreateProductUi copy$default(CreateProductUi createProductUi, boolean z10, String str, int i, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z10 = createProductUi.visible;
        }
        if ((i8 & 2) != 0) {
            str = createProductUi.denomination;
        }
        if ((i8 & 4) != 0) {
            i = createProductUi.requestId;
        }
        return createProductUi.copy(z10, str, i);
    }

    public final boolean component1() {
        return this.visible;
    }

    public final String component2() {
        return this.denomination;
    }

    public final int component3() {
        return this.requestId;
    }

    public final CreateProductUi copy(boolean z10, String str, int i) {
        k.f(str, "denomination");
        return new CreateProductUi(z10, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateProductUi)) {
            return false;
        }
        CreateProductUi createProductUi = (CreateProductUi) obj;
        return this.visible == createProductUi.visible && k.a(this.denomination, createProductUi.denomination) && this.requestId == createProductUi.requestId;
    }

    public final String getDenomination() {
        return this.denomination;
    }

    public final int getRequestId() {
        return this.requestId;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        return y.s(this.denomination, (this.visible ? 1231 : 1237) * 31, 31) + this.requestId;
    }

    public String toString() {
        boolean z10 = this.visible;
        String str = this.denomination;
        int i = this.requestId;
        StringBuilder sb = new StringBuilder("CreateProductUi(visible=");
        sb.append(z10);
        sb.append(", denomination=");
        sb.append(str);
        sb.append(", requestId=");
        return a.n(sb, i, ")");
    }

    public CreateProductUi(boolean z10, String str, int i) {
        k.f(str, "denomination");
        this.visible = z10;
        this.denomination = str;
        this.requestId = i;
    }

    public /* synthetic */ CreateProductUi(boolean z10, String str, int i, int i8, f fVar) {
        this((i8 & 1) != 0 ? false : z10, (i8 & 2) != 0 ? "" : str, (i8 & 4) != 0 ? 0 : i);
    }
}
