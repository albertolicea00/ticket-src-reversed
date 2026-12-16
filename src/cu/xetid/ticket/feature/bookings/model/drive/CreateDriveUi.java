package cu.xetid.ticket.feature.bookings.model.drive;

import V8.w;
import cu.xetid.ticket.feature.bookings.model.ProductWrapperModel;
import java.util.List;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class CreateDriveUi {
    public static final int $stable = 8;
    private final ProductWrapperModel currentProduct;
    private final List<ProductWrapperModel> products;
    private final PickUpPointUi selectedDelivery;

    public CreateDriveUi(PickUpPointUi pickUpPointUi, ProductWrapperModel productWrapperModel, List<ProductWrapperModel> list) {
        k.f(pickUpPointUi, "selectedDelivery");
        k.f(productWrapperModel, "currentProduct");
        k.f(list, "products");
        this.selectedDelivery = pickUpPointUi;
        this.currentProduct = productWrapperModel;
        this.products = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateDriveUi copy$default(CreateDriveUi createDriveUi, PickUpPointUi pickUpPointUi, ProductWrapperModel productWrapperModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            pickUpPointUi = createDriveUi.selectedDelivery;
        }
        if ((i & 2) != 0) {
            productWrapperModel = createDriveUi.currentProduct;
        }
        if ((i & 4) != 0) {
            list = createDriveUi.products;
        }
        return createDriveUi.copy(pickUpPointUi, productWrapperModel, list);
    }

    public final PickUpPointUi component1() {
        return this.selectedDelivery;
    }

    public final ProductWrapperModel component2() {
        return this.currentProduct;
    }

    public final List<ProductWrapperModel> component3() {
        return this.products;
    }

    public final CreateDriveUi copy(PickUpPointUi pickUpPointUi, ProductWrapperModel productWrapperModel, List<ProductWrapperModel> list) {
        k.f(pickUpPointUi, "selectedDelivery");
        k.f(productWrapperModel, "currentProduct");
        k.f(list, "products");
        return new CreateDriveUi(pickUpPointUi, productWrapperModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateDriveUi)) {
            return false;
        }
        CreateDriveUi createDriveUi = (CreateDriveUi) obj;
        return k.a(this.selectedDelivery, createDriveUi.selectedDelivery) && k.a(this.currentProduct, createDriveUi.currentProduct) && k.a(this.products, createDriveUi.products);
    }

    public final ProductWrapperModel getCurrentProduct() {
        return this.currentProduct;
    }

    public final List<ProductWrapperModel> getProducts() {
        return this.products;
    }

    public final PickUpPointUi getSelectedDelivery() {
        return this.selectedDelivery;
    }

    public int hashCode() {
        return this.products.hashCode() + ((this.currentProduct.hashCode() + (this.selectedDelivery.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "CreateDriveUi(selectedDelivery=" + this.selectedDelivery + ", currentProduct=" + this.currentProduct + ", products=" + this.products + ")";
    }

    public final boolean validateData() {
        return !this.products.isEmpty();
    }

    public /* synthetic */ CreateDriveUi(PickUpPointUi pickUpPointUi, ProductWrapperModel productWrapperModel, List list, int i, f fVar) {
        if ((i & 2) != 0) {
            productWrapperModel = new ProductWrapperModel(null, null, null, 7, null);
        }
        this(pickUpPointUi, productWrapperModel, (i & 4) != 0 ? w.f10723d : list);
    }
}
