package cu.xetid.ticket;

import A7.y;
import B9.n;
import G9.A;
import H6.c;
import P8.a;
import P8.f;
import S8.b;
import X1.C0702n;
import X1.C0703o;
import X1.C0707t;
import X1.P;
import Z9.C0774o;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.google.gson.Gson;
import dagger.hilt.android.internal.managers.g;
import java.util.concurrent.atomic.AtomicReference;
import p011b.I;
import p011b.J;
import p011b.k;
import p011b.m;
import p011b.o;
import p011b.p;
import p011b.q;
import p011b.r;
import p011b.s;
import p070h.C1079j;
import p086i9.e;
import p086i9.x;
import p101k4.C;
import p101k4.C1277d;
import p101k4.C1294v;
import p101k4.E;
import p102k5.d;
import w9.AbstractC1712z;
import w9.G;
import w9.p0;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends k implements b {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final /* synthetic */ int f15630C = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final A f15632B;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g f15633x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile dagger.hilt.android.internal.managers.b f15634y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Object f15635z = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f15631A = false;

    public MainActivity() {
        l(new C1079j(this, 1));
        C c10 = new C(this, 0);
        e eVarA = x.a(MainVM.class);
        C c11 = new C(this, 1);
        C c12 = new C(this, 2);
        A a10 = new A();
        a10.f2667e = eVarA;
        a10.f2666d = c11;
        a10.f = c10;
        a10.f2668g = c12;
        this.f15632B = a10;
    }

    @Override // S8.b
    public final Object c() {
        return o().c();
    }

    @Override // p011b.k, X1.InterfaceC0696h
    public final P e() {
        P pE = super.e();
        C1277d c1277d = (C1277d) ((a) p007a6.b.H(a.class, this));
        T8.b bVarA = c1277d.a();
        C0774o c0774o = new C0774o(c1277d.f19478a, c1277d.f19479b, false, 21);
        pE.getClass();
        return new f(bVarA, pE, c0774o);
    }

    public final dagger.hilt.android.internal.managers.b o() {
        if (this.f15634y == null) {
            synchronized (this.f15635z) {
                try {
                    if (this.f15634y == null) {
                        this.f15634y = new dagger.hilt.android.internal.managers.b(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f15634y;
    }

    @Override // p011b.k, p225y1.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C0703o c0703o;
        p020b8.b oVar;
        int i = 26;
        q(bundle);
        C0707t c0707t = this.f26067d;
        p086i9.k.f(c0707t, "<this>");
        loop0: while (true) {
            AtomicReference atomicReference = (AtomicReference) c0707t.f6217e;
            c0703o = (C0703o) atomicReference.get();
            if (c0703o != null) {
                break;
            }
            p0 p0VarD = AbstractC1712z.d();
            D9.e eVar = G.f25475a;
            c0703o = new C0703o(c0707t, c.E(p0VarD, n.f1035a.i));
            do {
                if (atomicReference.compareAndSet(null, c0703o)) {
                    D9.e eVar2 = G.f25475a;
                    AbstractC1712z.u(c0703o, n.f1035a.i, null, new C0702n(c0703o, null), 2);
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        AbstractC1712z.u(c0703o, null, null, new C1294v(this, null), 3);
        int i8 = Build.VERSION.SDK_INT;
        (i8 >= 31 ? new G1.c(this) : new A2.a(this, 7)).E();
        int i10 = m.f14653a;
        I i11 = I.f14605d;
        J j10 = new J(0, 0, i11);
        J j11 = new J(m.f14653a, m.f14654b, i11);
        View decorView = getWindow().getDecorView();
        p086i9.k.e(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        p086i9.k.e(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) i11.invoke(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        p086i9.k.e(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) i11.invoke(resources2)).booleanValue();
        p011b.n nVar = m.f14655c;
        p020b8.b bVar = nVar;
        if (nVar == null) {
            if (i8 >= 30) {
                oVar = new s();
            } else if (i8 >= 29) {
                oVar = new r();
            } else if (i8 >= 28) {
                oVar = new q();
            } else if (i8 >= 26) {
                oVar = new p();
            } else if (i8 >= 23) {
                oVar = new o();
            } else {
                p011b.n nVar2 = new p011b.n();
                m.f14655c = nVar2;
                oVar = nVar2;
            }
            bVar = oVar;
        }
        Window window = getWindow();
        p086i9.k.e(window, "window");
        bVar.T(j10, j11, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        p086i9.k.e(window2, "window");
        bVar.t(window2);
        p022c.e.a(this, new i0.a(new y(this, i), true, -1553988124));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        g gVar = this.f15633x;
        if (gVar != null) {
            gVar.f16646a = null;
        }
    }

    @Override // p011b.k, android.app.Activity
    public final void onNewIntent(Intent intent) {
        d dVar;
        p086i9.k.f(intent, "intent");
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("Notification_Extra");
        Gson gson = M8.a.f6169a;
        if (stringExtra != null) {
            Object objFromJson = new Gson().fromJson(stringExtra, (Class<Object>) p154q6.c.class);
            p086i9.k.e(objFromJson, "fromJson(...)");
            p154q6.c cVar = (p154q6.c) objFromJson;
            String strB = cVar.b();
            p154q6.d dVarC = cVar.c();
            dVar = new d(strB, dVarC != null ? new p102k5.c(dVarC.a(), dVarC.b()) : null, cVar.a(), cVar.d(), cVar.f(), cVar.e());
        } else {
            dVar = null;
        }
        MainVM mainVMP = p();
        AbstractC1712z.u(X1.J.i(mainVMP), null, null, new E(mainVMP, dVar, null), 3);
    }

    public final MainVM p() {
        return (MainVM) this.f15632B.getValue();
    }

    public final void q(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof b) {
            g gVarD = o().d();
            this.f15633x = gVarD;
            if (gVarD.f16646a == null) {
                gVarD.f16646a = f();
            }
        }
    }
}
