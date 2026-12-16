package cu.xetid.ticket.feature.home.flow_get_ticket.normal.turns;

import U4.a;
import X1.J;
import X1.N;
import p035d2.AbstractC1017x;
import p083i5.o;
import p086i9.k;
import p241z9.C1811e;
import p241z9.InterfaceC1812f;

/* JADX INFO: loaded from: classes.dex */
public final class GetTicketTurnVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1812f f15804b;

    public GetTicketTurnVM(a aVar, int i, Integer num, boolean z10) {
        k.f(aVar, "getTurnsByService");
        this.f15804b = z10 ? AbstractC1017x.a(aVar.invoke(new o(i, num)), J.i(this)) : C1811e.f27056e;
    }
}
