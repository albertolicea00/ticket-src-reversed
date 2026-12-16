package cu.xetid.ticket.feature.profile.professional_profile.professionalexperience;

import L4.a;
import Q9.l;
import U8.o;
import V8.w;
import X1.J;
import X1.N;
import p004a3.h;
import p009a8.C0861p;
import p009a8.C0865u;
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
public final class ProfessionalExperienceVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f15972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f15973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p092j6.a f15974e;
    public final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f15975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f15976h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P f15977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f15978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f15980m;

    public ProfessionalExperienceVM(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, h hVar, p092j6.a aVar7) {
        this.f15971b = aVar;
        this.f15972c = aVar2;
        this.f15973d = aVar3;
        this.f15974e = aVar7;
        this.f = aVar4;
        this.f15975g = aVar5;
        this.f15976h = aVar6;
        i0 i0VarC = V.c(e.f21150a);
        this.i = i0VarC;
        this.f15977j = new P(i0VarC);
        this.f15978k = V.c(w.f10723d);
        this.f15979l = V.c(C0861p.f13670b);
        this.f15980m = V.c(new C0865u(0, 0, null, null, null, null, null, null, 16382));
        f();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(ProfessionalExperienceVM professionalExperienceVM, int i, c cVar) {
        p049e8.h hVar;
        i0 i0Var;
        Object value;
        Object value2;
        Object value3;
        p137o5.h hVar2;
        i0 i0Var2;
        Object value4;
        i0 i0Var3;
        Object value5;
        professionalExperienceVM.getClass();
        if (cVar instanceof p049e8.h) {
            hVar = (p049e8.h) cVar;
            int i8 = hVar.f16902g;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                hVar.f16902g = i8 - Integer.MIN_VALUE;
            } else {
                hVar = new p049e8.h(professionalExperienceVM, cVar);
            }
        } else {
            hVar = new p049e8.h(professionalExperienceVM, cVar);
        }
        Object objD0 = hVar.f16901e;
        Z8.a aVar = Z8.a.f12861d;
        int i10 = hVar.f16902g;
        o oVar = o.f8422a;
        f fVar = f.f21151a;
        if (i10 != 0) {
            if (i10 == 1) {
                professionalExperienceVM = hVar.f16900d;
                l.O(objD0);
            } else if (i10 == 2) {
                professionalExperienceVM = hVar.f16900d;
                l.O(objD0);
                a aVar2 = professionalExperienceVM.f;
                hVar.f16900d = professionalExperienceVM;
                hVar.f16902g = 3;
                objD0 = aVar2.f5101a.f23218c;
                if (objD0 == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                professionalExperienceVM = hVar.f16900d;
                l.O(objD0);
            }
            hVar2 = (p137o5.h) objD0;
            if (hVar2 != null) {
                i0Var3 = professionalExperienceVM.f15978k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar2.f21090l));
            }
            i0Var2 = professionalExperienceVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
            return oVar;
        }
        l.O(objD0);
        do {
            i0Var = professionalExperienceVM.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, fVar));
        hVar.f16900d = professionalExperienceVM;
        hVar.f16902g = 1;
        objD0 = professionalExperienceVM.f15976h.f5101a.f23216a.d0(i, hVar);
        if (objD0 == aVar) {
            return aVar;
        }
        p153q5.c cVar2 = (p153q5.c) objD0;
        if (cVar2 instanceof p153q5.a) {
            i0 i0Var4 = professionalExperienceVM.i;
            do {
                value3 = i0Var4.getValue();
            } while (!i0Var4.j(value3, new d(b.a((p153q5.a) cVar2).f21143a)));
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            i0 i0Var5 = professionalExperienceVM.i;
            do {
                value2 = i0Var5.getValue();
            } while (!i0Var5.j(value2, fVar));
            p137o5.h hVar3 = ((p137o5.o) ((p153q5.b) cVar2).f21555a).f21125a;
            hVar.f16900d = professionalExperienceVM;
            hVar.f16902g = 2;
            professionalExperienceVM.f15975g.c(hVar3);
            if (oVar == aVar) {
                return aVar;
            }
            a aVar3 = professionalExperienceVM.f;
            hVar.f16900d = professionalExperienceVM;
            hVar.f16902g = 3;
            objD0 = aVar3.f5101a.f23218c;
            if (objD0 == aVar) {
                return aVar;
            }
            hVar2 = (p137o5.h) objD0;
            if (hVar2 != null) {
                i0Var3 = professionalExperienceVM.f15978k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar2.f21090l));
            }
            i0Var2 = professionalExperienceVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
        }
        return oVar;
    }

    public final void f() {
        AbstractC1712z.u(J.i(this), null, null, new p049e8.f(this, null), 3);
    }
}
