package cu.xetid.ticket.feature.bookings.model;

import A.y;
import R.a;
import android.os.Parcel;
import android.os.Parcelable;
import p072h1.b;
import p086i9.f;
import p086i9.k;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class BookingQr implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BookingQr> CREATOR = new Creator();
    private final BeneficiaryDTO beneficiary;
    private final String currency;
    private final String date;
    private final int id;
    private final float price;
    private final int quantity;
    private final int serviceId;
    private final String turn;

    public static final class Creator implements Parcelable.Creator<BookingQr> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BookingQr createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new BookingQr(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readString(), BeneficiaryDTO.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BookingQr[] newArray(int i) {
            return new BookingQr[i];
        }
    }

    public BookingQr(int i, int i8, int i10, String str, String str2, float f, String str3, BeneficiaryDTO beneficiaryDTO) {
        k.f(str2, "date");
        k.f(beneficiaryDTO, "beneficiary");
        this.id = i;
        this.serviceId = i8;
        this.quantity = i10;
        this.turn = str;
        this.date = str2;
        this.price = f;
        this.currency = str3;
        this.beneficiary = beneficiaryDTO;
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.serviceId;
    }

    public final int component3() {
        return this.quantity;
    }

    public final String component4() {
        return this.turn;
    }

    public final String component5() {
        return this.date;
    }

    public final float component6() {
        return this.price;
    }

    public final String component7() {
        return this.currency;
    }

    public final BeneficiaryDTO component8() {
        return this.beneficiary;
    }

    public final BookingQr copy(int i, int i8, int i10, String str, String str2, float f, String str3, BeneficiaryDTO beneficiaryDTO) {
        k.f(str2, "date");
        k.f(beneficiaryDTO, "beneficiary");
        return new BookingQr(i, i8, i10, str, str2, f, str3, beneficiaryDTO);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookingQr)) {
            return false;
        }
        BookingQr bookingQr = (BookingQr) obj;
        return this.id == bookingQr.id && this.serviceId == bookingQr.serviceId && this.quantity == bookingQr.quantity && k.a(this.turn, bookingQr.turn) && k.a(this.date, bookingQr.date) && Float.compare(this.price, bookingQr.price) == 0 && k.a(this.currency, bookingQr.currency) && k.a(this.beneficiary, bookingQr.beneficiary);
    }

    public final BeneficiaryDTO getBeneficiary() {
        return this.beneficiary;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getId() {
        return this.id;
    }

    public final float getPrice() {
        return this.price;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public final String getTurn() {
        return this.turn;
    }

    public int hashCode() {
        int i = ((((this.id * 31) + this.serviceId) * 31) + this.quantity) * 31;
        String str = this.turn;
        int iZ = b.z(this.price, y.s(this.date, (i + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.currency;
        return this.beneficiary.hashCode() + ((iZ + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        int i = this.id;
        int i8 = this.serviceId;
        int i10 = this.quantity;
        String str = this.turn;
        String str2 = this.date;
        float f = this.price;
        String str3 = this.currency;
        BeneficiaryDTO beneficiaryDTO = this.beneficiary;
        StringBuilder sbC = d.c(i, i8, "BookingQr(id=", ", serviceId=", ", quantity=");
        a.s(i10, ", turn=", str, ", date=", sbC);
        sbC.append(str2);
        sbC.append(", price=");
        sbC.append(f);
        sbC.append(", currency=");
        sbC.append(str3);
        sbC.append(", beneficiary=");
        sbC.append(beneficiaryDTO);
        sbC.append(")");
        return sbC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeInt(this.id);
        parcel.writeInt(this.serviceId);
        parcel.writeInt(this.quantity);
        parcel.writeString(this.turn);
        parcel.writeString(this.date);
        parcel.writeFloat(this.price);
        parcel.writeString(this.currency);
        this.beneficiary.writeToParcel(parcel, i);
    }

    public /* synthetic */ BookingQr(int i, int i8, int i10, String str, String str2, float f, String str3, BeneficiaryDTO beneficiaryDTO, int i11, f fVar) {
        this(i, i8, i10, (i11 & 8) != 0 ? null : str, str2, (i11 & 32) != 0 ? 0.0f : f, (i11 & 64) != 0 ? null : str3, beneficiaryDTO);
    }
}
