package cu.xetid.ticket.feature.singin.screens.change_email;

import Q9.l;
import X1.J;
import X1.N;
import X4.m;
import cu.xetid.ticket.R;
import n8.C1361g;
import p010a9.c;
import p092j6.a;
import p147p8.b;
import p147p8.d;
import p147p8.j;
import p147p8.k;
import p147p8.o;
import p169s2.e;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class ChangeEmailViewModel extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final R4.a f16009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final R4.a f16010e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0 f16011g = V.c(new j(b.f21360a, false, null, null, new C1361g("", null, false, "", null, false)));

    public ChangeEmailViewModel(a aVar, a aVar2, R4.a aVar3, R4.a aVar4, e eVar, String str) {
        this.f16007b = aVar;
        this.f16008c = aVar2;
        this.f16009d = aVar3;
        this.f16010e = aVar4;
        this.f = str;
        AbstractC1712z.u(J.i(this), null, null, new o(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(ChangeEmailViewModel changeEmailViewModel, String str, c cVar) {
        k kVar;
        p153q5.c cVar2;
        changeEmailViewModel.getClass();
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i = kVar.f21386h;
            if ((i & Integer.MIN_VALUE) != 0) {
                kVar.f21386h = i - Integer.MIN_VALUE;
            } else {
                kVar = new k(changeEmailViewModel, cVar);
            }
        } else {
            kVar = new k(changeEmailViewModel, cVar);
        }
        Object objZ = kVar.f;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = kVar.f21386h;
        if (i8 != 0) {
            if (i8 == 1) {
                str = kVar.f21384e;
                changeEmailViewModel = kVar.f21383d;
                l.O(objZ);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                changeEmailViewModel = kVar.f21383d;
                l.O(objZ);
            }
            cVar2 = (p153q5.c) objZ;
            if (cVar2 instanceof p153q5.a) {
                changeEmailViewModel.f(new p147p8.a(p138o6.b.a((p153q5.a) cVar2).f21143a));
            } else {
                if (cVar2 instanceof p153q5.b) {
                    throw new B2.e();
                }
                if (((m) ((p153q5.b) cVar2).f21555a).f11371a) {
                    changeEmailViewModel.f(new p147p8.a(R.string.change_email_error));
                } else {
                    changeEmailViewModel.f(d.f21362a);
                }
            }
            return U8.o.f8422a;
        }
        l.O(objZ);
        changeEmailViewModel.f(p147p8.c.f21361a);
        kVar.f21383d = changeEmailViewModel;
        kVar.f21384e = str;
        kVar.f21386h = 1;
        if (AbstractC1712z.i(2000L, kVar) == aVar) {
            return aVar;
        }
        R4.a aVar2 = changeEmailViewModel.f16009d;
        String str2 = ((j) changeEmailViewModel.f16011g.getValue()).f21382e.f20899a;
        kVar.f21383d = changeEmailViewModel;
        kVar.f21384e = null;
        kVar.f21386h = 2;
        objZ = aVar2.f7084a.f23223a.Z(str, str2, kVar);
        if (objZ == aVar) {
            return aVar;
        }
        cVar2 = (p153q5.c) objZ;
        if (cVar2 instanceof p153q5.a) {
            changeEmailViewModel.f(new p147p8.a(p138o6.b.a((p153q5.a) cVar2).f21143a));
        } else {
            if (cVar2 instanceof p153q5.b) {
                throw new B2.e();
            }
            if (((m) ((p153q5.b) cVar2).f21555a).f11371a) {
                changeEmailViewModel.f(new p147p8.a(R.string.change_email_error));
            } else {
                changeEmailViewModel.f(d.f21362a);
            }
        }
        return U8.o.f8422a;
    }

    public final void f(p147p8.e eVar) {
        AbstractC1712z.u(J.i(this), null, null, new p147p8.m(this, eVar, null), 3);
    }
}
