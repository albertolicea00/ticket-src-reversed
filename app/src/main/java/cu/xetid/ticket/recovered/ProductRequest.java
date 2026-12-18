package cu.xetid.ticket.recovered;

import java.util.Objects;

/**
 * Recovered from obfuscated {@code Z4.b}; name from toString(). Parameters follow toString() order; the
 * R8-optimized constructor is {@code (String denomination, int id, int idRequest)}.
 */
public final class ProductRequest {
    private final int id;
    private final int idRequest;
    private final String denomination;

    public ProductRequest(int id, int idRequest, String denomination) {
        this.id = id;
        this.idRequest = idRequest;
        this.denomination = Objects.requireNonNull(denomination, "denomination");
    }

    public int getId() { return id; }
    public int getIdRequest() { return idRequest; }
    public String getDenomination() { return denomination; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductRequest)) return false;
        ProductRequest other = (ProductRequest) o;
        return id == other.id && idRequest == other.idRequest && denomination.equals(other.denomination);
    }

    @Override public int hashCode() { return (id * 31 + idRequest) * 31 + denomination.hashCode(); }

    @Override public String toString() {
        return "ProductRequest(id=" + id + ", idRequest=" + idRequest + ", denomination=" + denomination + ")";
    }
}
