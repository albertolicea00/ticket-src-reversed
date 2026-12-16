package cu.xetid.ticket.feature.singin.web.cubagob;

import B2.e;
import Q9.l;
import R4.a;
import U8.o;
import X1.N;
import p138o6.b;
import p174s8.c;
import p174s8.g;
import p174s8.i;
import p174s8.j;
import p174s8.k;
import p174s8.m;
import p174s8.q;
import p174s8.t;
import p241z9.P;
import p241z9.V;
import p241z9.i0;

/* JADX INFO: loaded from: classes.dex */
public final class CubaGobWebViewModel extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A4.a f16027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A4.a f16028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4.a f16029e;
    public final C4.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4.a f16030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4.a f16031h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P f16032j;

    public CubaGobWebViewModel(a aVar, A4.a aVar2, A4.a aVar3, C4.a aVar4, C4.a aVar5, C4.a aVar6, C4.a aVar7) {
        this.f16026b = aVar;
        this.f16027c = aVar2;
        this.f16028d = aVar3;
        this.f16029e = aVar4;
        this.f = aVar5;
        this.f16030g = aVar6;
        this.f16031h = aVar7;
        i0 i0VarC = V.c(new p174s8.a(c.f22533a, i.f22538a));
        this.i = i0VarC;
        this.f16032j = new P(i0VarC);
    }

    public static final void e(CubaGobWebViewModel cubaGobWebViewModel, g gVar) {
        i0 i0Var;
        Object value;
        do {
            i0Var = cubaGobWebViewModel.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, p174s8.a.a((p174s8.a) value, gVar, null, 2)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(CubaGobWebViewModel cubaGobWebViewModel, p010a9.c cVar) {
        q qVar;
        i0 i0Var;
        Object value;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i = qVar.f22551g;
            if ((i & Integer.MIN_VALUE) != 0) {
                qVar.f22551g = i - Integer.MIN_VALUE;
            } else {
                qVar = new q(cubaGobWebViewModel, cVar);
            }
        } else {
            qVar = new q(cubaGobWebViewModel, cVar);
        }
        Object objH0 = qVar.f22550e;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = qVar.f22551g;
        o oVar = o.f8422a;
        if (i8 != 0) {
            if (i8 == 1) {
                cubaGobWebViewModel = qVar.f22549d;
                l.O(objH0);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.O(objH0);
            }
            return oVar;
        }
        l.O(objH0);
        qVar.f22549d = cubaGobWebViewModel;
        qVar.f22551g = 1;
        objH0 = cubaGobWebViewModel.f16026b.f7084a.f23223a.h0(qVar);
        if (objH0 == aVar) {
            return aVar;
        }
        p153q5.c cVar2 = (p153q5.c) objH0;
        if (cVar2 instanceof p153q5.a) {
            p153q5.a aVar2 = (p153q5.a) cVar2;
            Integer num = b.a(aVar2).f21144b;
            if (num != null && num.intValue() == 417) {
                cubaGobWebViewModel.h(j.f22539a);
            } else {
                p174s8.b bVar = new p174s8.b(b.a(aVar2).f21143a);
                qVar.f22549d = null;
                qVar.f22551g = 2;
                do {
                    i0Var = cubaGobWebViewModel.i;
                    value = i0Var.getValue();
                } while (!i0Var.j(value, p174s8.a.a((p174s8.a) value, bVar, null, 2)));
                if (oVar == aVar) {
                    return aVar;
                }
            }
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new e();
            }
            cubaGobWebViewModel.h(k.f22540a);
        }
        return oVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(CubaGobWebViewModel cubaGobWebViewModel, p028c5.b bVar, p010a9.c cVar) {
        t tVar;
        Object objC;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i = tVar.f22559h;
            if ((i & Integer.MIN_VALUE) != 0) {
                tVar.f22559h = i - Integer.MIN_VALUE;
            } else {
                tVar = new t(cubaGobWebViewModel, cVar);
            }
        } else {
            tVar = new t(cubaGobWebViewModel, cVar);
        }
        Object obj = tVar.f;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = tVar.f22559h;
        o oVar = o.f8422a;
        if (i8 != 0) {
            if (i8 == 1) {
                bVar = tVar.f22557e;
                cubaGobWebViewModel = tVar.f22556d;
                l.O(obj);
            } else if (i8 == 2) {
                cubaGobWebViewModel = tVar.f22556d;
                l.O(obj);
                C4.a aVar2 = cubaGobWebViewModel.f16031h;
                p112l5.b bVar2 = p112l5.b.f19929d;
                tVar.f22556d = null;
                tVar.f22559h = 3;
                objC = aVar2.f1327b.c(bVar2, tVar);
                if (objC != aVar) {
                    objC = oVar;
                }
                if (objC == aVar) {
                    return aVar;
                }
            } else {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.O(obj);
            }
            return oVar;
        }
        l.O(obj);
        String str = bVar.f15119a;
        tVar.f22556d = cubaGobWebViewModel;
        tVar.f22557e = bVar;
        tVar.f22559h = 1;
        if (cubaGobWebViewModel.f16029e.a(str, tVar) == aVar) {
            return aVar;
        }
        C4.a aVar3 = cubaGobWebViewModel.f;
        String str2 = bVar.f15120b;
        tVar.f22556d = cubaGobWebViewModel;
        tVar.f22557e = null;
        tVar.f22559h = 2;
        if (aVar3.a(str2, tVar) == aVar) {
            return aVar;
        }
        C4.a aVar4 = cubaGobWebViewModel.f16031h;
        p112l5.b bVar3 = p112l5.b.f19929d;
        tVar.f22556d = null;
        tVar.f22559h = 3;
        objC = aVar4.f1327b.c(bVar3, tVar);
        if (objC != aVar) {
            objC = oVar;
        }
        if (objC == aVar) {
            return aVar;
        }
        return oVar;
    }

    public final void h(m mVar) {
        i0 i0Var;
        Object value;
        do {
            i0Var = this.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, p174s8.a.a((p174s8.a) value, null, mVar, 1)));
    }
}
