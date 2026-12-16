package cu.xetid.ticket.feature.home.review;

import U4.a;
import X1.G;
import X1.J;
import X1.N;
import p035d2.AbstractC1017x;
import p086i9.k;
import p162r5.d;
import p241z9.O;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceReviewVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f15879b;

    public ServiceReviewVM(a aVar, G g7) {
        k.f(aVar, "getServiceReviews");
        k.f(g7, "savedStateHandle");
        Integer num = (Integer) g7.b("service_id");
        this.f15879b = AbstractC1017x.a(aVar.invoke(new d(num != null ? num.intValue() : 0)), J.i(this));
    }
}
