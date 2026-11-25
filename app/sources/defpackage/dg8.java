package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationManagerCompat;
import java.util.Collection;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dg8 implements b9n {
    public static final long e;
    public final NotificationManagerCompat a;
    public final Context b;
    public final to6 c;
    public final uqh d;

    static {
        vu9 vu9Var = wu9.c;
        e = bb20.G0(1, cv9.SECONDS);
    }

    public dg8(NotificationManagerCompat notificationManagerCompat, Context context, to6 to6Var, io6 io6Var) {
        this.a = notificationManagerCompat;
        this.b = context;
        this.c = to6Var;
        jv1 jv1Var = new jv1(2, this, dg8.class, "showNotification", "showNotification(ILandroid/app/Notification;)V", 0, (byte) 17);
        this.d = new uqh(1, e, io6Var, new cpg((byte) 14), jv1Var);
        NotificationChannel notificationChannel = new NotificationChannel("debug", "Debug", 3);
        notificationChannel.setLightColor(-16711936);
        notificationChannel.setLockscreenVisibility(0);
        notificationManagerCompat.createNotificationChannel(notificationChannel);
    }

    @Override // defpackage.b9n
    public final String a() {
        return "debug";
    }

    @Override // defpackage.b9n
    public final void b(int i, Notification notification) {
        notification.getClass();
        ln1.f0(this.c, null, null, new x72(i, (Object) this, (Object) notification, (Continuation) null, (byte) 4), 3);
    }

    @Override // defpackage.b9n
    public final String c() {
        return "DEBUG_GROUP";
    }

    @Override // defpackage.b9n
    public final void d(int i) {
        ln1.f0(this.c, null, null, new cq7(this, i, null, (byte) 1), 3);
        NotificationManagerCompat notificationManagerCompat = this.a;
        notificationManagerCompat.cancel(i);
        if (e() < 2) {
            notificationManagerCompat.cancel(2222);
        }
    }

    public final int e() {
        List<StatusBarNotification> activeNotifications = this.a.getActiveNotifications();
        activeNotifications.getClass();
        List<StatusBarNotification> list = activeNotifications;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (StatusBarNotification statusBarNotification : list) {
            if (Intrinsics.f(statusBarNotification.getNotification().getGroup(), "DEBUG_GROUP") && statusBarNotification.getId() != 2222 && (i = i + 1) < 0) {
                iz4.o();
                throw null;
            }
        }
        return i;
    }
}
