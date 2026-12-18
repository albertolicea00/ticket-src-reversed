package cu.xetid.ticket.feature.bookings.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Kotlin data class; defaults: String fields = "", beneficiaries = emptyList(). */
public final class TransportDataAdditionalAdvanced implements Parcelable {
    public static final Parcelable.Creator<TransportDataAdditionalAdvanced> CREATOR =
            new Parcelable.Creator<TransportDataAdditionalAdvanced>() {
        @Override public TransportDataAdditionalAdvanced createFromParcel(Parcel in) {
            String packaging = in.readString();
            String peso = in.readString();
            String largo = in.readString();
            String broad = in.readString();
            String tallness = in.readString();
            int size = in.readInt();
            List<TransportDataAdditionalBeneficiary> beneficiaries = new ArrayList<>(size);
            for (int i = 0; i != size; i++) {
                beneficiaries.add(TransportDataAdditionalBeneficiary.CREATOR.createFromParcel(in));
            }
            return new TransportDataAdditionalAdvanced(packaging, peso, largo, broad, tallness, beneficiaries);
        }
        @Override public TransportDataAdditionalAdvanced[] newArray(int size) {
            return new TransportDataAdditionalAdvanced[size];
        }
    };

    @SerializedName("embalaje")
    private final String packaging;
    @SerializedName("peso")
    private final String peso;
    @SerializedName("largo")
    private final String largo;
    @SerializedName("ancho")
    private final String broad;
    @SerializedName("altura")
    private final String tallness;
    @SerializedName("beneficiarios")
    private final List<TransportDataAdditionalBeneficiary> beneficiaries;

    public TransportDataAdditionalAdvanced() {
        this("", "", "", "", "", Collections.<TransportDataAdditionalBeneficiary>emptyList());
    }

    public TransportDataAdditionalAdvanced(String packaging, String peso, String largo, String broad, String tallness,
                                           List<TransportDataAdditionalBeneficiary> beneficiaries) {
        this.packaging = packaging;
        this.peso = peso;
        this.largo = largo;
        this.broad = broad;
        this.tallness = tallness;
        this.beneficiaries = Objects.requireNonNull(beneficiaries, "beneficiaries");
    }

    public String getPackaging() { return packaging; }
    public String getPeso() { return peso; }
    public String getLargo() { return largo; }
    public String getBroad() { return broad; }
    public String getTallness() { return tallness; }
    public List<TransportDataAdditionalBeneficiary> getBeneficiaries() { return beneficiaries; }

    public TransportDataAdditionalAdvanced copy(String packaging, String peso, String largo, String broad,
                                                String tallness, List<TransportDataAdditionalBeneficiary> beneficiaries) {
        return new TransportDataAdditionalAdvanced(packaging, peso, largo, broad, tallness, beneficiaries);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransportDataAdditionalAdvanced)) return false;
        TransportDataAdditionalAdvanced other = (TransportDataAdditionalAdvanced) o;
        return Objects.equals(packaging, other.packaging) && Objects.equals(peso, other.peso)
                && Objects.equals(largo, other.largo) && Objects.equals(broad, other.broad)
                && Objects.equals(tallness, other.tallness) && beneficiaries.equals(other.beneficiaries);
    }

    @Override public int hashCode() {
        int result = Objects.hashCode(packaging);
        result = result * 31 + Objects.hashCode(peso);
        result = result * 31 + Objects.hashCode(largo);
        result = result * 31 + Objects.hashCode(broad);
        result = result * 31 + Objects.hashCode(tallness);
        return result * 31 + beneficiaries.hashCode();
    }

    @Override public String toString() {
        return "TransportDataAdditionalAdvanced(packaging=" + packaging + ", peso=" + peso + ", largo=" + largo
                + ", broad=" + broad + ", tallness=" + tallness + ", beneficiaries=" + beneficiaries + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(packaging);
        dest.writeString(peso);
        dest.writeString(largo);
        dest.writeString(broad);
        dest.writeString(tallness);
        dest.writeInt(beneficiaries.size());
        for (TransportDataAdditionalBeneficiary beneficiary : beneficiaries) beneficiary.writeToParcel(dest, flags);
    }
}
