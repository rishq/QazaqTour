package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.tgj;
import defpackage.y830;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = tgj.f("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        tgj.d().a(a, "Received intent " + intent);
        try {
            y830 y830VarD = y830.d(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            y830VarD.getClass();
            synchronized (y830.m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = y830VarD.i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    y830VarD.i = pendingResultGoAsync;
                    if (y830VarD.h) {
                        pendingResultGoAsync.finish();
                        y830VarD.i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e) {
            tgj.d().c(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
