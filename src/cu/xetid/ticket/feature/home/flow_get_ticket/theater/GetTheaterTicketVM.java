package cu.xetid.ticket.feature.home.flow_get_ticket.theater;

import F4.a;
import J4.c;
import V8.w;
import X1.J;
import X1.N;
import m7.b;
import p008a7.C0843a;
import p086i9.k;
import p093j7.K;
import p093j7.y;
import p114l7.i;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class GetTheaterTicketVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f15832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S4.a f15833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f15834e;
    public final p092j6.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p092j6.a f15835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R4.a f15836h;
    public final p217x4.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p092j6.a f15837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p217x4.a f15838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final P f15840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i0 f15841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i0 f15842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i0 f15843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i0 f15844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i0 f15845r;

    public GetTheaterTicketVM(a aVar, c cVar, S4.a aVar2, a aVar3, p092j6.a aVar4, p092j6.a aVar5, R4.a aVar6, p217x4.a aVar7, p092j6.a aVar8, p217x4.a aVar9) {
        this.f15831b = aVar;
        this.f15832c = cVar;
        this.f15833d = aVar2;
        this.f15834e = aVar3;
        this.f = aVar4;
        this.f15835g = aVar5;
        this.f15836h = aVar6;
        this.i = aVar7;
        this.f15837j = aVar8;
        this.f15838k = aVar9;
        i0 i0VarC = V.c(K.f19101a);
        this.f15839l = i0VarC;
        this.f15840m = new P(i0VarC);
        w wVar = w.f10723d;
        this.f15841n = V.c(new i(null, null, -1, -1, null, wVar, null, null, null, null, null, false, wVar, null, false, false, null, wVar));
        this.f15842o = V.c(new C0843a(null, null, null, null, false, null, false, false, null, false, 262143));
        this.f15843p = V.c(wVar);
        this.f15844q = V.c(Boolean.FALSE);
        this.f15845r = V.c(b.Sections);
        AbstractC1712z.u(J.i(this), null, null, new y(this, null), 3);
    }

    public final void e(b bVar) {
        i0 i0Var;
        Object value;
        k.f(bVar, "screenType");
        do {
            i0Var = this.f15845r;
            value = i0Var.getValue();
        } while (!i0Var.j(value, bVar));
    }
}
