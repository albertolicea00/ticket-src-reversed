package cu.xetid.ticket.feature.profile.professional_profile.professionalskills;

import L4.a;
import Q9.l;
import U8.o;
import V8.w;
import X1.J;
import X1.N;
import p004a3.h;
import p009a8.C0861p;
import p010a9.c;
import p058f8.g;
import p058f8.i;
import p138o6.b;
import p138o6.d;
import p138o6.e;
import p138o6.f;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class ProfessionalSkillsVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f15982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f15983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p092j6.a f15984e;
    public final a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f15985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f15986h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P f15987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f15988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f15990m;

    public ProfessionalSkillsVM(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, h hVar, p092j6.a aVar7) {
        this.f15981b = aVar;
        this.f15982c = aVar2;
        this.f15983d = aVar3;
        this.f15984e = aVar7;
        this.f = aVar4;
        this.f15985g = aVar5;
        this.f15986h = aVar6;
        i0 i0VarC = V.c(e.f21150a);
        this.i = i0VarC;
        this.f15987j = new P(i0VarC);
        this.f15988k = V.c(w.f10723d);
        this.f15989l = V.c(C0861p.f13670b);
        this.f15990m = V.c(new p009a8.V(0, 0, 62, null, null));
        f();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(ProfessionalSkillsVM professionalSkillsVM, int i, c cVar) {
        i iVar;
        i0 i0Var;
        Object value;
        Object value2;
        Object value3;
        p137o5.h hVar;
        i0 i0Var2;
        Object value4;
        i0 i0Var3;
        Object value5;
        professionalSkillsVM.getClass();
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i8 = iVar.f17425g;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                iVar.f17425g = i8 - Integer.MIN_VALUE;
            } else {
                iVar = new i(professionalSkillsVM, cVar);
            }
        } else {
            iVar = new i(professionalSkillsVM, cVar);
        }
        Object objD0 = iVar.f17424e;
        Z8.a aVar = Z8.a.f12861d;
        int i10 = iVar.f17425g;
        o oVar = o.f8422a;
        f fVar = f.f21151a;
        if (i10 != 0) {
            if (i10 == 1) {
                professionalSkillsVM = iVar.f17423d;
                l.O(objD0);
            } else if (i10 == 2) {
                professionalSkillsVM = iVar.f17423d;
                l.O(objD0);
                a aVar2 = professionalSkillsVM.f;
                iVar.f17423d = professionalSkillsVM;
                iVar.f17425g = 3;
                objD0 = aVar2.f5101a.f23218c;
                if (objD0 == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                professionalSkillsVM = iVar.f17423d;
                l.O(objD0);
            }
            hVar = (p137o5.h) objD0;
            if (hVar != null) {
                i0Var3 = professionalSkillsVM.f15988k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar.f21092n));
            }
            i0Var2 = professionalSkillsVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
            return oVar;
        }
        l.O(objD0);
        do {
            i0Var = professionalSkillsVM.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, fVar));
        iVar.f17423d = professionalSkillsVM;
        iVar.f17425g = 1;
        objD0 = professionalSkillsVM.f15986h.f5101a.f23216a.d0(i, iVar);
        if (objD0 == aVar) {
            return aVar;
        }
        p153q5.c cVar2 = (p153q5.c) objD0;
        if (cVar2 instanceof p153q5.a) {
            i0 i0Var4 = professionalSkillsVM.i;
            do {
                value3 = i0Var4.getValue();
            } while (!i0Var4.j(value3, new d(b.a((p153q5.a) cVar2).f21143a)));
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            i0 i0Var5 = professionalSkillsVM.i;
            do {
                value2 = i0Var5.getValue();
            } while (!i0Var5.j(value2, fVar));
            p137o5.h hVar2 = ((p137o5.o) ((p153q5.b) cVar2).f21555a).f21125a;
            iVar.f17423d = professionalSkillsVM;
            iVar.f17425g = 2;
            professionalSkillsVM.f15985g.c(hVar2);
            if (oVar == aVar) {
                return aVar;
            }
            a aVar3 = professionalSkillsVM.f;
            iVar.f17423d = professionalSkillsVM;
            iVar.f17425g = 3;
            objD0 = aVar3.f5101a.f23218c;
            if (objD0 == aVar) {
                return aVar;
            }
            hVar = (p137o5.h) objD0;
            if (hVar != null) {
                i0Var3 = professionalSkillsVM.f15988k;
                do {
                    value5 = i0Var3.getValue();
                } while (!i0Var3.j(value5, hVar.f21092n));
            }
            i0Var2 = professionalSkillsVM.i;
            do {
                value4 = i0Var2.getValue();
            } while (!i0Var2.j(value4, e.f21150a));
        }
        return oVar;
    }

    public final void f() {
        AbstractC1712z.u(J.i(this), null, null, new g(this, null), 3);
    }
}
