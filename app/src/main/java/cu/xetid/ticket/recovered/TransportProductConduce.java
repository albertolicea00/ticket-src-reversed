package cu.xetid.ticket.recovered;

import java.util.Objects;

/** Recovered from obfuscated {@code Y4.D}; name from toString(). Element type of TransportConduceData.products. */
public final class TransportProductConduce {
    private final String quantity;
    private final int idWorkRequestProduct;
    private final String product;
    private final String measurementUnit;

    public TransportProductConduce(String quantity, int idWorkRequestProduct, String product, String measurementUnit) {
        this.quantity = Objects.requireNonNull(quantity, "quantity");
        this.idWorkRequestProduct = idWorkRequestProduct;
        this.product = Objects.requireNonNull(product, "product");
        this.measurementUnit = Objects.requireNonNull(measurementUnit, "measurementUnit");
    }

    public String getQuantity() { return quantity; }
    public int getIdWorkRequestProduct() { return idWorkRequestProduct; }
    public String getProduct() { return product; }
    public String getMeasurementUnit() { return measurementUnit; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransportProductConduce)) return false;
        TransportProductConduce other = (TransportProductConduce) o;
        return quantity.equals(other.quantity) && idWorkRequestProduct == other.idWorkRequestProduct
                && product.equals(other.product) && measurementUnit.equals(other.measurementUnit);
    }

    @Override public int hashCode() {
        int result = quantity.hashCode();
        result = result * 31 + idWorkRequestProduct;
        result = result * 31 + product.hashCode();
        return result * 31 + measurementUnit.hashCode();
    }

    @Override public String toString() {
        return "TransportProductConduce(quantity=" + quantity + ", idWorkRequestProduct=" + idWorkRequestProduct
                + ", product=" + product + ", measurementUnit=" + measurementUnit + ")";
    }
}
