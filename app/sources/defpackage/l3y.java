package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import android.util.Log;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l3y {
    public static void a(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException e) {
            tgj tgjVarD = tgj.d();
            String str = SystemForegroundService.g;
            if (tgjVarD.a <= 5) {
                Log.w(str, "Unable to start foreground service", e);
            }
        } catch (SecurityException e2) {
            tgj tgjVarD2 = tgj.d();
            String str2 = SystemForegroundService.g;
            if (tgjVarD2.a <= 5) {
                Log.w(str2, "Unable to start foreground service", e2);
            }
        }
    }
}
