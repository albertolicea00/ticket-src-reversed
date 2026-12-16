package cu.xetid.ticket.feature.singin.screens.register;

import A7.M;
import A9.o;
import H4.c;
import H4.d;
import H7.q;
import Q9.l;
import X1.J;
import X1.N;
import X4.m;
import n8.A;
import n8.n;
import p092j6.a;
import p153q5.b;
import p155q8.e;
import p155q8.f;
import p155q8.g;
import p155q8.h;
import p155q8.i;
import p155q8.s;
import p155q8.t;
import p155q8.w;
import p241z9.InterfaceC1812f;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class RegisterViewModel extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f16014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f16015e;
    public final S3.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f16016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f16017h;
    public final C4.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f16018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P f16019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC1812f f16020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o f16021m;

    public RegisterViewModel(a aVar, a aVar2, a aVar3, a aVar4, S3.a aVar5, d dVar, c cVar, C4.a aVar6) {
        this.f16012b = aVar;
        this.f16013c = aVar2;
        this.f16014d = aVar3;
        this.f16015e = aVar4;
        this.f = aVar5;
        this.f16016g = dVar;
        this.f16017h = cVar;
        this.i = aVar6;
        i0 i0VarC = V.c(new s(e.f21585a, false, new A("", null, "", null, false, "", null, false), new n("", null, "", null, "", null, "", null, "", null), i.f21588d));
        this.f16018j = i0VarC;
        this.f16019k = new P(i0VarC);
        this.f16020l = V.k(dVar.f2914c.b());
        this.f16021m = V.u(V.k(new q(i0VarC, this, 2)), new M(7, null, this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object e(RegisterViewModel registerViewModel, p010a9.c cVar) {
        w wVar;
        RegisterViewModel registerViewModel2 = registerViewModel;
        registerViewModel.getClass();
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i = wVar.f21631g;
            if ((i & Integer.MIN_VALUE) != 0) {
                wVar.f21631g = i - Integer.MIN_VALUE;
            } else {
                wVar = new w(registerViewModel2, cVar);
            }
        } else {
            wVar = new w(registerViewModel2, cVar);
        }
        Object objC0 = wVar.f21630e;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = wVar.f21631g;
        if (i8 == 0) {
            l.O(objC0);
            registerViewModel2.f(f.f21586a);
            i0 i0Var = registerViewModel2.f16018j;
            n nVar = ((s) i0Var.getValue()).f21621d;
            String str = nVar.f20913a;
            A a10 = ((s) i0Var.getValue()).f21620c;
            String str2 = a10.f20877a;
            p112l5.d dVar = new p112l5.d(str2, str2, str2, p166r9.i.Q0(str).toString(), p166r9.i.Q0(nVar.f20915c).toString(), a10.f20879c, nVar.f20917e, nVar.f20918g, nVar.i);
            wVar.f21629d = registerViewModel2;
            wVar.f21631g = 1;
            objC0 = registerViewModel2.i.f1327b.f23181b.c0(dVar, wVar);
            if (objC0 == aVar) {
                return aVar;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            registerViewModel2 = wVar.f21629d;
            l.O(objC0);
        }
        p153q5.c cVar2 = (p153q5.c) objC0;
        if (cVar2 instanceof p153q5.a) {
            registerViewModel2.f(p155q8.d.f21584a);
        } else {
            if (!(cVar2 instanceof b)) {
                throw new B2.e();
            }
            if (((m) ((b) cVar2).f21555a).f11371a) {
                registerViewModel2.f(g.f21587a);
            } else {
                registerViewModel2.f(p155q8.c.f21583a);
            }
        }
        return U8.o.f8422a;
    }

    public final void f(h hVar) {
        AbstractC1712z.u(J.i(this), null, null, new t(this, hVar, null), 3);
    }
}
