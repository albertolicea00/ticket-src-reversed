package cu.xetid.ticket.feature.bookings.model;

import Y4.C0724b;
import p086i9.k;
import p181t5.a;

/* JADX INFO: loaded from: classes.dex */
public final class MappersKt {
    public static final BookingQr toBookingQr(C0724b c0724b) {
        k.f(c0724b, "<this>");
        return new BookingQr(c0724b.f11826a, c0724b.f11828c, c0724b.f11830e, c0724b.f11831g, c0724b.f11832h, c0724b.f11836m, c0724b.f11837n, toDTO(c0724b.f11839p));
    }

    public static final BeneficiaryDTO toDTO(a aVar) {
        k.f(aVar, "<this>");
        return new BeneficiaryDTO(aVar.f23231a, aVar.f23232b, aVar.f23233c, aVar.f23234d, aVar.f23235e, aVar.f, aVar.f23236g);
    }
}
