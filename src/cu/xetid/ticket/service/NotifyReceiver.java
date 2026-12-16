package cu.xetid.ticket.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class NotifyReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context != null) {
            String action = intent != null ? intent.getAction() : null;
            if (action == null || action.hashCode() != 798292259) {
                return;
            }
            action.equals("android.intent.action.BOOT_COMPLETED");
        }
    }
}
