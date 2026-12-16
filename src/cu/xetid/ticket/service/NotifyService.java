package cu.xetid.ticket.service;

import J8.a;
import S8.b;
import V8.B;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import dagger.hilt.android.internal.managers.i;
import java.util.Timer;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class NotifyService extends Service implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i f16081d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Timer f16083g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f16082e = new Object();
    public boolean f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16084h = "Ticket";
    public final String i = "Servicio ejecutandose ...";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16085j = 56095662;

    public final void a() {
        if (!this.f) {
            this.f = true;
            ((J8.b) c()).getClass();
        }
        super.onCreate();
    }

    @Override // S8.b
    public final Object c() {
        if (this.f16081d == null) {
            synchronized (this.f16082e) {
                try {
                    if (this.f16081d == null) {
                        this.f16081d = new i(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f16081d.c();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        a();
        Context applicationContext = getApplicationContext();
        k.e(applicationContext, "getApplicationContext(...)");
        startForeground(this.f16085j, B.N(applicationContext, this.f16084h, this.i, null).a());
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Timer timer = this.f16083g;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i8) {
        Timer timer = new Timer();
        this.f16083g = timer;
        timer.schedule(new a(), 0L, 30000L);
        return 1;
    }
}
