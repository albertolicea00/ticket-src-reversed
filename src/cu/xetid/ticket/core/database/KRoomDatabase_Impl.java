package cu.xetid.ticket.core.database;

import A1.d;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n4.e;
import n4.f;
import n4.h;
import n4.l;
import n4.m;
import n4.n;
import p080i2.o;
import p086i9.k;
import p109l2.a;
import p117m.C1303f;
import p120m2.g;

/* JADX INFO: loaded from: classes.dex */
public final class KRoomDatabase_Impl extends KRoomDatabase {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile n f15685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile f f15686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile h f15687o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile e f15688p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile m f15689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile l f15690r;

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final o d() {
        return new o(this, new HashMap(0), new HashMap(0), "provinces", "municipalities", "notifications", "location", "products", "pending_payments");
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final a e(p080i2.h hVar) {
        d dVar = new d(hVar, new C1303f(this, 2));
        Context context = (Context) hVar.f17847b;
        k.f(context, "context");
        return new g(context, "data.db", dVar);
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final List f(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final Set h() {
        return new HashSet();
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final Map i() {
        HashMap map = new HashMap();
        map.put(n.class, Collections.emptyList());
        map.put(f.class, Collections.emptyList());
        map.put(h.class, Collections.emptyList());
        map.put(e.class, Collections.emptyList());
        map.put(m.class, Collections.emptyList());
        map.put(l.class, Collections.emptyList());
        return map;
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final e l() {
        e eVar;
        if (this.f15688p != null) {
            return this.f15688p;
        }
        synchronized (this) {
            try {
                if (this.f15688p == null) {
                    this.f15688p = new e(this);
                }
                eVar = this.f15688p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final f m() {
        f fVar;
        if (this.f15686n != null) {
            return this.f15686n;
        }
        synchronized (this) {
            try {
                if (this.f15686n == null) {
                    this.f15686n = new f(this);
                }
                fVar = this.f15686n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final h n() {
        h hVar;
        if (this.f15687o != null) {
            return this.f15687o;
        }
        synchronized (this) {
            try {
                if (this.f15687o == null) {
                    this.f15687o = new h(this);
                }
                hVar = this.f15687o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final l o() {
        l lVar;
        if (this.f15690r != null) {
            return this.f15690r;
        }
        synchronized (this) {
            try {
                if (this.f15690r == null) {
                    this.f15690r = new l(this);
                }
                lVar = this.f15690r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final m p() {
        m mVar;
        if (this.f15689q != null) {
            return this.f15689q;
        }
        synchronized (this) {
            try {
                if (this.f15689q == null) {
                    this.f15689q = new m(this);
                }
                mVar = this.f15689q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    @Override // cu.xetid.ticket.core.database.KRoomDatabase
    public final n q() {
        n nVar;
        if (this.f15685m != null) {
            return this.f15685m;
        }
        synchronized (this) {
            try {
                if (this.f15685m == null) {
                    this.f15685m = new n(this);
                }
                nVar = this.f15685m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }
}
