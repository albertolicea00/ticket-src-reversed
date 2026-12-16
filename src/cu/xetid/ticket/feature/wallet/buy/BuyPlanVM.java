package cu.xetid.ticket.feature.wallet.buy;

import K6.w;
import T4.b;
import W4.a;
import X1.J;
import X1.N;
import p086i9.k;
import p191u5.i;
import p240z8.A;
import p240z8.B;
import p240z8.C;
import p240z8.C1800b;
import p240z8.D;
import p240z8.E;
import p240z8.InterfaceC1803e;
import p240z8.r;
import p240z8.s;
import p240z8.t;
import p240z8.u;
import p240z8.v;
import p240z8.y;
import p240z8.z;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class BuyPlanVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f16057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f16058e;
    public final b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f16059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f16060h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P f16061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f16062k;

    public BuyPlanVM(a aVar, a aVar2, a aVar3, a aVar4, b bVar, a aVar5, a aVar6, R4.a aVar7) {
        this.f16055b = aVar;
        this.f16056c = aVar2;
        this.f16057d = aVar3;
        this.f16058e = aVar4;
        this.f = bVar;
        this.f16059g = aVar5;
        this.f16060h = aVar6;
        C1800b c1800b = C1800b.f26927a;
        V8.w wVar = V8.w.f10723d;
        i0 i0VarC = V.c(new z(c1800b, wVar, null, null, wVar, r.f26965a));
        this.i = i0VarC;
        this.f16061j = new P(i0VarC);
        this.f16062k = aVar7.a();
        AbstractC1712z.u(J.i(this), null, null, new C(this, null), 3);
        AbstractC1712z.u(J.i(this), null, null, new D(this, null), 3);
    }

    public final void e(y yVar) {
        i0 i0Var;
        Object value;
        Object value2;
        k.f(yVar, "state");
        do {
            i0Var = this.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, z.a((z) value, null, null, null, null, null, yVar, 31)));
        y yVar2 = ((z) i0Var.getValue()).f;
        if (yVar2 instanceof s) {
            if (((z) i0Var.getValue()).f26974c != null) {
                Integer num = ((z) i0Var.getValue()).f26974c;
                k.c(num);
                int iIntValue = num.intValue();
                y yVar3 = ((z) i0Var.getValue()).f;
                k.d(yVar3, "null cannot be cast to non-null type cu.xetid.ticket.feature.wallet.buy.BuyPlanState.MethodSelected");
                AbstractC1712z.u(J.i(this), null, null, new B(this, iIntValue, ((s) yVar3).f26966a, "https://ticket.xutil.net/payment", null), 3);
                return;
            }
            return;
        }
        if (yVar2 instanceof p240z8.w) {
            y yVar4 = ((z) i0Var.getValue()).f;
            k.d(yVar4, "null cannot be cast to non-null type cu.xetid.ticket.feature.wallet.buy.BuyPlanState.PaymentCreated");
            i iVar = ((p240z8.w) yVar4).f26970a;
            if (iVar != null) {
                do {
                    value2 = i0Var.getValue();
                } while (!i0Var.j(value2, z.a((z) value2, null, null, null, iVar.f23762b, null, null, 55)));
                return;
            }
            return;
        }
        if (!k.a(yVar2, t.f26967a)) {
            if (k.a(yVar2, v.f26969a)) {
                AbstractC1712z.u(J.i(this), null, null, new E(this, null), 3);
            }
        } else {
            if (((z) i0Var.getValue()).f26974c == null || ((z) i0Var.getValue()).f26975d == null) {
                e(u.f26968a);
                return;
            }
            Integer num2 = ((z) i0Var.getValue()).f26974c;
            k.c(num2);
            int iIntValue2 = num2.intValue();
            String str = ((z) i0Var.getValue()).f26975d;
            k.c(str);
            AbstractC1712z.u(J.i(this), null, null, new A(this, iIntValue2, str, null), 3);
        }
    }

    public final void f(InterfaceC1803e interfaceC1803e) {
        i0 i0Var;
        Object value;
        do {
            i0Var = this.i;
            value = i0Var.getValue();
        } while (!i0Var.j(value, z.a((z) value, interfaceC1803e, null, null, null, null, null, 62)));
    }
}
