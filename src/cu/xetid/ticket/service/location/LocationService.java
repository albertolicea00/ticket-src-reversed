package cu.xetid.ticket.service.location;

import K.w;
import K8.a;
import K8.e;
import S8.b;
import V8.B;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.IBinder;
import cu.xetid.ticket.MainActivity;
import dagger.hilt.android.internal.managers.i;
import java.util.Timer;
import p101k4.C1280g;
import p180t4.k;

/* JADX INFO: loaded from: classes.dex */
public final class LocationService extends Service implements b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Location f16086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final w f16087m = new w(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i f16088d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f16090g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p225y1.k f16092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Timer f16093k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f16089e = new Object();
    public boolean f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16091h = 12348765;
    public final int i = 59983968;

    public final void a() {
        if (!this.f) {
            this.f = true;
            this.f16090g = (k) ((C1280g) ((e) c())).f19483a.f19562u0.get();
        }
        super.onCreate();
    }

    @Override // S8.b
    public final Object c() {
        if (this.f16088d == null) {
            synchronized (this.f16089e) {
                try {
                    if (this.f16088d == null) {
                        this.f16088d = new i(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f16088d.c();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        p086i9.k.f(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        a();
        Context applicationContext = getApplicationContext();
        p086i9.k.e(applicationContext, "getApplicationContext(...)");
        Context applicationContext2 = getApplicationContext();
        p086i9.k.e(applicationContext2, "getApplicationContext(...)");
        Intent intent = new Intent(applicationContext2, (Class<?>) MainActivity.class);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setAction("android.intent.action.MAIN");
        intent.setFlags(603979776);
        PendingIntent activity = PendingIntent.getActivity(applicationContext2, this.i, intent, 67108864);
        p086i9.k.e(activity, "getActivity(...)");
        p225y1.k kVarN = B.N(applicationContext, "TICKET", "Localizacion ejecutandose…", activity);
        this.f16092j = kVarN;
        startForeground(this.f16091h, kVarN.a());
    }

    @Override // android.app.Service
    public final void onDestroy() {
        LocationManager locationManager;
        super.onDestroy();
        if (this.f16092j != null) {
            stopForeground(true);
        }
        w wVar = f16087m;
        a aVar = (a) wVar.f;
        if (aVar != null && (locationManager = (LocationManager) wVar.f4297e) != null) {
            locationManager.removeUpdates(aVar);
        }
        Timer timer = this.f16093k;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i8) {
        p086i9.k.f(intent, "intent");
        this.f16093k = new Timer();
        w wVar = f16087m;
        Context applicationContext = getApplicationContext();
        p086i9.k.e(applicationContext, "getApplicationContext(...)");
        A2.a aVar = new A2.a(this, 20);
        Object systemService = applicationContext.getSystemService("location");
        p086i9.k.d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        wVar.f4297e = locationManager;
        a aVar2 = new a(aVar);
        wVar.f = aVar2;
        locationManager.requestLocationUpdates("gps", 10000, 0, aVar2);
        return 1;
    }
}
