package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.recovered.Measure;
import cu.xetid.ticket.recovered.ProductRequest;
import java.util.Objects;

/** Kotlin data class; defaults: product = null, measure = null, textQuantity = "". */
public final class ProductWrapperModel {
    private final ProductRequest product;
    private final Measure measure;
    private final String textQuantity;

    public ProductWrapperModel() { this(null, null, ""); }

    public ProductWrapperModel(ProductRequest product, Measure measure, String textQuantity) {
        this.product = product;
        this.measure = measure;
        this.textQuantity = Objects.requireNonNull(textQuantity, "textQuantity");
    }

    public ProductRequest getProduct() { return product; }
    public Measure getMeasure() { return measure; }
    public String getTextQuantity() { return textQuantity; }

    public ProductWrapperModel copy(ProductRequest product, Measure measure, String textQuantity) {
        return new ProductWrapperModel(product, measure, textQuantity);
    }

    /** True when product and measure are set and textQuantity parses as a base-10 Int (Kotlin toIntOrNull). */
    public boolean validateFields() {
        return product != null && measure != null && toIntOrNull(textQuantity) != null;
    }

    private static Integer toIntOrNull(String value) {
        try {
            return Integer.parseInt(value, 10);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductWrapperModel)) return false;
        ProductWrapperModel other = (ProductWrapperModel) o;
        return Objects.equals(product, other.product) && Objects.equals(measure, other.measure)
                && textQuantity.equals(other.textQuantity);
    }

    @Override public int hashCode() {
        return (Objects.hashCode(product) * 31 + Objects.hashCode(measure)) * 31 + textQuantity.hashCode();
    }

    @Override public String toString() {
        return "ProductWrapperModel(product=" + product + ", measure=" + measure + ", textQuantity=" + textQuantity + ")";
    }
}
