package cu.xetid.ticket.feature.home.flow_get_ticket.shared.ui.summary;

import V8.w;
import X1.J;
import X1.N;
import p077h7.f;
import p077h7.g;
import p086i9.k;
import p217x4.a;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class SummaryVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G4.a f15828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i0 f15829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f15830e;

    public SummaryVM(a aVar, G4.a aVar2, int i, String str, String str2) {
        k.f(str, "serviceId");
        this.f15827b = aVar;
        this.f15828c = aVar2;
        w wVar = w.f10723d;
        i0 i0VarC = V.c(new p085i7.a(wVar, null, null, null, null, wVar, null));
        this.f15829d = i0VarC;
        this.f15830e = new P(i0VarC);
        AbstractC1712z.u(J.i(this), null, null, new g(this, i, null), 3);
        if (str2 != null) {
            AbstractC1712z.u(J.i(this), null, null, new f(this, str2, str, null), 3);
        }
    }
}
