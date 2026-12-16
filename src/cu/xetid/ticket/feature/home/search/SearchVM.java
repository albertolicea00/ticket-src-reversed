package cu.xetid.ticket.feature.home.search;

import A7.C0016c;
import A7.C0017d;
import A7.C0018e;
import A7.C0019f;
import A7.C0020g;
import A7.C0021h;
import A7.C0022i;
import A7.C0023j;
import A7.C0024k;
import A7.C0025l;
import A7.C0026m;
import A7.F;
import A7.InterfaceC0027n;
import A7.J;
import A7.M;
import A9.o;
import B2.e;
import H4.b;
import H4.d;
import K6.w;
import S6.l;
import T4.c;
import U8.h;
import X1.N;
import X4.n;
import java.util.ArrayList;
import java.util.List;
import p035d2.C0988i;
import p086i9.k;
import p217x4.a;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class SearchVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f15881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f15882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f15883e;
    public final i0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0988i f15884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f15885h;
    public final o i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o f15886j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f15887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15888l;

    public SearchVM(a aVar, b bVar, d dVar, c cVar, H4.c cVar2, U4.a aVar2, U4.a aVar3, U4.a aVar4) {
        k.f(aVar2, "getServicesUC");
        k.f(aVar3, "getEstablishmentsUC");
        k.f(aVar4, "getProfessionals");
        this.f15880b = aVar;
        this.f15881c = bVar;
        this.f15882d = cVar.a();
        this.f15883e = V.c(new l());
        i0 i0VarC = V.c(new C7.a());
        this.f = i0VarC;
        this.f15884g = dVar.f2914c.b();
        Y8.d dVar2 = null;
        this.f15885h = V.u(V.k(new J(new P(i0VarC), 3)), new M(0, dVar2, cVar2));
        int i = 0;
        this.i = V.u(V.j(new J(new P(i0VarC), i)), new A7.N(dVar2, aVar3, i));
        int i8 = 1;
        this.f15886j = V.u(V.j(new J(new P(i0VarC), i8)), new A7.N(dVar2, aVar2, i8));
        int i10 = 2;
        this.f15887k = V.u(new J(new P(i0VarC), i10), new A7.N(dVar2, aVar4, i10));
        this.f15888l = V.c(V8.w.f10723d);
        AbstractC1712z.u(X1.J.i(this), null, null, new F(this, null), 3);
    }

    public final void e(InterfaceC0027n interfaceC0027n) {
        Object value;
        Object value2;
        Object value3;
        C7.a aVar;
        int i;
        boolean zContains;
        List list;
        Object value4;
        C7.a aVar2;
        n nVar;
        Object value5;
        h hVar;
        Object value6;
        Object value7;
        Object value8;
        C7.a aVar3;
        String str;
        boolean zContains2;
        List list2;
        Object value9;
        C7.a aVar4;
        p083i5.n nVar2;
        boolean zContains3;
        List list3;
        Object value10;
        C7.a aVarA;
        k.f(interfaceC0027n, "event");
        if (interfaceC0027n.equals(C0016c.f399a)) {
            return;
        }
        boolean z10 = interfaceC0027n instanceof C0017d;
        i0 i0Var = this.f;
        if (z10) {
            do {
                value10 = i0Var.getValue();
                C7.a aVar5 = (C7.a) value10;
                List list4 = aVar5.f1392d;
                p084i6.a aVar6 = ((C0017d) interfaceC0027n).f400a;
                boolean zContains4 = list4.contains(aVar6);
                List list5 = aVar5.f1392d;
                if (zContains4) {
                    ArrayList arrayListF0 = V8.n.F0(list5, aVar6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : aVar5.f1393e) {
                        if (!k.a(((p083i5.n) obj).f17979c, aVar6.f17998a)) {
                            arrayList.add(obj);
                        }
                    }
                    aVarA = C7.a.a(aVar5, null, null, null, arrayListF0, arrayList, null, null, 0.0f, 0.0f, null, 32743);
                } else {
                    aVarA = C7.a.a(aVar5, null, null, null, V8.n.G0(list5, aVar6), null, null, null, 0.0f, 0.0f, null, 32759);
                }
            } while (!i0Var.j(value10, aVarA));
            return;
        }
        if (interfaceC0027n instanceof C0025l) {
            do {
                value9 = i0Var.getValue();
                aVar4 = (C7.a) value9;
                List list6 = aVar4.f1393e;
                nVar2 = ((C0025l) interfaceC0027n).f408a;
                zContains3 = list6.contains(nVar2);
                list3 = aVar4.f1393e;
            } while (!i0Var.j(value9, zContains3 ? C7.a.a(aVar4, null, null, null, null, V8.n.F0(list3, nVar2), null, null, 0.0f, 0.0f, null, 32751) : C7.a.a(aVar4, null, null, null, null, V8.n.G0(list3, nVar2), null, null, 0.0f, 0.0f, null, 32751)));
            return;
        }
        if (interfaceC0027n instanceof C0018e) {
            do {
                value8 = i0Var.getValue();
                aVar3 = (C7.a) value8;
                List list7 = aVar3.f1396j;
                str = ((C0018e) interfaceC0027n).f401a;
                zContains2 = list7.contains(str);
                list2 = aVar3.f1396j;
            } while (!i0Var.j(value8, zContains2 ? C7.a.a(aVar3, null, null, null, null, null, null, V8.n.F0(list2, str), 0.0f, 0.0f, null, 32255) : C7.a.a(aVar3, null, null, null, null, null, null, V8.n.G0(list2, str), 0.0f, 0.0f, null, 32255)));
            return;
        }
        if (interfaceC0027n instanceof C0019f) {
            do {
                value7 = i0Var.getValue();
            } while (!i0Var.j(value7, C7.a.a((C7.a) value7, null, null, ((C0019f) interfaceC0027n).f402a, null, null, null, null, 0.0f, 0.0f, null, 32763)));
            return;
        }
        if (interfaceC0027n instanceof C0020g) {
            do {
                value6 = i0Var.getValue();
            } while (!i0Var.j(value6, C7.a.a((C7.a) value6, ((C0020g) interfaceC0027n).f403a, null, null, null, null, null, null, 0.0f, 0.0f, null, 32766)));
            return;
        }
        if (interfaceC0027n instanceof C0021h) {
            do {
                value5 = i0Var.getValue();
                hVar = ((C0021h) interfaceC0027n).f404a;
            } while (!i0Var.j(value5, C7.a.a((C7.a) value5, null, null, null, null, null, null, null, ((Number) hVar.f8413d).floatValue(), ((Number) hVar.f8414e).floatValue(), null, 29695)));
            return;
        }
        if (interfaceC0027n instanceof C0022i) {
            do {
                value4 = i0Var.getValue();
                aVar2 = (C7.a) value4;
                nVar = ((C0022i) interfaceC0027n).f405a;
            } while (!i0Var.j(value4, C7.a.a(aVar2, null, nVar, nVar == null ? null : aVar2.f1391c, null, null, null, null, 0.0f, 0.0f, null, 32761)));
            return;
        }
        if (interfaceC0027n instanceof C0023j) {
            do {
                value3 = i0Var.getValue();
                aVar = (C7.a) value3;
                List list8 = aVar.f;
                i = ((C0023j) interfaceC0027n).f406a;
                zContains = list8.contains(Integer.valueOf(i));
                list = aVar.f;
            } while (!i0Var.j(value3, zContains ? C7.a.a(aVar, null, null, null, null, null, V8.n.F0(list, Integer.valueOf(i)), null, 0.0f, 0.0f, null, 32735) : C7.a.a(aVar, null, null, null, null, null, V8.n.G0(list, Integer.valueOf(i)), null, 0.0f, 0.0f, null, 32735)));
            return;
        }
        if (interfaceC0027n.equals(C0024k.f407a)) {
            do {
                value2 = i0Var.getValue();
            } while (!i0Var.j(value2, new C7.a()));
        } else {
            if (!(interfaceC0027n instanceof C0026m)) {
                throw new e();
            }
            do {
                value = i0Var.getValue();
            } while (!i0Var.j(value, C7.a.a((C7.a) value, null, null, null, null, null, null, null, 0.0f, 0.0f, ((C0026m) interfaceC0027n).f409a, 16383)));
        }
    }
}
