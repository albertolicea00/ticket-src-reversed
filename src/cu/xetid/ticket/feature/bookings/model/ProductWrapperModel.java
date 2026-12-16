package cu.xetid.ticket.feature.bookings.model;

import Z4.a;
import Z4.b;
import p086i9.f;
import p086i9.k;
import p166r9.p;

/* JADX INFO: loaded from: classes.dex */
public final class ProductWrapperModel {
    public static final int $stable = 8;
    private final a measure;
    private final b product;
    private final String textQuantity;

    public ProductWrapperModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ProductWrapperModel copy$default(ProductWrapperModel productWrapperModel, b bVar, a aVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bVar = productWrapperModel.product;
        }
        if ((i & 2) != 0) {
            aVar = productWrapperModel.measure;
        }
        if ((i & 4) != 0) {
            str = productWrapperModel.textQuantity;
        }
        return productWrapperModel.copy(bVar, aVar, str);
    }

    public final b component1() {
        return this.product;
    }

    public final a component2() {
        return this.measure;
    }

    public final String component3() {
        return this.textQuantity;
    }

    public final ProductWrapperModel copy(b bVar, a aVar, String str) {
        k.f(str, "textQuantity");
        return new ProductWrapperModel(bVar, aVar, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductWrapperModel)) {
            return false;
        }
        ProductWrapperModel productWrapperModel = (ProductWrapperModel) obj;
        return k.a(this.product, productWrapperModel.product) && k.a(this.measure, productWrapperModel.measure) && k.a(this.textQuantity, productWrapperModel.textQuantity);
    }

    public final a getMeasure() {
        return this.measure;
    }

    public final b getProduct() {
        return this.product;
    }

    public final String getTextQuantity() {
        return this.textQuantity;
    }

    public int hashCode() {
        b bVar = this.product;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        a aVar = this.measure;
        return this.textQuantity.hashCode() + ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public String toString() {
        b bVar = this.product;
        a aVar = this.measure;
        String str = this.textQuantity;
        StringBuilder sb = new StringBuilder("ProductWrapperModel(product=");
        sb.append(bVar);
        sb.append(", measure=");
        sb.append(aVar);
        sb.append(", textQuantity=");
        return p072h1.b.H(sb, str, ")");
    }

    public final boolean validateFields() {
        return (this.product == null || this.measure == null || p.l0(this.textQuantity) == null) ? false : true;
    }

    public ProductWrapperModel(b bVar, a aVar, String str) {
        k.f(str, "textQuantity");
        this.product = bVar;
        this.measure = aVar;
        this.textQuantity = str;
    }

    public /* synthetic */ ProductWrapperModel(b bVar, a aVar, String str, int i, f fVar) {
        this((i & 1) != 0 ? null : bVar, (i & 2) != 0 ? null : aVar, (i & 4) != 0 ? "" : str);
    }
}
