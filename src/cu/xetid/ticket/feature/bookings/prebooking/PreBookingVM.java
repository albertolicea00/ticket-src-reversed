package cu.xetid.ticket.feature.bookings.prebooking;

import I4.e;
import J4.b;
import X1.J;
import X1.N;
import p029c6.c;
import p035d2.AbstractC1017x;
import p086i9.k;
import p230y9.h;
import p241z9.C1808b;
import p241z9.O;
import p241z9.V;

/* JADX INFO: loaded from: classes.dex */
public final class PreBookingVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f15733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f15734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f15735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f15736e;
    public final C1808b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O f15737g;

    public PreBookingVM(b bVar, c cVar, e eVar, e eVar2) {
        k.f(cVar, "getPreBookingsPaginatedUC");
        this.f15733b = bVar;
        this.f15734c = eVar;
        this.f15735d = eVar2;
        h hVarA = D0.c.a(0, 7, null);
        this.f15736e = hVarA;
        this.f = V.s(hVarA);
        this.f15737g = AbstractC1017x.a(cVar.a(), J.i(this));
    }
}
