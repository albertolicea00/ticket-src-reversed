package cu.xetid.ticket.feature.profile.professional_profile.professionalacademic;

import L4.a;
import Q9.l;
import U8.o;
import V8.w;
import X1.J;
import X1.N;
import p004a3.h;
import p009a8.C0846a;
import p009a8.C0861p;
import p010a9.c;
import p138o6.b;
import p138o6.d;
import p138o6.e;
import p138o6.f;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class ProfessionalAcademicVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f15962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f15963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p092j6.a f15964e;
    public final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f15965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f15966h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P f15967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f15968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f15970m;

    public ProfessionalAcademicVM(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, h hVar, p092j6.a aVar7) {
        this.f15961b = aVar;
        this.f15962c = aVar2;
        this.f15963d = aVar3;
        this.f15964e = aVar7;
        this.f = aVar4;
        this.f15965g = aVar5;
        this.f15966h = aVar6;
        i0 i0VarC = V.c(e.f21150a);
        this.i = i0VarC;
        this.f15967j = new P(i0VarC);
        this.f15968k = V.c(w.f10723d);
        this.f15969l = V.c(C0861p.f13670b);
        this.f15970m = V.c(new C0846a(0, 0, null, null, null, null, null, 4094));
        f();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(ProfessionalAcademicVM professionalAcademicVM, int i, c cVar) {
        p038d8.h hVar;
        i0 i0Var;
        Object value;
        Object value2;
        Object value3;
        p137o5.h hVar2;
        i0 i0Var2;
        Object value4;
        i0 i0Var3;
        Object value5;
        professionalAcademicVM.getClass();
        if (cVar instanceof p038d8.h) {
            hVar = (p038d8.h) cVar;
            int i8 = hVar.f16635g;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                hVar.f16635g = i8 - Integer.MIN_VALUE;
            } else {
                hVar = new p038d8.h(professionalAcademicVM, cVar);
            }
        } else {
            hVar = new p038d8.h(professionalAcademicVM, cVar);
        }
        Object objD0 = hVar.f16634e;
        Z8.a aVar = Z8.a.f12861d;
        int i10 = hVar.f16635g;
        o oVar = o.f8422a;
        f fVar = f.f21151a;
        if (i10 != 0) {
            if (i10 == 1) {
                professionalAcademicVM = hVar.f16633d;
                l.O(objD0);
            } else if (i10 == 2) {
                professionalAcademicVM = hVar.f16633d;
                l.O(objD0);
                a aVar2 = professionalAcademicVM.f;
                hVar.f16633d = professionalAcademicVM;
                hVar.f16635g = 3;
                objD0 = aVar2.f5101a.f23218c;
                if (objD0 == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                professionalAcademicVM = hVar.f16633d;
                l.O(objD0);
            }
            hVar2 = (p137o5.h) objD0;
            if (hVar2 != null) {
                i0Var3 = professionalAcademicVM.f15968k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar2.f21091m));
            }
            i0Var2 = professionalAcademicVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
            return oVar;
        }
        l.O(objD0);
        do {
            i0Var = professionalAcademicVM.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, fVar));
        hVar.f16633d = professionalAcademicVM;
        hVar.f16635g = 1;
        objD0 = professionalAcademicVM.f15966h.f5101a.f23216a.d0(i, hVar);
        if (objD0 == aVar) {
            return aVar;
        }
        p153q5.c cVar2 = (p153q5.c) objD0;
        if (cVar2 instanceof p153q5.a) {
            i0 i0Var4 = professionalAcademicVM.i;
            do {
                value3 = i0Var4.getValue();
            } while (!i0Var4.j(value3, new d(b.a((p153q5.a) cVar2).f21143a)));
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            i0 i0Var5 = professionalAcademicVM.i;
            do {
                value2 = i0Var5.getValue();
            } while (!i0Var5.j(value2, fVar));
            p137o5.h hVar3 = ((p137o5.o) ((p153q5.b) cVar2).f21555a).f21125a;
            hVar.f16633d = professionalAcademicVM;
            hVar.f16635g = 2;
            professionalAcademicVM.f15965g.c(hVar3);
            if (oVar == aVar) {
                return aVar;
            }
            a aVar3 = professionalAcademicVM.f;
            hVar.f16633d = professionalAcademicVM;
            hVar.f16635g = 3;
            objD0 = aVar3.f5101a.f23218c;
            if (objD0 == aVar) {
                return aVar;
            }
            hVar2 = (p137o5.h) objD0;
            if (hVar2 != null) {
                i0Var3 = professionalAcademicVM.f15968k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar2.f21091m));
            }
            i0Var2 = professionalAcademicVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
        }
        return oVar;
    }

    public final void f() {
        AbstractC1712z.u(J.i(this), null, null, new p038d8.f(this, null), 3);
    }
}
