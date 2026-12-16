package cu.xetid.ticket;

import S3.a;
import S8.b;
import V8.o;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import dagger.hilt.android.internal.managers.f;
import p056f6.C1046j0;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class TicketApplication extends Application implements b {
    public static NotificationManager f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15673d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f15674e = new f(new a(this));

    public final void a() {
        if (!this.f15673d) {
            this.f15673d = true;
        }
        super.onCreate();
    }

    @Override // S8.b
    public final Object c() {
        return this.f15674e.c();
    }

    @Override // android.app.Application
    public final void onCreate() {
        a();
        Thread.setDefaultUncaughtExceptionHandler(new p145p6.a(this, new C1046j0(22)));
        Object systemService = getSystemService("notification");
        k.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        f = notificationManager;
        System.out.println((Object) "createNotificationChannel");
        if (Build.VERSION.SDK_INT >= 26) {
            F8.a.v();
            notificationManager.createNotificationChannelGroup(F8.a.b(getString(R.string.app_name)));
            String string = getString(R.string.base_notifications_default);
            k.e(string, "getString(...)");
            F8.a.f();
            NotificationChannel notificationChannelU = F8.a.u(string);
            notificationChannelU.enableLights(true);
            notificationChannelU.setLightColor(-16776961);
            notificationChannelU.enableVibration(true);
            notificationChannelU.setGroup("agencia-citas_notify_service_group_id");
            String string2 = getString(R.string.base_publicity);
            k.e(string2, "getString(...)");
            F8.a.f();
            NotificationChannel notificationChannelX = F8.a.x(string2);
            notificationChannelX.enableLights(true);
            notificationChannelX.setLightColor(-256);
            notificationChannelX.enableVibration(false);
            notificationChannelX.setGroup("agencia-citas_notify_service_group_id");
            String string3 = getString(R.string.base_suggestion);
            k.e(string3, "getString(...)");
            F8.a.f();
            NotificationChannel notificationChannelA = F8.a.a(string3);
            notificationChannelA.enableLights(true);
            notificationChannelA.setLightColor(-16711936);
            notificationChannelA.enableVibration(true);
            notificationChannelA.setGroup("agencia-citas_notify_service_group_id");
            String string4 = getString(R.string.base_notifications_service);
            k.e(string4, "getString(...)");
            String string5 = getString(R.string.base_notifications_service_description);
            k.e(string5, "getString(...)");
            F8.a.f();
            NotificationChannel notificationChannelZ = F8.a.z(string4);
            notificationChannelZ.enableLights(true);
            notificationChannelZ.setLightColor(-16711936);
            notificationChannelZ.enableVibration(true);
            notificationChannelZ.setDescription(string5);
            notificationChannelZ.setGroup("agencia-citas_notify_service_group_id");
            notificationManager.createNotificationChannels(o.g0(notificationChannelU, notificationChannelX, notificationChannelA, notificationChannelZ));
        }
    }
}
