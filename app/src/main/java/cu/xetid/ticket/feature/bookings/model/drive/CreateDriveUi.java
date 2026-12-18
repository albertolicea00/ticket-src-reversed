package cu.xetid.ticket.feature.bookings.model.drive;

import cu.xetid.ticket.feature.bookings.model.ProductWrapperModel;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Kotlin data class; defaults: currentProduct = ProductWrapperModel(), products = emptyList(). */
public final class CreateDriveUi {
    private final PickUpPointUi selectedDelivery;
    private final ProductWrapperModel currentProduct;
    private final List<ProductWrapperModel> products;

    public CreateDriveUi(PickUpPointUi selectedDelivery) {
        this(selectedDelivery, new ProductWrapperModel(), Collections.<ProductWrapperModel>emptyList());
    }

    public CreateDriveUi(PickUpPointUi selectedDelivery, ProductWrapperModel currentProduct,
                         List<ProductWrapperModel> products) {
        this.selectedDelivery = Objects.requireNonNull(selectedDelivery, "selectedDelivery");
        this.currentProduct = Objects.requireNonNull(currentProduct, "currentProduct");
        this.products = Objects.requireNonNull(products, "products");
    }

    public PickUpPointUi getSelectedDelivery() { return selectedDelivery; }
    public ProductWrapperModel getCurrentProduct() { return currentProduct; }
    public List<ProductWrapperModel> getProducts() { return products; }

    public CreateDriveUi copy(PickUpPointUi selectedDelivery, ProductWrapperModel currentProduct,
                              List<ProductWrapperModel> products) {
        return new CreateDriveUi(selectedDelivery, currentProduct, products);
    }

    public boolean validateData() { return !products.isEmpty(); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CreateDriveUi)) return false;
        CreateDriveUi other = (CreateDriveUi) o;
        return selectedDelivery.equals(other.selectedDelivery) && currentProduct.equals(other.currentProduct)
                && products.equals(other.products);
    }

    @Override public int hashCode() {
        return (selectedDelivery.hashCode() * 31 + currentProduct.hashCode()) * 31 + products.hashCode();
    }

    @Override public String toString() {
        return "CreateDriveUi(selectedDelivery=" + selectedDelivery + ", currentProduct=" + currentProduct
                + ", products=" + products + ")";
    }
}
