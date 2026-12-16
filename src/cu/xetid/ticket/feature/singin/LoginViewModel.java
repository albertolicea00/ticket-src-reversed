package cu.xetid.ticket.feature.singin;

import D0.c;
import K6.w;
import R4.a;
import X1.J;
import X1.N;
import n8.m;
import p001a0.C0793e;
import p001a0.C0794e0;
import p001a0.Q;
import p094j8.j;
import p161r4.C1399w;
import p230y9.h;
import p236z4.b;
import p241z9.C1808b;
import p241z9.P;
import p241z9.V;
import p241z9.Y;

/* JADX INFO: loaded from: classes.dex */
public final class LoginViewModel extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f15995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f15996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4.a f15997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p092j6.a f15998e;
    public final p092j6.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f15999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1808b f16000h;
    public final C0794e0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0794e0 f16001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0794e0 f16002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final P f16003l;

    public LoginViewModel(b bVar, a aVar, C4.a aVar2, p092j6.a aVar3, p092j6.a aVar4, C4.a aVar5) {
        this.f15995b = bVar;
        this.f15996c = aVar;
        this.f15997d = aVar2;
        this.f15998e = aVar3;
        this.f = aVar4;
        h hVarA = c.a(0, 7, null);
        this.f15999g = hVarA;
        this.f16000h = V.s(hVarA);
        m mVar = new m();
        Q q4 = Q.i;
        this.i = C0793e.Q(mVar, q4);
        this.f16001j = C0793e.Q(Boolean.FALSE, q4);
        this.f16002k = C0793e.Q(new j((String) null, 7, false), q4);
        C1399w c1399w = (C1399w) aVar5.f1327b.f23180a;
        this.f16003l = V.t(new w(c1399w.b(c1399w.f21851a).getData(), 15), J.i(this), Y.f27038a, V8.w.f10723d);
    }

    public final m e() {
        return (m) this.i.getValue();
    }
}
