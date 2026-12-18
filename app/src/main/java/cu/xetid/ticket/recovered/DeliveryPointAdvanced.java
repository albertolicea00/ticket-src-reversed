package cu.xetid.ticket.recovered;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Recovered from obfuscated {@code Y4.j}; name from toString(). The beneficiaries field is typed
 * {@code ArrayList} in the APK; element type from TransportDataAdditionalKt.asUi, which casts each item to
 * {@code Y4.h}.
 */
public final class DeliveryPointAdvanced {
    private final String packaging;
    private final String peso;
    private final String largo;
    private final String width;
    private final String height;
    private final ArrayList<DeliveryAssociatedBeneficiary> beneficiaries;

    public DeliveryPointAdvanced(String packaging, String peso, String largo, String width, String height,
                                 ArrayList<DeliveryAssociatedBeneficiary> beneficiaries) {
        this.packaging = packaging;
        this.peso = peso;
        this.largo = largo;
        this.width = width;
        this.height = height;
        this.beneficiaries = beneficiaries;
    }

    public String getPackaging() { return packaging; }
    public String getPeso() { return peso; }
    public String getLargo() { return largo; }
    public String getWidth() { return width; }
    public String getHeight() { return height; }
    public ArrayList<DeliveryAssociatedBeneficiary> getBeneficiaries() { return beneficiaries; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DeliveryPointAdvanced)) return false;
        DeliveryPointAdvanced other = (DeliveryPointAdvanced) o;
        return Objects.equals(packaging, other.packaging) && Objects.equals(peso, other.peso)
                && Objects.equals(largo, other.largo) && Objects.equals(width, other.width)
                && Objects.equals(height, other.height) && beneficiaries.equals(other.beneficiaries);
    }

    @Override public int hashCode() {
        int result = Objects.hashCode(packaging);
        result = result * 31 + Objects.hashCode(peso);
        result = result * 31 + Objects.hashCode(largo);
        result = result * 31 + Objects.hashCode(width);
        result = result * 31 + Objects.hashCode(height);
        return result * 31 + beneficiaries.hashCode();
    }

    @Override public String toString() {
        return "DeliveryPointAdvanced(packaging=" + packaging + ", peso=" + peso + ", largo=" + largo + ", width="
                + width + ", height=" + height + ", beneficiaries=" + beneficiaries + ")";
    }
}
