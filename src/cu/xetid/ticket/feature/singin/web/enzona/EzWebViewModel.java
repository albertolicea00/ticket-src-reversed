package cu.xetid.ticket.feature.singin.web.enzona;

import B4.b;
import B4.c;
import Q9.l;
import R4.a;
import U8.o;
import X1.J;
import X1.N;
import n8.m;
import p001a0.C0793e;
import p001a0.C0794e0;
import p001a0.Q;
import p144p5.i;
import p183t8.C1496d;
import p183t8.D;
import p183t8.e;
import p183t8.f;
import p183t8.g;
import p183t8.h;
import p183t8.j;
import p183t8.n;
import p183t8.q;
import p183t8.r;
import p183t8.v;
import p183t8.x;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class EzWebViewModel extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f16033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f16034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f16035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f16036e;
    public final C4.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4.a f16037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p092j6.a f16038h;
    public final p092j6.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f16039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P f16040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0794e0 f16041l;

    public EzWebViewModel(b bVar, c cVar, a aVar, a aVar2, C4.a aVar3, C4.a aVar4, p092j6.a aVar5, p092j6.a aVar6) {
        this.f16033b = bVar;
        this.f16034c = cVar;
        this.f16035d = aVar;
        this.f16036e = aVar2;
        this.f = aVar3;
        this.f16037g = aVar4;
        this.f16038h = aVar5;
        this.i = aVar6;
        i0 i0VarC = V.c(new j(e.f23329a, n.f23341a, p036d5.c.f16558d, null, null));
        this.f16039j = i0VarC;
        this.f16040k = new P(i0VarC);
        this.f16041l = C0793e.Q(new m(), Q.i);
        AbstractC1712z.u(J.i(this), null, null, new v(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object e(EzWebViewModel ezWebViewModel, p010a9.c cVar) {
        x xVar;
        p153q5.c cVar2;
        Object value;
        EzWebViewModel ezWebViewModel2;
        p153q5.c cVar3;
        Object value2;
        Integer num;
        Object value3;
        a aVar;
        i iVar;
        EzWebViewModel ezWebViewModel3 = ezWebViewModel;
        ezWebViewModel.getClass();
        if (cVar instanceof x) {
            xVar = (x) cVar;
            int i = xVar.f23358h;
            if ((i & Integer.MIN_VALUE) != 0) {
                xVar.f23358h = i - Integer.MIN_VALUE;
            } else {
                xVar = new x(ezWebViewModel3, cVar);
            }
        } else {
            xVar = new x(ezWebViewModel3, cVar);
        }
        Object objH0 = xVar.f;
        Z8.a aVar2 = Z8.a.f12861d;
        int i8 = xVar.f23358h;
        o oVar = o.f8422a;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2 && i8 != 3) {
                    if (i8 == 4) {
                        cVar3 = xVar.f23356e;
                        ezWebViewModel2 = xVar.f23355d;
                        l.O(objH0);
                        cVar2 = cVar3;
                        ezWebViewModel3 = ezWebViewModel2;
                        aVar = ezWebViewModel3.f16036e;
                        iVar = (i) ((p153q5.b) cVar2).f21555a;
                        xVar.f23355d = null;
                        xVar.f23356e = null;
                        xVar.f23358h = 5;
                        if (aVar.b(iVar, xVar) == aVar2) {
                            return aVar2;
                        }
                    } else if (i8 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                l.O(objH0);
            } else {
                ezWebViewModel3 = xVar.f23355d;
                l.O(objH0);
            }
            return oVar;
        }
        l.O(objH0);
        xVar.f23355d = ezWebViewModel3;
        xVar.f23358h = 1;
        objH0 = ezWebViewModel3.f16035d.f7084a.f23223a.h0(xVar);
        if (objH0 == aVar2) {
            return aVar2;
        }
        cVar2 = (p153q5.c) objH0;
        if (cVar2 instanceof p153q5.a) {
            p138o6.a aVarA = p138o6.b.a((p153q5.a) cVar2);
            p036d5.c cVar4 = ((j) ezWebViewModel3.f16039j.getValue()).f23335c;
            p036d5.c cVar5 = p036d5.c.f16558d;
            i0 i0Var = ezWebViewModel3.f16039j;
            if (cVar4 == cVar5 && (num = aVarA.f21144b) != null && num.intValue() == 417) {
                if (((j) i0Var.getValue()).f23336d == null) {
                    do {
                        value3 = i0Var.getValue();
                    } while (!i0Var.j(value3, j.a((j) value3, null, null, null, new Integer(2), null, 23)));
                }
                h hVar = h.f23332a;
                xVar.f23355d = null;
                xVar.f23358h = 2;
                if (ezWebViewModel3.f(hVar, xVar) == aVar2) {
                    return aVar2;
                }
            } else {
                do {
                    value2 = i0Var.getValue();
                } while (!i0Var.j(value2, j.a((j) value2, null, null, null, null, null, 23)));
                C1496d c1496d = new C1496d(aVarA.f21143a);
                xVar.f23355d = null;
                xVar.f23358h = 3;
                if (ezWebViewModel3.f(c1496d, xVar) == aVar2) {
                    return aVar2;
                }
            }
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            i0 i0Var2 = ezWebViewModel3.f16039j;
            do {
                value = i0Var2.getValue();
            } while (!i0Var2.j(value, j.a((j) value, null, null, null, null, null, 23)));
            int iOrdinal = ((j) ezWebViewModel3.f16039j.getValue()).f23335c.ordinal();
            if (iOrdinal == 0) {
                g gVar = new g(true);
                xVar.f23355d = ezWebViewModel3;
                xVar.f23356e = (p153q5.b) cVar2;
                xVar.f23358h = 4;
                if (ezWebViewModel3.f(gVar, xVar) == aVar2) {
                    return aVar2;
                }
                ezWebViewModel2 = ezWebViewModel3;
                cVar3 = cVar2;
                cVar2 = cVar3;
                ezWebViewModel3 = ezWebViewModel2;
            } else if (iOrdinal == 1) {
                ezWebViewModel3.g(p183t8.m.f23340a);
            } else if (iOrdinal == 2) {
                ezWebViewModel3.g(q.f23344a);
            }
            aVar = ezWebViewModel3.f16036e;
            iVar = (i) ((p153q5.b) cVar2).f21555a;
            xVar.f23355d = null;
            xVar.f23356e = null;
            xVar.f23358h = 5;
            if (aVar.b(iVar, xVar) == aVar2) {
                return aVar2;
            }
        }
        return oVar;
    }

    public final Object f(p183t8.i iVar, p010a9.c cVar) {
        i0 i0Var;
        Object value;
        Object objI;
        do {
            i0Var = this.f16039j;
            value = i0Var.getValue();
        } while (!i0Var.j(value, j.a((j) value, iVar, null, null, null, null, 30)));
        boolean z10 = iVar instanceof f;
        o oVar = o.f8422a;
        if (!z10) {
            return ((iVar instanceof g) && !((g) iVar).f23331a && (objI = AbstractC1712z.i(3000L, cVar)) == Z8.a.f12861d) ? objI : oVar;
        }
        Object objI2 = AbstractC1712z.i(3000L, cVar);
        return objI2 == Z8.a.f12861d ? objI2 : oVar;
    }

    public final void g(r rVar) {
        i0 i0Var;
        Object value;
        do {
            i0Var = this.f16039j;
            value = i0Var.getValue();
        } while (!i0Var.j(value, j.a((j) value, null, rVar, null, null, null, 29)));
    }

    public final m h() {
        return (m) this.f16041l.getValue();
    }

    public final void i(r rVar) {
        AbstractC1712z.u(J.i(this), null, null, new D(this, rVar, null), 3);
    }
}
