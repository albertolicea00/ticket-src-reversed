package cu.xetid.ticket.feature.profile;

import A7.M;
import A9.o;
import B2.e;
import H4.c;
import H4.d;
import K6.w;
import Q7.A;
import Q7.D;
import Q7.t;
import Q7.u;
import Q7.v;
import Q7.z;
import Q9.l;
import R4.a;
import V7.f;
import V7.p;
import X1.J;
import X1.N;
import p035d2.N0;
import p086i9.k;
import p144p5.i;
import p153q5.b;
import p241z9.InterfaceC1812f;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f15913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f15914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f15915e;
    public final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f15916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f15917h;
    public final L4.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final L4.a f15918j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p092j6.a f15919k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final L4.a f15920l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final L4.a f15921m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final L4.a f15922n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final InterfaceC1812f f15923o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i f15924p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i0 f15925q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final w f15926r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i0 f15927s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final InterfaceC1812f f15928t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final o f15929u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final i0 f15930v;

    public ProfileVM(a aVar, a aVar2, a aVar3, c cVar, d dVar, a aVar4, a aVar5, a aVar6, L4.a aVar7, L4.a aVar8, p092j6.a aVar9, L4.a aVar10, L4.a aVar11, L4.a aVar12, L4.a aVar13) {
        this.f15912b = aVar2;
        this.f15913c = aVar3;
        this.f15914d = cVar;
        this.f15915e = dVar;
        this.f = aVar4;
        this.f15916g = aVar5;
        this.f15917h = aVar6;
        this.i = aVar7;
        this.f15918j = aVar8;
        this.f15919k = aVar9;
        this.f15920l = aVar10;
        this.f15921m = aVar11;
        this.f15922n = aVar12;
        this.f15923o = V.k(new N0(aVar.a(), new D(2, null), 3));
        i0 i0VarC = V.c(new V7.o(null, null, null, null, null, null, null, null, null, null, null, null, 16383));
        this.f15925q = i0VarC;
        p161r4.D d4 = (p161r4.D) aVar13.f5101a.f23217b;
        this.f15926r = new w(d4.a(d4.f21735a).getData(), 18);
        this.f15927s = V.c(p.f10685b);
        this.f15928t = V.k(dVar.f2914c.b());
        this.f15929u = V.u(V.k(new t(new P(i0VarC), this, 1)), new M(2, null, this));
        this.f15930v = V.c(new f("", null, V8.w.f10723d, null, T7.a.P(), false));
        AbstractC1712z.u(J.i(this), null, null, new Q7.p(this, null), 3);
        AbstractC1712z.u(J.i(this), null, null, new u(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(ProfileVM profileVM, p010a9.c cVar) {
        z zVar;
        p153q5.c cVar2;
        b bVar;
        i0 i0Var;
        Object value;
        String str;
        profileVM.getClass();
        if (cVar instanceof z) {
            zVar = (z) cVar;
            int i = zVar.f6956g;
            if ((i & Integer.MIN_VALUE) != 0) {
                zVar.f6956g = i - Integer.MIN_VALUE;
            } else {
                zVar = new z(profileVM, cVar);
            }
        } else {
            zVar = new z(profileVM, cVar);
        }
        Object objH0 = zVar.f6955e;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = zVar.f6956g;
        if (i8 != 0) {
            if (i8 == 1) {
                profileVM = zVar.f6954d;
                l.O(objH0);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                profileVM = zVar.f6954d;
                l.O(objH0);
            }
            cVar2 = (p153q5.c) objH0;
            if (!(cVar2 instanceof p153q5.a)) {
                if (cVar2 instanceof b) {
                    throw new e();
                }
                bVar = (b) cVar2;
                if (((i) bVar.f21555a).f21325e != null) {
                    i0Var = profileVM.f15925q;
                    do {
                        value = i0Var.getValue();
                        str = ((i) bVar.f21555a).f21325e;
                        k.c(str);
                    } while (!i0Var.j(value, V7.o.a((V7.o) value, str, null, null, null, null, null, null, 16367)));
                }
            }
            return U8.o.f8422a;
        }
        l.O(objH0);
        zVar.f6954d = profileVM;
        zVar.f6956g = 1;
        if (AbstractC1712z.i(3000L, zVar) == aVar) {
            return aVar;
        }
        a aVar2 = profileVM.f15916g;
        zVar.f6954d = profileVM;
        zVar.f6956g = 2;
        objH0 = aVar2.f7084a.f23223a.h0(zVar);
        if (objH0 == aVar) {
            return aVar;
        }
        cVar2 = (p153q5.c) objH0;
        if (!(cVar2 instanceof p153q5.a)) {
            if (cVar2 instanceof b) {
                throw new e();
            }
            bVar = (b) cVar2;
            if (((i) bVar.f21555a).f21325e != null) {
                i0Var = profileVM.f15925q;
                do {
                    value = i0Var.getValue();
                    str = ((i) bVar.f21555a).f21325e;
                    k.c(str);
                } while (!i0Var.j(value, V7.o.a((V7.o) value, str, null, null, null, null, null, null, 16367)));
            }
        }
        return U8.o.f8422a;
    }

    public final i f() {
        V7.o oVar = (V7.o) this.f15925q.getValue();
        i iVar = new i(oVar.f10672a, oVar.f10673b, oVar.f10674c, oVar.f10675d, oVar.f10676e, oVar.f, oVar.f10677g, oVar.f10678h, oVar.i, oVar.f10679j, oVar.f10680k, null, 0, null, 14336);
        i iVar2 = this.f15924p;
        if (iVar2 == null) {
            k.j("_profileSnapshot");
            throw null;
        }
        return i.a(iVar, null, iVar2.f21330l, iVar2.f21331m, iVar2.f21332n, 2047);
    }

    public final void g(V7.e eVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        i0 i0Var;
        Object value5;
        k.f(eVar, "event");
        boolean zEquals = eVar.equals(V7.d.f10656a);
        i0 i0Var2 = this.f15930v;
        if (zEquals) {
            if (((f) i0Var2.getValue()).f10660c.isEmpty()) {
                AbstractC1712z.u(J.i(this), null, null, new A(this, null), 3);
                return;
            }
            do {
                i0Var = this.f15927s;
                value5 = i0Var.getValue();
            } while (!i0Var.j(value5, p.f10684a));
            return;
        }
        if (eVar instanceof V7.b) {
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, f.a((f) value4, ((V7.b) eVar).f10654a, null, null, null, 0L, false, 60)));
            return;
        }
        if (eVar instanceof V7.c) {
            do {
                value3 = i0Var2.getValue();
            } while (!i0Var2.j(value3, f.a((f) value3, null, null, null, ((V7.c) eVar).f10655a, 0L, false, 55)));
            return;
        }
        if (!eVar.equals(V7.d.f10657b)) {
            if (!(eVar instanceof V7.a)) {
                throw new e();
            }
            V7.a aVar = (V7.a) eVar;
            T7.a.D(aVar.f10652a);
            do {
                value = i0Var2.getValue();
            } while (!i0Var2.j(value, f.a((f) value, null, null, null, null, aVar.f10652a, aVar.f10653b, 15)));
            return;
        }
        String str = ((f) i0Var2.getValue()).f10658a;
        this.f15919k.getClass();
        p084i6.b bVarE = p092j6.a.e(str);
        do {
            value2 = i0Var2.getValue();
        } while (!i0Var2.j(value2, f.a((f) value2, null, bVarE.f18003b, null, null, 0L, false, 61)));
        if (bVarE.f18002a) {
            AbstractC1712z.u(J.i(this), null, null, new v(this, null), 3);
        }
    }
}
