package cu.xetid.ticket.feature.home.review;

import U4.a;
import X1.G;
import X1.J;
import X1.N;
import p035d2.AbstractC1017x;
import p046e5.g;
import p086i9.k;
import p241z9.O;

/* JADX INFO: loaded from: classes.dex */
public final class EstablishmentReviewVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f15878b;

    public EstablishmentReviewVM(a aVar, G g7) {
        k.f(aVar, "getEstablishmentReviews");
        k.f(g7, "savedStateHandle");
        Integer num = (Integer) g7.b("service_id");
        this.f15878b = AbstractC1017x.a(aVar.invoke(new g(num != null ? num.intValue() : 0)), J.i(this));
    }
}
