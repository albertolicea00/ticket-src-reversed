package cu.xetid.ticket.feature.bookings.drive;

import A7.S;
import E4.b;
import E4.c;
import U4.a;
import V8.w;
import V8.x;
import X1.G;
import X1.J;
import X1.N;
import p004a3.h;
import p035d2.AbstractC1017x;
import p086i9.k;
import p138o6.e;
import p241z9.L;
import p241z9.O;
import p241z9.P;
import p241z9.V;
import p241z9.Y;
import p241z9.i0;

/* JADX INFO: loaded from: classes.dex */
public final class DriveVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f15718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f15719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f15720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f15721e;
    public final b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O f15722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O f15723h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f15724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P f15725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final P f15727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i0 f15728n;

    public DriveVM(G g7, c cVar, p029c6.c cVar2, a aVar, b bVar, b bVar2, b bVar3, h hVar) {
        k.f(g7, "savedStateHandle");
        k.f(cVar2, "getMeasures");
        k.f(aVar, "getProductRequests");
        this.f15718b = g7;
        this.f15719c = cVar;
        this.f15720d = bVar;
        this.f15721e = bVar2;
        this.f = bVar3;
        this.f15722g = AbstractC1017x.a(cVar2.a(), J.i(this));
        Integer num = (Integer) g7.b("booking_id_arg");
        this.f15723h = AbstractC1017x.a(aVar.invoke(Integer.valueOf(num != null ? num.intValue() : 0)), J.i(this));
        w wVar = w.f10723d;
        i0 i0VarC = V.c(wVar);
        this.i = i0VarC;
        i0 i0VarC2 = V.c(wVar);
        this.f15724j = i0VarC2;
        this.f15725k = V.t(new L(i0VarC, i0VarC2, new S(3, 1, null)), J.i(this), Y.a(2, 5000L), x.f10724d);
        i0 i0VarC3 = V.c(e.f21150a);
        this.f15726l = i0VarC3;
        this.f15727m = new P(i0VarC3);
        this.f15728n = V.c(null);
    }
}
