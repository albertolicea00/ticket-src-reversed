package cu.xetid.ticket.feature.home.flow_get_ticket.warehouse_hotel;

import J4.c;
import L0.C0275q;
import Q9.l;
import V8.w;
import W8.b;
import X1.J;
import X1.N;
import java.util.Collection;
import java.util.ListIterator;
import p008a7.C0843a;
import p008a7.x;
import p019b7.f;
import p035d2.C0998n;
import p086i9.k;
import p164r7.C;
import p217x4.a;
import p241z9.P;
import p241z9.V;
import p241z9.Y;
import p241z9.f0;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class GetWarehouseOrHotelTicketVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S4.a f15863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f15864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E4.c f15865e;
    public final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p092j6.a f15866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p092j6.a f15867h;
    public final c i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p092j6.a f15868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R4.a f15869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15870l = V.c(f.f14851a);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f15871m = V.c(new Z6.a());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i0 f15872n = V.c(new C0843a(null, null, null, null, false, null, false, false, null, false, 262143));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i0 f15873o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i0 f15874p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final P f15875q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i0 f15876r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i0 f15877s;

    public GetWarehouseOrHotelTicketVM(a aVar, S4.a aVar2, c cVar, E4.c cVar2, a aVar3, p092j6.a aVar4, p092j6.a aVar5, c cVar3, p092j6.a aVar6, R4.a aVar7) {
        this.f15862b = aVar;
        this.f15863c = aVar2;
        this.f15864d = cVar;
        this.f15865e = cVar2;
        this.f = aVar3;
        this.f15866g = aVar4;
        this.f15867h = aVar5;
        this.i = cVar3;
        this.f15868j = aVar6;
        this.f15869k = aVar7;
        w wVar = w.f10723d;
        this.f15873o = V.c(wVar);
        i0 i0VarC = V.c(wVar);
        this.f15874p = i0VarC;
        C0998n c0998n = new C0998n(i0VarC, 1);
        p014b2.a aVarI = J.i(this);
        f0 f0VarA = Y.a(2, 5000L);
        Boolean bool = Boolean.FALSE;
        this.f15875q = V.t(c0998n, aVarI, f0VarA, bool);
        this.f15876r = V.c(bool);
        this.f15877s = V.c(p193u7.c.Provider);
        AbstractC1712z.u(J.i(this), null, null, new C(this, null), 3);
    }

    public final void e(p008a7.w wVar) {
        Object value;
        k.f(wVar, "event");
        b bVarK = p105k9.a.K();
        i0 i0Var = this.f15873o;
        bVarK.addAll((Collection) i0Var.getValue());
        int i = 0;
        ListIterator listIterator = bVarK.listIterator(0);
        while (true) {
            C0275q c0275q = (C0275q) listIterator;
            if (!c0275q.hasNext()) {
                i = -1;
                break;
            } else if (k.a(((x) c0275q.next()).f13583b, wVar.f13580a)) {
                break;
            } else {
                i++;
            }
        }
        try {
        } catch (Throwable th) {
            l.z(th);
        }
        b bVarG = p105k9.a.G(bVarK);
        do {
            value = i0Var.getValue();
        } while (!i0Var.j(value, bVarG));
    }
}
