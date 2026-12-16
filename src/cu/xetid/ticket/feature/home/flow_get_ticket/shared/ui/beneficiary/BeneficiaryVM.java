package cu.xetid.ticket.feature.home.flow_get_ticket.shared.ui.beneficiary;

import B2.e;
import B2.h;
import B4.b;
import B4.c;
import C4.a;
import V8.w;
import X1.J;
import X1.N;
import Y8.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008a7.A;
import p008a7.q;
import p008a7.t;
import p008a7.y;
import p030c7.m;
import p030c7.n;
import p030c7.p;
import p048e7.d;
import p048e7.f;
import p048e7.g;
import p048e7.i;
import p048e7.l;
import p048e7.o;
import p048e7.r;
import p048e7.s;
import p048e7.u;
import p048e7.v;
import p086i9.k;
import p161r4.C1384g;
import p161r4.C1399w;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class BeneficiaryVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f15805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f15806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f15807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f15808e;
    public final H4.b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p217x4.a f15809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f15810h;
    public final P i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f15811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f15812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final P f15813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i0 f15814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final P f15815n;

    public BeneficiaryVM(b bVar, c cVar, a aVar, a aVar2, h hVar, H4.b bVar2, p217x4.a aVar3, Integer num, boolean z10, Integer num2) {
        this.f15805b = bVar;
        this.f15806c = cVar;
        this.f15807d = aVar;
        this.f15808e = hVar;
        this.f = bVar2;
        this.f15809g = aVar3;
        i0 i0VarC = V.c(t.f13578a);
        this.f15810h = i0VarC;
        this.i = new P(i0VarC);
        this.f15811j = V.c(new u(2047, false));
        i0 i0VarC2 = V.c(null);
        this.f15812k = i0VarC2;
        this.f15813l = new P(i0VarC2);
        i0 i0VarC3 = V.c(w.f10723d);
        this.f15814m = i0VarC3;
        this.f15815n = new P(i0VarC3);
        if (z10) {
            C1399w c1399w = (C1399w) aVar2.f1327b.f23180a;
            c1399w.getClass();
            p112l5.b bVar3 = (p112l5.b) AbstractC1712z.y(j.f12067d, new C1384g(c1399w, null));
            if (bVar3 != null) {
                if (bVar3 == p112l5.b.f19930e) {
                    AbstractC1712z.u(J.i(this), null, null, new p(this, null), 3);
                } else {
                    i0VarC.l(null, q.f13575a);
                }
            }
        }
        if (num != null) {
            AbstractC1712z.u(J.i(this), null, null, new n(this, num.intValue(), null), 3);
        }
        if (num2 == null || num2.intValue() == -1) {
            return;
        }
        AbstractC1712z.u(J.i(this), null, null, new m(this, num2.intValue(), null), 3);
    }

    public final void e(p048e7.t tVar) {
        i0 i0Var;
        Object value;
        A a10;
        u uVarA;
        ArrayList arrayListG0;
        k.f(tVar, "event");
        do {
            i0Var = this.f15811j;
            value = i0Var.getValue();
            u uVar = (u) value;
            if (tVar instanceof p048e7.a) {
                uVarA = u.a(uVar, false, null, ((p048e7.a) tVar).f16848a, null, null, null, null, null, null, null, false, 2043);
            } else if (tVar instanceof p048e7.j) {
                uVarA = u.a(uVar, false, null, null, null, ((p048e7.j) tVar).f16856a, null, null, null, null, null, false, 2031);
            } else if (tVar instanceof l) {
                uVarA = u.a(uVar, false, null, null, ((l) tVar).f16858a, null, null, null, null, null, null, false, 2039);
            } else if (tVar instanceof p048e7.m) {
                uVarA = u.a(uVar, false, ((p048e7.m) tVar).f16859a, null, null, null, null, null, null, null, null, false, 2045);
            } else if (tVar instanceof s) {
                List list = uVar.f16871g;
                y yVar = ((s) tVar).f16865a;
                boolean zContains = list.contains(yVar);
                List list2 = uVar.f16871g;
                uVarA = zContains ? u.a(uVar, false, null, null, null, null, null, V8.n.F0(list2, yVar), null, null, null, false, 1983) : u.a(uVar, false, null, null, null, null, null, V8.n.G0(list2, yVar), null, null, null, false, 1983);
            } else if (tVar instanceof r) {
                List list3 = uVar.f16872h;
                y yVar2 = ((r) tVar).f16864a;
                boolean zContains2 = list3.contains(yVar2);
                List list4 = uVar.f16872h;
                uVarA = zContains2 ? u.a(uVar, false, null, null, null, null, null, null, V8.n.F0(list4, yVar2), null, null, false, 1919) : u.a(uVar, false, null, null, null, null, null, null, V8.n.G0(list4, yVar2), null, null, false, 1919);
            } else if (tVar instanceof o) {
                uVarA = u.a(uVar, false, null, null, null, null, ((o) tVar).f16861a, null, null, null, null, false, 2015);
            } else if (tVar.equals(p048e7.n.f16860a)) {
                uVarA = u.a(uVar, !uVar.f16866a, null, null, null, null, null, null, null, null, null, false, 2046);
            } else if (tVar.equals(p048e7.p.f16862a)) {
                uVarA = new u(2046, true);
            } else if (tVar instanceof p048e7.q) {
                boolean z10 = uVar.f16874k;
                List list5 = uVar.f16873j;
                A a11 = uVar.i;
                if (z10) {
                    arrayListG0 = V8.n.P0(list5);
                    Iterator it = arrayListG0.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (k.a(((A) it.next()).c(), a11.c())) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    arrayListG0.set(i, a11);
                } else {
                    arrayListG0 = V8.n.G0(list5, a11);
                }
                uVarA = u.a(uVar, false, v.f16876e, null, null, null, null, null, null, new A(), arrayListG0, false, 253);
            } else if (tVar instanceof p048e7.k) {
                uVarA = u.a(uVar, false, v.f, null, null, null, null, null, null, (A) uVar.f16873j.get(((p048e7.k) tVar).f16857a), null, true, 765);
            } else if (tVar instanceof i) {
                List list6 = uVar.f16873j;
                uVarA = u.a(uVar, false, null, null, null, null, null, null, null, null, V8.n.F0(list6, list6.get(((i) tVar).f16855a)), false, 1535);
            } else {
                if (!(tVar instanceof p048e7.h)) {
                    throw new e();
                }
                A a12 = uVar.i;
                p048e7.h hVar = (p048e7.h) tVar;
                if (hVar instanceof p048e7.b) {
                    a10 = A.a(a12, null, null, ((p048e7.b) tVar).f16849a, null, null, null, 59);
                } else if (hVar instanceof d) {
                    a10 = A.a(a12, ((d) tVar).f16851a, null, null, null, null, null, 62);
                } else if (hVar instanceof p048e7.e) {
                    a10 = A.a(a12, null, null, null, null, ((p048e7.e) tVar).f16852a, null, 47);
                } else if (hVar instanceof f) {
                    a10 = A.a(a12, null, null, null, ((f) tVar).f16853a, null, null, 55);
                } else if (hVar instanceof g) {
                    a10 = A.a(a12, null, ((g) tVar).f16854a, null, null, null, null, 61);
                } else {
                    if (!(hVar instanceof p048e7.c)) {
                        throw new e();
                    }
                    a10 = A.a(a12, null, null, null, null, null, p166r9.i.Q0(((p048e7.c) tVar).f16850a).toString(), 31);
                }
                uVarA = u.a(uVar, false, null, null, null, null, null, null, null, a10, null, false, 1791);
            }
        } while (!i0Var.j(value, uVarA));
    }

    public final void f() {
        t tVar = t.f13578a;
        i0 i0Var = this.f15810h;
        i0Var.getClass();
        i0Var.l(null, tVar);
    }
}
