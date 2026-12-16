package cu.xetid.ticket.feature.singin.screens.reset;

import Q9.l;
import U8.o;
import X1.J;
import X1.N;
import n8.H;
import p010a9.c;
import p092j6.a;
import p138o6.b;
import p165r8.d;
import p165r8.e;
import p165r8.f;
import p165r8.g;
import p165r8.m;
import p165r8.n;
import p165r8.q;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class ResetViewModel extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4.a f16024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f16025e = V.c(new m(d.f22162a, false, new H("", null, false, "", null, false)));

    public ResetViewModel(a aVar, a aVar2, C4.a aVar3) {
        this.f16022b = aVar;
        this.f16023c = aVar2;
        this.f16024d = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(ResetViewModel resetViewModel, String str, c cVar) {
        q qVar;
        resetViewModel.getClass();
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i = qVar.f22186g;
            if ((i & Integer.MIN_VALUE) != 0) {
                qVar.f22186g = i - Integer.MIN_VALUE;
            } else {
                qVar = new q(resetViewModel, cVar);
            }
        } else {
            qVar = new q(resetViewModel, cVar);
        }
        Object objD0 = qVar.f22185e;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = qVar.f22186g;
        if (i8 == 0) {
            l.O(objD0);
            resetViewModel.f(e.f22163a);
            i0 i0Var = resetViewModel.f16025e;
            String str2 = ((m) i0Var.getValue()).f22177c.f20889a;
            String str3 = ((m) i0Var.getValue()).f22177c.f20892d;
            qVar.f22184d = resetViewModel;
            qVar.f22186g = 1;
            objD0 = resetViewModel.f16024d.f1327b.f23181b.d0(str2, str3, str, qVar);
            if (objD0 == aVar) {
                return aVar;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            resetViewModel = qVar.f22184d;
            l.O(objD0);
        }
        p153q5.c cVar2 = (p153q5.c) objD0;
        if (cVar2 instanceof p153q5.a) {
            resetViewModel.f(new p165r8.c(b.a((p153q5.a) cVar2).f21143a));
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            resetViewModel.f(f.f22164a);
        }
        return o.f8422a;
    }

    public final void f(g gVar) {
        AbstractC1712z.u(J.i(this), null, null, new n(this, gVar, null), 3);
    }
}
