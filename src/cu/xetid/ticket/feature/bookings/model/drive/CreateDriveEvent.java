package cu.xetid.ticket.feature.bookings.model.drive;

import Z4.a;
import Z4.b;
import cu.xetid.ticket.feature.bookings.model.ProductWrapperModel;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public interface CreateDriveEvent {

    public static final class AddProductEvent implements CreateDriveEvent {
        public static final int $stable = 0;
        public static final AddProductEvent INSTANCE = new AddProductEvent();

        private AddProductEvent() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AddProductEvent);
        }

        public int hashCode() {
            return -334461803;
        }

        public String toString() {
            return "AddProductEvent";
        }
    }

    public static final class DeleteProductEvent implements CreateDriveEvent {
        public static final int $stable = 8;
        private final ProductWrapperModel driveProduct;

        public DeleteProductEvent(ProductWrapperModel productWrapperModel) {
            k.f(productWrapperModel, "driveProduct");
            this.driveProduct = productWrapperModel;
        }

        public static /* synthetic */ DeleteProductEvent copy$default(DeleteProductEvent deleteProductEvent, ProductWrapperModel productWrapperModel, int i, Object obj) {
            if ((i & 1) != 0) {
                productWrapperModel = deleteProductEvent.driveProduct;
            }
            return deleteProductEvent.copy(productWrapperModel);
        }

        public final ProductWrapperModel component1() {
            return this.driveProduct;
        }

        public final DeleteProductEvent copy(ProductWrapperModel productWrapperModel) {
            k.f(productWrapperModel, "driveProduct");
            return new DeleteProductEvent(productWrapperModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DeleteProductEvent) && k.a(this.driveProduct, ((DeleteProductEvent) obj).driveProduct);
        }

        public final ProductWrapperModel getDriveProduct() {
            return this.driveProduct;
        }

        public int hashCode() {
            return this.driveProduct.hashCode();
        }

        public String toString() {
            return "DeleteProductEvent(driveProduct=" + this.driveProduct + ")";
        }
    }

    public static final class HideSheet implements CreateDriveEvent {
        public static final int $stable = 0;
        public static final HideSheet INSTANCE = new HideSheet();

        private HideSheet() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HideSheet);
        }

        public int hashCode() {
            return -722339226;
        }

        public String toString() {
            return "HideSheet";
        }
    }

    public static final class PickUpPoint implements CreateDriveEvent {
        public static final int $stable = 0;
        private final PickUpPointUi pickUpPoint;

        public PickUpPoint(PickUpPointUi pickUpPointUi) {
            k.f(pickUpPointUi, "pickUpPoint");
            this.pickUpPoint = pickUpPointUi;
        }

        public static /* synthetic */ PickUpPoint copy$default(PickUpPoint pickUpPoint, PickUpPointUi pickUpPointUi, int i, Object obj) {
            if ((i & 1) != 0) {
                pickUpPointUi = pickUpPoint.pickUpPoint;
            }
            return pickUpPoint.copy(pickUpPointUi);
        }

        public final PickUpPointUi component1() {
            return this.pickUpPoint;
        }

        public final PickUpPoint copy(PickUpPointUi pickUpPointUi) {
            k.f(pickUpPointUi, "pickUpPoint");
            return new PickUpPoint(pickUpPointUi);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PickUpPoint) && k.a(this.pickUpPoint, ((PickUpPoint) obj).pickUpPoint);
        }

        public final PickUpPointUi getPickUpPoint() {
            return this.pickUpPoint;
        }

        public int hashCode() {
            return this.pickUpPoint.hashCode();
        }

        public String toString() {
            return "PickUpPoint(pickUpPoint=" + this.pickUpPoint + ")";
        }
    }

    public static final class SelectMeasureEvent implements CreateDriveEvent {
        public static final int $stable = 8;
        private final a measure;

        public SelectMeasureEvent(a aVar) {
            k.f(aVar, "measure");
            this.measure = aVar;
        }

        public static /* synthetic */ SelectMeasureEvent copy$default(SelectMeasureEvent selectMeasureEvent, a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                aVar = selectMeasureEvent.measure;
            }
            return selectMeasureEvent.copy(aVar);
        }

        public final a component1() {
            return this.measure;
        }

        public final SelectMeasureEvent copy(a aVar) {
            k.f(aVar, "measure");
            return new SelectMeasureEvent(aVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectMeasureEvent) && k.a(this.measure, ((SelectMeasureEvent) obj).measure);
        }

        public final a getMeasure() {
            return this.measure;
        }

        public int hashCode() {
            return this.measure.hashCode();
        }

        public String toString() {
            return "SelectMeasureEvent(measure=" + this.measure + ")";
        }
    }

    public static final class SelectProductEvent implements CreateDriveEvent {
        public static final int $stable = 8;
        private final b value;

        public SelectProductEvent(b bVar) {
            k.f(bVar, "value");
            this.value = bVar;
        }

        public static /* synthetic */ SelectProductEvent copy$default(SelectProductEvent selectProductEvent, b bVar, int i, Object obj) {
            if ((i & 1) != 0) {
                bVar = selectProductEvent.value;
            }
            return selectProductEvent.copy(bVar);
        }

        public final b component1() {
            return this.value;
        }

        public final SelectProductEvent copy(b bVar) {
            k.f(bVar, "value");
            return new SelectProductEvent(bVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectProductEvent) && k.a(this.value, ((SelectProductEvent) obj).value);
        }

        public final b getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "SelectProductEvent(value=" + this.value + ")";
        }
    }

    public static final class TextQuantityEvent implements CreateDriveEvent {
        public static final int $stable = 0;
        private final String value;

        public TextQuantityEvent(String str) {
            k.f(str, "value");
            this.value = str;
        }

        public static /* synthetic */ TextQuantityEvent copy$default(TextQuantityEvent textQuantityEvent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = textQuantityEvent.value;
            }
            return textQuantityEvent.copy(str);
        }

        public final String component1() {
            return this.value;
        }

        public final TextQuantityEvent copy(String str) {
            k.f(str, "value");
            return new TextQuantityEvent(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TextQuantityEvent) && k.a(this.value, ((TextQuantityEvent) obj).value);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return R.a.l("TextQuantityEvent(value=", this.value, ")");
        }
    }
}
