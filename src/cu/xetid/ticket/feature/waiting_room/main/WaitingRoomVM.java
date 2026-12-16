package cu.xetid.ticket.feature.waiting_room.main;

import T4.b;
import V4.a;
import V4.c;
import V8.w;
import X1.J;
import X1.N;
import p138o6.k;
import p211w8.A;
import p221x8.i;
import p221x8.j;
import p241z9.P;
import p241z9.V;
import p241z9.Y;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class WaitingRoomVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f16046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f16048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p217x4.a f16049e;
    public final i0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final P f16050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f16051h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f16052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f16053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final P f16054l;

    public WaitingRoomVM(c cVar, a aVar, a aVar2, p217x4.a aVar3, b bVar) {
        this.f16046b = cVar;
        this.f16047c = aVar;
        this.f16048d = aVar2;
        this.f16049e = aVar3;
        i0 i0VarC = V.c(new k(null, 3));
        this.f = i0VarC;
        this.f16050g = new P(i0VarC);
        w wVar = w.f10723d;
        this.f16051h = V.c(wVar);
        this.i = V.c(new i(false, "0"));
        this.f16052j = V.c(new j("0", "0", false));
        this.f16053k = V.c(wVar);
        this.f16054l = V.t(bVar.a(), J.i(this), Y.a(2, 5000L), Boolean.FALSE);
        AbstractC1712z.u(J.i(this), null, null, new A(this, null), 3);
    }
}
