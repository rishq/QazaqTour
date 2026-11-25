package defpackage;

import android.app.Notification;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cud {
    public final int a;
    public final int b;
    public final Notification c;

    public cud(int i, Notification notification, int i2) {
        this.a = i;
        this.c = notification;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cud.class != obj.getClass()) {
            return false;
        }
        cud cudVar = (cud) obj;
        if (this.a == cudVar.a && this.b == cudVar.b) {
            return this.c.equals(cudVar.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (((this.a * 31) + this.b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.c + CoreConstants.CURLY_RIGHT;
    }
}
