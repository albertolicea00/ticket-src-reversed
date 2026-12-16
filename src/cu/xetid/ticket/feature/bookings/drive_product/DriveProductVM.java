package cu.xetid.ticket.feature.bookings.drive_product;

import E4.b;
import U4.a;
import X1.G;
import X1.J;
import X1.N;
import cu.xetid.ticket.feature.bookings.model.CreateProductUi;
import p035d2.AbstractC1017x;
import p086i9.k;
import p138o6.e;
import p241z9.O;
import p241z9.P;
import p241z9.V;
import p241z9.i0;

/* JADX INFO: loaded from: classes.dex */
public final class DriveProductVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f15729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O f15730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i0 f15731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f15732e;
    public final i0 f;

    public DriveProductVM(b bVar, a aVar, G g7) {
        k.f(aVar, "getProductRequests");
        k.f(g7, "savedStateHandle");
        this.f15729b = bVar;
        Integer num = (Integer) g7.b("booking_id_arg");
        this.f15730c = AbstractC1017x.a(aVar.invoke(Integer.valueOf(num != null ? num.intValue() : 0)), J.i(this));
        i0 i0VarC = V.c(e.f21150a);
        this.f15731d = i0VarC;
        this.f15732e = new P(i0VarC);
        Integer num2 = (Integer) g7.b("booking_id_arg");
        this.f = V.c(new CreateProductUi(false, null, num2 != null ? num2.intValue() : 0, 3, null));
    }
}
