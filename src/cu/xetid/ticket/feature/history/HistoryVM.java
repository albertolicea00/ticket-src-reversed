package cu.xetid.ticket.feature.history;

import K6.w;
import X1.J;
import X1.N;
import p029c6.c;
import p035d2.AbstractC1017x;
import p086i9.k;
import p217x4.a;
import p230y9.h;
import p241z9.C1808b;
import p241z9.O;
import p241z9.V;

/* JADX INFO: loaded from: classes.dex */
public final class HistoryVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f15741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1808b f15742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f15743e;
    public final O f;

    public HistoryVM(c cVar, a aVar, T4.c cVar2) {
        k.f(cVar, "getBookingHistory");
        this.f15740b = aVar;
        h hVarA = D0.c.a(0, 7, null);
        this.f15741c = hVarA;
        this.f15742d = V.s(hVarA);
        this.f15743e = cVar2.a();
        this.f = AbstractC1017x.a(cVar.a(), J.i(this));
    }
}
