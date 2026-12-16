package cu.xetid.ticket.feature.profile.professional_profile.professionalaboutme;

import Q9.l;
import U8.o;
import V8.w;
import X1.J;
import X1.N;
import p004a3.h;
import p009a8.C0855j;
import p009a8.C0861p;
import p010a9.c;
import p031c8.q;
import p092j6.a;
import p138o6.b;
import p138o6.d;
import p138o6.e;
import p138o6.f;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class ProfessionalAboutMeVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L4.a f15952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L4.a f15953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final L4.a f15954e;
    public final L4.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final L4.a f15955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L4.a f15956h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P f15957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f15958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15959l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f15960m;

    public ProfessionalAboutMeVM(L4.a aVar, L4.a aVar2, L4.a aVar3, L4.a aVar4, L4.a aVar5, L4.a aVar6, h hVar, a aVar7) {
        this.f15951b = aVar7;
        this.f15952c = aVar;
        this.f15953d = aVar2;
        this.f15954e = aVar3;
        this.f = aVar4;
        this.f15955g = aVar5;
        this.f15956h = aVar6;
        i0 i0VarC = V.c(e.f21150a);
        this.i = i0VarC;
        this.f15957j = new P(i0VarC);
        this.f15958k = V.c(w.f10723d);
        this.f15959l = V.c(C0861p.f13670b);
        this.f15960m = V.c(new C0855j(0, 0, 62, null, null));
        f();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(ProfessionalAboutMeVM professionalAboutMeVM, int i, c cVar) {
        q qVar;
        i0 i0Var;
        Object value;
        Object value2;
        Object value3;
        p137o5.h hVar;
        i0 i0Var2;
        Object value4;
        i0 i0Var3;
        Object value5;
        professionalAboutMeVM.getClass();
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i8 = qVar.f15337g;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                qVar.f15337g = i8 - Integer.MIN_VALUE;
            } else {
                qVar = new q(professionalAboutMeVM, cVar);
            }
        } else {
            qVar = new q(professionalAboutMeVM, cVar);
        }
        Object objD0 = qVar.f15336e;
        Z8.a aVar = Z8.a.f12861d;
        int i10 = qVar.f15337g;
        o oVar = o.f8422a;
        f fVar = f.f21151a;
        if (i10 != 0) {
            if (i10 == 1) {
                professionalAboutMeVM = qVar.f15335d;
                l.O(objD0);
            } else if (i10 == 2) {
                professionalAboutMeVM = qVar.f15335d;
                l.O(objD0);
                L4.a aVar2 = professionalAboutMeVM.f;
                qVar.f15335d = professionalAboutMeVM;
                qVar.f15337g = 3;
                objD0 = aVar2.f5101a.f23218c;
                if (objD0 == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                professionalAboutMeVM = qVar.f15335d;
                l.O(objD0);
            }
            hVar = (p137o5.h) objD0;
            if (hVar != null) {
                i0Var3 = professionalAboutMeVM.f15958k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar.f21094p));
            }
            i0Var2 = professionalAboutMeVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
            return oVar;
        }
        l.O(objD0);
        do {
            i0Var = professionalAboutMeVM.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, fVar));
        qVar.f15335d = professionalAboutMeVM;
        qVar.f15337g = 1;
        objD0 = professionalAboutMeVM.f15956h.f5101a.f23216a.d0(i, qVar);
        if (objD0 == aVar) {
            return aVar;
        }
        p153q5.c cVar2 = (p153q5.c) objD0;
        if (cVar2 instanceof p153q5.a) {
            i0 i0Var4 = professionalAboutMeVM.i;
            do {
                value3 = i0Var4.getValue();
            } while (!i0Var4.j(value3, new d(b.a((p153q5.a) cVar2).f21143a)));
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            i0 i0Var5 = professionalAboutMeVM.i;
            do {
                value2 = i0Var5.getValue();
            } while (!i0Var5.j(value2, fVar));
            p137o5.h hVar2 = ((p137o5.o) ((p153q5.b) cVar2).f21555a).f21125a;
            qVar.f15335d = professionalAboutMeVM;
            qVar.f15337g = 2;
            professionalAboutMeVM.f15955g.c(hVar2);
            if (oVar == aVar) {
                return aVar;
            }
            L4.a aVar3 = professionalAboutMeVM.f;
            qVar.f15335d = professionalAboutMeVM;
            qVar.f15337g = 3;
            objD0 = aVar3.f5101a.f23218c;
            if (objD0 == aVar) {
                return aVar;
            }
            hVar = (p137o5.h) objD0;
            if (hVar != null) {
                i0Var3 = professionalAboutMeVM.f15958k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar.f21094p));
            }
            i0Var2 = professionalAboutMeVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
        }
        return oVar;
    }

    public final void f() {
        AbstractC1712z.u(J.i(this), null, null, new p031c8.o(this, null), 3);
    }
}
