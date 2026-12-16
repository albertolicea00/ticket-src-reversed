package cu.xetid.ticket.core.database;

import V8.w;
import V8.x;
import V8.y;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n4.e;
import n4.f;
import n4.l;
import n4.m;
import n4.n;
import p053f2.c;
import p080i2.h;
import p080i2.i;
import p080i2.o;
import p080i2.u;
import p086i9.k;
import p109l2.a;
import p120m2.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class KRoomDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f15675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f15676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f15677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f15678d;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f15680g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f15683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f15684l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f15679e = d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f15681h = new LinkedHashMap();
    public final ReentrantReadWriteLock i = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThreadLocal f15682j = new ThreadLocal();

    public KRoomDatabase() {
        Map mapSynchronizedMap = DesugarCollections.synchronizedMap(new LinkedHashMap());
        k.e(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f15683k = mapSynchronizedMap;
        this.f15684l = new LinkedHashMap();
    }

    public static Object t(Class cls, a aVar) {
        if (cls.isInstance(aVar)) {
            return aVar;
        }
        if (aVar instanceof i) {
            return t(cls, ((i) aVar).b());
        }
        return null;
    }

    public final void a() {
        if (!this.f && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!g().E().m() && this.f15682j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void c() {
        a();
        a();
        b bVarE = g().E();
        this.f15679e.d(bVarE);
        if (bVarE.o()) {
            bVarE.d();
        } else {
            bVarE.b();
        }
    }

    public abstract o d();

    public abstract a e(h hVar);

    public List f(LinkedHashMap linkedHashMap) {
        k.f(linkedHashMap, "autoMigrationSpecs");
        return w.f10723d;
    }

    public final a g() {
        a aVar = this.f15678d;
        if (aVar != null) {
            return aVar;
        }
        k.j("internalOpenHelper");
        throw null;
    }

    public Set h() {
        return y.f10725d;
    }

    public Map i() {
        return x.f10724d;
    }

    public final void j() {
        g().E().k();
        if (g().E().m()) {
            return;
        }
        o oVar = this.f15679e;
        if (oVar.f.compareAndSet(false, true)) {
            c cVar = oVar.f17859a.f15676b;
            if (cVar != null) {
                cVar.execute(oVar.f17869m);
            } else {
                k.j("internalQueryExecutor");
                throw null;
            }
        }
    }

    public final boolean k() {
        b bVar = this.f15675a;
        return bVar != null && bVar.f20224d.isOpen();
    }

    public abstract e l();

    public abstract f m();

    public abstract n4.h n();

    public abstract l o();

    public abstract m p();

    public abstract n q();

    public final Cursor r(p109l2.c cVar, CancellationSignal cancellationSignal) {
        k.f(cVar, "query");
        a();
        b();
        if (cancellationSignal == null) {
            return g().E().s(cVar);
        }
        b bVarE = g().E();
        bVarE.getClass();
        k.f(cVar, "query");
        String strD = cVar.d();
        String[] strArr = b.f20223e;
        k.c(cancellationSignal);
        p120m2.a aVar = new p120m2.a(cVar, 0);
        SQLiteDatabase sQLiteDatabase = bVarE.f20224d;
        k.f(sQLiteDatabase, "sQLiteDatabase");
        k.f(strD, "sql");
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(aVar, strD, strArr, null, cancellationSignal);
        k.e(cursorRawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return cursorRawQueryWithFactory;
    }

    public final void s() {
        g().E().w();
    }
}
