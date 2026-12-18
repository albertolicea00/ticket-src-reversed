package cu.xetid.ticket.feature.bookings.model.drive;

import cu.xetid.ticket.feature.bookings.model.ProductWrapperModel;
import cu.xetid.ticket.recovered.Measure;
import cu.xetid.ticket.recovered.ProductRequest;
import java.util.Objects;

/** Kotlin sealed interface; AddProductEvent and HideSheet are data objects (constant hashCode values from the APK). */
public interface CreateDriveEvent {

    final class AddProductEvent implements CreateDriveEvent {
        public static final AddProductEvent INSTANCE = new AddProductEvent();

        private AddProductEvent() { }

        @Override public boolean equals(Object o) { return this == o || o instanceof AddProductEvent; }
        @Override public int hashCode() { return -334461803; }
        @Override public String toString() { return "AddProductEvent"; }
    }

    final class DeleteProductEvent implements CreateDriveEvent {
        private final ProductWrapperModel driveProduct;

        public DeleteProductEvent(ProductWrapperModel driveProduct) {
            this.driveProduct = Objects.requireNonNull(driveProduct, "driveProduct");
        }

        public ProductWrapperModel getDriveProduct() { return driveProduct; }

        public DeleteProductEvent copy(ProductWrapperModel driveProduct) { return new DeleteProductEvent(driveProduct); }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            return o instanceof DeleteProductEvent && driveProduct.equals(((DeleteProductEvent) o).driveProduct);
        }

        @Override public int hashCode() { return driveProduct.hashCode(); }

        @Override public String toString() { return "DeleteProductEvent(driveProduct=" + driveProduct + ")"; }
    }

    final class HideSheet implements CreateDriveEvent {
        public static final HideSheet INSTANCE = new HideSheet();

        private HideSheet() { }

        @Override public boolean equals(Object o) { return this == o || o instanceof HideSheet; }
        @Override public int hashCode() { return -722339226; }
        @Override public String toString() { return "HideSheet"; }
    }

    final class PickUpPoint implements CreateDriveEvent {
        private final PickUpPointUi pickUpPoint;

        public PickUpPoint(PickUpPointUi pickUpPoint) {
            this.pickUpPoint = Objects.requireNonNull(pickUpPoint, "pickUpPoint");
        }

        public PickUpPointUi getPickUpPoint() { return pickUpPoint; }

        public PickUpPoint copy(PickUpPointUi pickUpPoint) { return new PickUpPoint(pickUpPoint); }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            return o instanceof PickUpPoint && pickUpPoint.equals(((PickUpPoint) o).pickUpPoint);
        }

        @Override public int hashCode() { return pickUpPoint.hashCode(); }

        @Override public String toString() { return "PickUpPoint(pickUpPoint=" + pickUpPoint + ")"; }
    }

    final class SelectMeasureEvent implements CreateDriveEvent {
        private final Measure measure;

        public SelectMeasureEvent(Measure measure) { this.measure = Objects.requireNonNull(measure, "measure"); }

        public Measure getMeasure() { return measure; }

        public SelectMeasureEvent copy(Measure measure) { return new SelectMeasureEvent(measure); }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            return o instanceof SelectMeasureEvent && measure.equals(((SelectMeasureEvent) o).measure);
        }

        @Override public int hashCode() { return measure.hashCode(); }

        @Override public String toString() { return "SelectMeasureEvent(measure=" + measure + ")"; }
    }

    final class SelectProductEvent implements CreateDriveEvent {
        private final ProductRequest value;

        public SelectProductEvent(ProductRequest value) { this.value = Objects.requireNonNull(value, "value"); }

        public ProductRequest getValue() { return value; }

        public SelectProductEvent copy(ProductRequest value) { return new SelectProductEvent(value); }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            return o instanceof SelectProductEvent && value.equals(((SelectProductEvent) o).value);
        }

        @Override public int hashCode() { return value.hashCode(); }

        @Override public String toString() { return "SelectProductEvent(value=" + value + ")"; }
    }

    final class TextQuantityEvent implements CreateDriveEvent {
        private final String value;

        public TextQuantityEvent(String value) { this.value = Objects.requireNonNull(value, "value"); }

        public String getValue() { return value; }

        public TextQuantityEvent copy(String value) { return new TextQuantityEvent(value); }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            return o instanceof TextQuantityEvent && value.equals(((TextQuantityEvent) o).value);
        }

        @Override public int hashCode() { return value.hashCode(); }

        @Override public String toString() { return "TextQuantityEvent(value=" + value + ")"; }
    }
}
