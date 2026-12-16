package cu.xetid.ticket;

import B4.c;
import H4.e;
import K6.w;
import M8.f;
import M8.g;
import Q9.l;
import T4.b;
import U8.o;
import X1.J;
import X1.N;
import Y8.d;
import android.app.NotificationManager;
import androidx.datastore.core.DataStore;
import p001a0.C0793e;
import p001a0.Q;
import p008a7.C0843a;
import p035d2.N0;
import p083i5.r;
import p083i5.s;
import p086i9.k;
import p101k4.F;
import p101k4.H;
import p101k4.I;
import p101k4.M;
import p101k4.O;
import p101k4.T;
import p101k4.X;
import p138o6.j;
import p161r4.D;
import p161r4.K;
import p161r4.r0;
import p217x4.a;
import p230y9.h;
import p241z9.C1808b;
import p241z9.C1811e;
import p241z9.InterfaceC1812f;
import p241z9.P;
import p241z9.V;
import p241z9.Y;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class MainVM extends N {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final h f15636A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C1808b f15637B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final w f15638C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public InterfaceC1812f f15639D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final w f15640E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f15641F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final P f15642G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final i0 f15643H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final w f15644I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final w f15645J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final P f15646K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final i0 f15647L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final i0 f15648M;
    public final P N;
    public final w O;
    public final P P;
    public final i0 Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final P f15649R;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f15650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f15651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4.a f15652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p169s2.e f15653e;
    public final c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f15654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4.a f15655h;
    public final C4.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final S4.b f15656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p092j6.a f15657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C4.a f15658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final V4.a f15659m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p092j6.a f15660n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final A4.a f15661o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p092j6.a f15662p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C4.a f15663q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final F8.b f15664r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C4.a f15665s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C4.a f15666t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C4.a f15667u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f15668v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final W4.a f15669w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i0 f15670x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final P f15671y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f15672z;

    public MainVM(e eVar, a aVar, C4.a aVar2, p169s2.e eVar2, c cVar, b bVar, C4.a aVar3, C4.a aVar4, S4.b bVar2, p092j6.a aVar5, C4.a aVar6, V4.a aVar7, p092j6.a aVar8, A4.a aVar9, p092j6.a aVar10, C4.a aVar11, F8.b bVar3, C4.a aVar12, C4.a aVar13, C4.a aVar14, b bVar4, W4.a aVar15, b bVar5, b bVar6, R4.a aVar16, b bVar7, W4.a aVar17, L4.a aVar18, L4.a aVar19, I4.e eVar3) {
        k.f(bVar3, "sendNotificationListener");
        this.f15650b = eVar;
        this.f15651c = aVar;
        this.f15652d = aVar2;
        this.f15653e = eVar2;
        this.f = cVar;
        this.f15654g = bVar;
        this.f15655h = aVar3;
        this.i = aVar4;
        this.f15656j = bVar2;
        this.f15657k = aVar5;
        this.f15658l = aVar6;
        this.f15659m = aVar7;
        this.f15660n = aVar8;
        this.f15661o = aVar9;
        this.f15662p = aVar10;
        this.f15663q = aVar11;
        this.f15664r = bVar3;
        this.f15665s = aVar12;
        this.f15666t = aVar13;
        this.f15667u = aVar14;
        this.f15668v = bVar4;
        this.f15669w = aVar15;
        C0793e.Q(null, Q.i);
        Boolean bool = Boolean.FALSE;
        i0 i0VarC = V.c(bool);
        this.f15670x = i0VarC;
        this.f15671y = new P(i0VarC);
        h hVarA = D0.c.a(0, 7, null);
        this.f15636A = hVarA;
        this.f15637B = V.s(hVarA);
        p161r4.i0 i0Var = (p161r4.i0) bVar5.f7477a.f23226a;
        this.f15638C = new w(i0Var.a(i0Var.f21813a).getData(), 27);
        this.f15639D = C1811e.f27056e;
        this.f15640E = aVar16.a();
        this.f15641F = "2.2.0";
        this.f15642G = V.t(new N0(new A7.P(aVar16.a(), 2), new p101k4.N(this, null), 4), J.i(this), Y.a(2, 5000L), null);
        this.f15643H = V.c(new j());
        D d4 = (D) aVar18.f5101a.f23217b;
        this.f15644I = new w(d4.a(d4.f21735a).getData(), 18);
        D d6 = (D) aVar19.f5101a.f23217b;
        this.f15645J = new w(d6.a(d6.f21735a).getData(), 19);
        K k6 = (K) eVar3.f3562a;
        k6.getClass();
        this.f15646K = V.t(new w(((DataStore) k6.f21748b.getValue(k6.f21747a, K.f21746c[0])).getData(), 21), J.i(this), Y.a(2, 5000L), new r(0, 0, 0, 0));
        this.f15647L = V.c(new C0843a(null, null, null, null, false, null, false, false, null, false, 262143));
        this.f15648M = V.c(V8.w.f10723d);
        p161r4.i0 i0Var2 = (p161r4.i0) bVar6.f7477a.f23226a;
        this.N = V.t(new w(i0Var2.a(i0Var2.f21813a).getData(), 24), J.i(this), Y.a(2, 5000L), bool);
        r0 r0Var = (r0) aVar17.f10851a.f23229b;
        this.O = new w(((DataStore) r0Var.f21841b.getValue(r0Var.f21840a, r0.f21839c[0])).getData(), 28);
        this.P = V.t(bVar7.a(), J.i(this), Y.a(2, 5000L), bool);
        i0 i0VarC2 = V.c(null);
        this.Q = i0VarC2;
        this.f15649R = new P(i0VarC2);
        AbstractC1712z.u(J.i(this), null, null, new I(this, null), 3);
        AbstractC1712z.u(J.i(this), null, null, new T(this, null), 3);
        AbstractC1712z.u(J.i(this), null, null, new H(this, null), 3);
        AbstractC1712z.u(J.i(this), null, null, new X(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(MainVM mainVM, p010a9.c cVar) {
        M m4;
        boolean z10;
        mainVM.getClass();
        if (cVar instanceof M) {
            m4 = (M) cVar;
            int i = m4.f19442g;
            if ((i & Integer.MIN_VALUE) != 0) {
                m4.f19442g = i - Integer.MIN_VALUE;
            } else {
                m4 = new M(mainVM, cVar);
            }
        } else {
            m4 = new M(mainVM, cVar);
        }
        Object objG0 = m4.f19441e;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = m4.f19442g;
        if (i8 == 0) {
            l.O(objG0);
            m4.f19440d = mainVM;
            m4.f19442g = 1;
            objG0 = mainVM.f15651c.f25882a.f23201a.g0(m4);
            if (objG0 == aVar) {
                return aVar;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mainVM = m4.f19440d;
            l.O(objG0);
        }
        p153q5.c cVar2 = (p153q5.c) objG0;
        if (!(cVar2 instanceof p153q5.a)) {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            p153q5.b bVar = (p153q5.b) cVar2;
            z10 = !((s) bVar.f21555a).f17990a.equals(mainVM.f15641F) && ((s) bVar.f21555a).f17993d;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object f(MainVM mainVM, String str, p010a9.c cVar) {
        O o8;
        p153q5.c cVar2;
        C4.a aVar;
        String str2;
        h hVar;
        g gVar;
        mainVM.getClass();
        if (cVar instanceof O) {
            o8 = (O) cVar;
            int i = o8.f19448h;
            if ((i & Integer.MIN_VALUE) != 0) {
                o8.f19448h = i - Integer.MIN_VALUE;
            } else {
                o8 = new O(mainVM, cVar);
            }
        } else {
            o8 = new O(mainVM, cVar);
        }
        Object objK0 = o8.f;
        Z8.a aVar2 = Z8.a.f12861d;
        int i8 = o8.f19448h;
        o oVar = o.f8422a;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        p153q5.b bVar = o8.f19446e;
                        MainVM mainVM2 = o8.f19445d;
                        l.O(objK0);
                        cVar2 = bVar;
                        mainVM = mainVM2;
                        aVar = mainVM.f15658l;
                        str2 = ((p028c5.b) ((p153q5.b) cVar2).f21555a).f15120b;
                        o8.f19445d = mainVM;
                        o8.f19446e = null;
                        o8.f19448h = 4;
                        if (aVar.a(str2, o8) == aVar2) {
                            return aVar2;
                        }
                    } else if (i8 == 4) {
                        mainVM = o8.f19445d;
                        l.O(objK0);
                    } else if (i8 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hVar = mainVM.f15636A;
                    gVar = g.f6175a;
                    o8.f19445d = null;
                    o8.f19448h = 5;
                    if (hVar.c(o8, gVar) == aVar2) {
                        return aVar2;
                    }
                }
                l.O(objK0);
            } else {
                mainVM = o8.f19445d;
                l.O(objK0);
            }
            return oVar;
        }
        l.O(objK0);
        o8.f19445d = mainVM;
        o8.f19448h = 1;
        objK0 = mainVM.f15661o.f259a.f23188a.k0("ticket", "SXjG0LSN3fU9eh2tiXM2VEd5sH7GJIfK", str, o8);
        if (objK0 == aVar2) {
            return aVar2;
        }
        cVar2 = (p153q5.c) objK0;
        if (cVar2 instanceof p153q5.a) {
            h hVar2 = mainVM.f15636A;
            f fVar = f.f6174a;
            o8.f19445d = null;
            o8.f19448h = 2;
            if (hVar2.c(o8, fVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            C4.a aVar3 = mainVM.i;
            String str3 = ((p028c5.b) ((p153q5.b) cVar2).f21555a).f15119a;
            o8.f19445d = mainVM;
            o8.f19446e = (p153q5.b) cVar2;
            o8.f19448h = 3;
            if (aVar3.a(str3, o8) == aVar2) {
                return aVar2;
            }
            aVar = mainVM.f15658l;
            str2 = ((p028c5.b) ((p153q5.b) cVar2).f21555a).f15120b;
            o8.f19445d = mainVM;
            o8.f19446e = null;
            o8.f19448h = 4;
            if (aVar.a(str2, o8) == aVar2) {
                return aVar2;
            }
            hVar = mainVM.f15636A;
            gVar = g.f6175a;
            o8.f19445d = null;
            o8.f19448h = 5;
            if (hVar.c(o8, gVar) == aVar2) {
                return aVar2;
            }
        }
        return oVar;
    }

    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object g(MainVM mainVM, String str, p010a9.c cVar) {
        p101k4.P p3;
        p153q5.c cVar2;
        C4.a aVar;
        String str2;
        h hVar;
        g gVar;
        mainVM.getClass();
        if (cVar instanceof p101k4.P) {
            p3 = (p101k4.P) cVar;
            int i = p3.f19452h;
            if ((i & Integer.MIN_VALUE) != 0) {
                p3.f19452h = i - Integer.MIN_VALUE;
            } else {
                p3 = new p101k4.P(mainVM, cVar);
            }
        } else {
            p3 = new p101k4.P(mainVM, cVar);
        }
        Object objL0 = p3.f;
        Z8.a aVar2 = Z8.a.f12861d;
        int i8 = p3.f19452h;
        o oVar = o.f8422a;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        p153q5.b bVar = p3.f19450e;
                        MainVM mainVM2 = p3.f19449d;
                        l.O(objL0);
                        cVar2 = bVar;
                        mainVM = mainVM2;
                        aVar = mainVM.f15658l;
                        str2 = ((p112l5.a) ((p153q5.b) cVar2).f21555a).f19928e;
                        p3.f19449d = mainVM;
                        p3.f19450e = null;
                        p3.f19452h = 4;
                        if (aVar.a(str2, p3) == aVar2) {
                            return aVar2;
                        }
                    } else if (i8 == 4) {
                        mainVM = p3.f19449d;
                        l.O(objL0);
                    } else if (i8 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hVar = mainVM.f15636A;
                    gVar = g.f6175a;
                    p3.f19449d = null;
                    p3.f19452h = 5;
                    if (hVar.c(p3, gVar) == aVar2) {
                        return aVar2;
                    }
                }
                l.O(objL0);
            } else {
                mainVM = p3.f19449d;
                l.O(objL0);
            }
            return oVar;
        }
        l.O(objL0);
        p3.f19449d = mainVM;
        p3.f19452h = 1;
        objL0 = mainVM.f.f871a.f23190a.l0("qfdUlecBoygfiIQ7XGQzFxLVm1Qa", "YDckpRRfVYwIX4U7BfgUZReoKs8a", str, p3);
        if (objL0 == aVar2) {
            return aVar2;
        }
        cVar2 = (p153q5.c) objL0;
        if (cVar2 instanceof p153q5.a) {
            h hVar2 = mainVM.f15636A;
            f fVar = f.f6174a;
            p3.f19449d = null;
            p3.f19452h = 2;
            if (hVar2.c(p3, fVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            C4.a aVar3 = mainVM.i;
            String str3 = ((p112l5.a) ((p153q5.b) cVar2).f21555a).f19924a;
            p3.f19449d = mainVM;
            p3.f19450e = (p153q5.b) cVar2;
            p3.f19452h = 3;
            if (aVar3.a(str3, p3) == aVar2) {
                return aVar2;
            }
            aVar = mainVM.f15658l;
            str2 = ((p112l5.a) ((p153q5.b) cVar2).f21555a).f19928e;
            p3.f19449d = mainVM;
            p3.f19450e = null;
            p3.f19452h = 4;
            if (aVar.a(str2, p3) == aVar2) {
                return aVar2;
            }
            hVar = mainVM.f15636A;
            gVar = g.f6175a;
            p3.f19449d = null;
            p3.f19452h = 5;
            if (hVar.c(p3, gVar) == aVar2) {
                return aVar2;
            }
        }
        return oVar;
    }

    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object h(MainVM mainVM, String str, p010a9.c cVar) {
        p101k4.Q q4;
        p153q5.c cVar2;
        C4.a aVar;
        String str2;
        h hVar;
        g gVar;
        mainVM.getClass();
        if (cVar instanceof p101k4.Q) {
            q4 = (p101k4.Q) cVar;
            int i = q4.f19456h;
            if ((i & Integer.MIN_VALUE) != 0) {
                q4.f19456h = i - Integer.MIN_VALUE;
            } else {
                q4 = new p101k4.Q(mainVM, cVar);
            }
        } else {
            q4 = new p101k4.Q(mainVM, cVar);
        }
        Object objB0 = q4.f;
        Z8.a aVar2 = Z8.a.f12861d;
        int i8 = q4.f19456h;
        o oVar = o.f8422a;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        p153q5.b bVar = q4.f19454e;
                        MainVM mainVM2 = q4.f19453d;
                        l.O(objB0);
                        cVar2 = bVar;
                        mainVM = mainVM2;
                        aVar = mainVM.f15658l;
                        str2 = ((p112l5.a) ((p153q5.b) cVar2).f21555a).f19928e;
                        q4.f19453d = mainVM;
                        q4.f19454e = null;
                        q4.f19456h = 4;
                        if (aVar.a(str2, q4) == aVar2) {
                            return aVar2;
                        }
                    } else if (i8 == 4) {
                        mainVM = q4.f19453d;
                        l.O(objB0);
                    } else if (i8 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hVar = mainVM.f15636A;
                    gVar = g.f6175a;
                    q4.f19453d = null;
                    q4.f19456h = 5;
                    if (hVar.c(q4, gVar) == aVar2) {
                        return aVar2;
                    }
                }
                l.O(objB0);
            } else {
                mainVM = q4.f19453d;
                l.O(objB0);
            }
            return oVar;
        }
        l.O(objB0);
        q4.f19453d = mainVM;
        q4.f19456h = 1;
        objB0 = mainVM.f15652d.f1327b.f23181b.b0(str, q4);
        if (objB0 == aVar2) {
            return aVar2;
        }
        cVar2 = (p153q5.c) objB0;
        if (cVar2 instanceof p153q5.a) {
            h hVar2 = mainVM.f15636A;
            f fVar = f.f6174a;
            q4.f19453d = null;
            q4.f19456h = 2;
            if (hVar2.c(q4, fVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (!(cVar2 instanceof p153q5.b)) {
                throw new B2.e();
            }
            C4.a aVar3 = mainVM.i;
            String str3 = ((p112l5.a) ((p153q5.b) cVar2).f21555a).f19924a;
            q4.f19453d = mainVM;
            q4.f19454e = (p153q5.b) cVar2;
            q4.f19456h = 3;
            if (aVar3.a(str3, q4) == aVar2) {
                return aVar2;
            }
            aVar = mainVM.f15658l;
            str2 = ((p112l5.a) ((p153q5.b) cVar2).f21555a).f19928e;
            q4.f19453d = mainVM;
            q4.f19454e = null;
            q4.f19456h = 4;
            if (aVar.a(str2, q4) == aVar2) {
                return aVar2;
            }
            hVar = mainVM.f15636A;
            gVar = g.f6175a;
            q4.f19453d = null;
            q4.f19456h = 5;
            if (hVar.c(q4, gVar) == aVar2) {
                return aVar2;
            }
        }
        return oVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(d dVar) {
        F f;
        MainVM mainVM;
        p153q5.c cVar;
        h hVar;
        M8.b bVar;
        NotificationManager notificationManager;
        M8.h hVar2;
        h hVar3;
        M8.b bVar2;
        if (dVar instanceof F) {
            f = (F) dVar;
            int i = f.f19426g;
            if ((i & Integer.MIN_VALUE) != 0) {
                f.f19426g = i - Integer.MIN_VALUE;
            } else {
                f = new F(this, dVar);
            }
        } else {
            f = new F(this, dVar);
        }
        Object objG = f.f19425e;
        Z8.a aVar = Z8.a.f12861d;
        int i8 = f.f19426g;
        o oVar = o.f8422a;
        if (i8 == 0) {
            l.O(objG);
            M8.d dVar2 = M8.d.f6172a;
            f.f19424d = this;
            f.f19426g = 1;
            if (this.f15636A.c(f, dVar2) == aVar) {
                return aVar;
            }
            mainVM = this;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        l.O(objG);
                        return oVar;
                    }
                    if (i8 == 4) {
                        l.O(objG);
                        return oVar;
                    }
                    if (i8 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.O(objG);
                    return oVar;
                }
                mainVM = f.f19424d;
                l.O(objG);
                cVar = (p153q5.c) objG;
                if (cVar instanceof p153q5.a) {
                    hVar3 = mainVM.f15636A;
                    bVar2 = new M8.b(R.string.http_error_generic);
                    f.f19424d = null;
                    f.f19426g = 3;
                    if (hVar3.c(f, bVar2) == aVar) {
                        return aVar;
                    }
                    return oVar;
                }
                if (cVar instanceof p153q5.b) {
                    throw new B2.e();
                }
                if (((Boolean) ((p153q5.b) cVar).f21555a).booleanValue()) {
                    hVar = mainVM.f15636A;
                    bVar = new M8.b(R.string.http_error_generic);
                    f.f19424d = null;
                    f.f19426g = 5;
                    if (hVar.c(f, bVar) == aVar) {
                        return aVar;
                    }
                    return oVar;
                }
                mainVM.f15664r.getClass();
                notificationManager = TicketApplication.f;
                if (notificationManager != null) {
                    notificationManager.cancelAll();
                }
                hVar2 = M8.h.f6176a;
                f.f19424d = null;
                f.f19426g = 4;
                if (mainVM.f15636A.c(f, hVar2) == aVar) {
                    return aVar;
                }
                return oVar;
            }
            mainVM = f.f19424d;
            l.O(objG);
        }
        p169s2.e eVar = mainVM.f15653e;
        f.f19424d = mainVM;
        f.f19426g = 2;
        objG = eVar.g(f);
        if (objG == aVar) {
            return aVar;
        }
        cVar = (p153q5.c) objG;
        if (cVar instanceof p153q5.a) {
            hVar3 = mainVM.f15636A;
            bVar2 = new M8.b(R.string.http_error_generic);
            f.f19424d = null;
            f.f19426g = 3;
            if (hVar3.c(f, bVar2) == aVar) {
                return aVar;
            }
            return oVar;
        }
        if (cVar instanceof p153q5.b) {
            throw new B2.e();
        }
        if (((Boolean) ((p153q5.b) cVar).f21555a).booleanValue()) {
            hVar = mainVM.f15636A;
            bVar = new M8.b(R.string.http_error_generic);
            f.f19424d = null;
            f.f19426g = 5;
            if (hVar.c(f, bVar) == aVar) {
                return aVar;
            }
            return oVar;
        }
        mainVM.f15664r.getClass();
        notificationManager = TicketApplication.f;
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
        hVar2 = M8.h.f6176a;
        f.f19424d = null;
        f.f19426g = 4;
        if (mainVM.f15636A.c(f, hVar2) == aVar) {
            return aVar;
        }
        return oVar;
    }
}
