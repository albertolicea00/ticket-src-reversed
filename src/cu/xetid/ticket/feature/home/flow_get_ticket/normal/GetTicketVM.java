package cu.xetid.ticket.feature.home.flow_get_ticket.normal;

import H4.b;
import J4.c;
import L0.C0275q;
import Q9.l;
import T6.a0;
import V4.a;
import V6.g;
import V8.w;
import X1.J;
import X1.N;
import java.util.Collection;
import java.util.ListIterator;
import p008a7.C0843a;
import p008a7.x;
import p019b7.f;
import p086i9.k;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class GetTicketVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p217x4.a f15789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S4.a f15790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f15791e;
    public final E4.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p217x4.a f15792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p092j6.a f15793h;
    public final p092j6.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f15794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p092j6.a f15795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final R4.a f15796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f15797m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i0 f15798n = V.c(f.f14851a);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i0 f15799o = V.c(new Z6.a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i0 f15800p = V.c(new C0843a(null, null, null, null, false, null, false, false, null, false, 262143));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i0 f15801q = V.c(w.f10723d);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i0 f15802r = V.c(W6.a.Provider);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i0 f15803s = V.c(new g("", null));

    public GetTicketVM(a aVar, p217x4.a aVar2, S4.a aVar3, c cVar, E4.c cVar2, p217x4.a aVar4, p092j6.a aVar5, p092j6.a aVar6, c cVar3, p092j6.a aVar7, R4.a aVar8, b bVar) {
        this.f15788b = aVar;
        this.f15789c = aVar2;
        this.f15790d = aVar3;
        this.f15791e = cVar;
        this.f = cVar2;
        this.f15792g = aVar4;
        this.f15793h = aVar5;
        this.i = aVar6;
        this.f15794j = cVar3;
        this.f15795k = aVar7;
        this.f15796l = aVar8;
        this.f15797m = bVar;
        AbstractC1712z.u(J.i(this), null, null, new a0(this, null), 3);
    }

    public final void e(p008a7.w wVar) {
        Object value;
        k.f(wVar, "event");
        W8.b bVarK = p105k9.a.K();
        i0 i0Var = this.f15801q;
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
        W8.b bVarG = p105k9.a.G(bVarK);
        do {
            value = i0Var.getValue();
        } while (!i0Var.j(value, bVarG));
    }

    public final void f(W6.a aVar) {
        i0 i0Var;
        Object value;
        k.f(aVar, "screenType");
        do {
            i0Var = this.f15802r;
            value = i0Var.getValue();
        } while (!i0Var.j(value, aVar));
    }
}
