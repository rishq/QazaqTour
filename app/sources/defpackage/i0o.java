package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ComponentTracker;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.track.service.TrackRecorderService;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i0o implements ho8 {
    public static final long[] k = {60000, 120000, 300000, ComponentTracker.DEFAULT_TIMEOUT, CoreConstants.MILLIS_IN_ONE_HOUR, 18000000};
    public final TrackRecorderService b;
    public final io6 c;
    public final zt9 d;
    public final qim e;
    public final yif f;
    public final mum g;
    public final g0r h;
    public final xzn i;
    public final cez j;

    public i0o(TrackRecorderService trackRecorderService, io6 io6Var, zt9 zt9Var, qim qimVar, yif yifVar, mum mumVar, g0r g0rVar, xzn xznVar, cez cezVar) {
        io6Var.getClass();
        zt9Var.getClass();
        qimVar.getClass();
        yifVar.getClass();
        mumVar.getClass();
        g0rVar.getClass();
        xznVar.getClass();
        this.b = trackRecorderService;
        this.c = io6Var;
        this.d = zt9Var;
        this.e = qimVar;
        this.f = yifVar;
        this.g = mumVar;
        this.h = g0rVar;
        this.i = xznVar;
        this.j = cezVar;
    }

    public final void a(Intent intent) {
        if (intent != null && intent.getIntExtra("CONTROL_TYPE", -1) == 10) {
            y.e("OffTrackNotificationLifecycleObserver", "Suppressing off track notification for remainder of recording");
            String strZ = s39.z("Recorder_Action");
            HashMap map = new HashMap();
            String strK = fbu.k("action_type", map, "suppress_off_track", strZ);
            HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.put(s39.z("source"), "notification");
            uq50.e0(new s39(strK, map2));
            fti.V();
            this.h.h("SUPPRESS_OFF_TRACK_FOR_RECORDING", true);
            d();
            this.i.a(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        d0o d0oVar;
        int i;
        int i2;
        if (yk6Var instanceof d0o) {
            d0oVar = (d0o) yk6Var;
            int i3 = d0oVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                d0oVar.l = i3 - Level.ALL_INT;
            } else {
                d0oVar = new d0o(this, yk6Var);
            }
        } else {
            d0oVar = new d0o(this, yk6Var);
        }
        Object obj = d0oVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = d0oVar.l;
        boolean z = false;
        if (i4 == 0) {
            hzg.W(obj);
            int i5 = (this.h.a.getBoolean("SUPPRESS_OFF_TRACK_FOR_RECORDING", false) || !this.g.a()) ? 0 : 1;
            int i6 = !((Boolean) this.e.a().b.getValue()).booleanValue() ? 1 : 0;
            age ageVar = age.b;
            d0oVar.h = i5;
            d0oVar.i = i6;
            d0oVar.l = 1;
            Object objB = ((zif) this.f).b(ageVar, d0oVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            i = i5;
            obj = objB;
            i2 = i6;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = d0oVar.i;
            i = d0oVar.h;
            hzg.W(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (i == 0) {
            y.e("OffTrackNotificationLifecycleObserver", "Suppressing off route alert for user preference");
        } else if (i2 == 0) {
            y.e("OffTrackNotificationLifecycleObserver", "Suppressing off route alert for session dismiss");
        } else if (!zBooleanValue) {
            y.e("OffTrackNotificationLifecycleObserver", "Suppressing off route alert for non-pro user");
        }
        if (i != 0 && i2 != 0 && zBooleanValue) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(long j, h40 h40Var, vie vieVar, Continuation continuation) {
        h0o h0oVar;
        h40 h40Var2;
        Object objB;
        vie vieVar2;
        long j2;
        if (continuation instanceof h0o) {
            h0oVar = (h0o) continuation;
            int i = h0oVar.m;
            if ((i & Level.ALL_INT) != 0) {
                h0oVar.m = i - Level.ALL_INT;
            } else {
                h0oVar = new h0o(this, continuation);
            }
        } else {
            h0oVar = new h0o(this, continuation);
        }
        Object obj = h0oVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = h0oVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            h40Var2 = h40Var;
            h0oVar.i = h40Var2;
            h0oVar.j = vieVar;
            h0oVar.h = j;
            h0oVar.m = 1;
            objB = b(h0oVar);
            if (objB == obj2) {
                return obj2;
            }
            vieVar2 = vieVar;
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = h0oVar.h;
            vieVar2 = h0oVar.j;
            h40 h40Var3 = h0oVar.i;
            hzg.W(obj);
            objB = obj;
            h40Var2 = h40Var3;
        }
        if (!((Boolean) objB).booleanValue()) {
            return Unit.a;
        }
        this.j.invoke();
        this.i.a(true);
        if (!((Boolean) this.e.b().b.getValue()).booleanValue()) {
            y.e("OffTrackNotificationLifecycleObserver", "showOffTrackNotification");
            fti.U(j2, h40Var2, vieVar2);
            y.e("OffTrackNotificationLifecycleObserver", "buildNotificationChannel");
            TrackRecorderService trackRecorderService = this.b;
            String string = trackRecorderService.getResources().getString(R.string.off_track_buzz_notification_channel_name);
            string.getClass();
            String string2 = trackRecorderService.getResources().getString(R.string.off_track_buzz_notification_channel_description);
            string2.getClass();
            NotificationChannel notificationChannel = new NotificationChannel("offTrackChannel", string, 4);
            notificationChannel.enableVibration(true);
            notificationChannel.setDescription(string2);
            ((NotificationManager) trackRecorderService.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
            int i3 = NavigatorActivity.K;
            PendingIntent activity = PendingIntent.getActivity(trackRecorderService, 0, vo5.e(trackRecorderService, null, null, null, null, null, null, null, 254), 201326592);
            PendingIntent pendingIntentA = cb60.A(trackRecorderService);
            d8n d8nVar = new d8n(trackRecorderService, "offTrackChannel");
            d8nVar.v(R.drawable.qazaqtour_notification_icon);
            d8nVar.k(trackRecorderService.getResources().getString(R.string.off_route_alert_title));
            d8nVar.j(trackRecorderService.getResources().getString(R.string.off_route_alert_body));
            d8nVar.i(activity);
            d8nVar.s(1);
            d8nVar.b(new z7n(0, trackRecorderService.getString(R.string.suppress_off_track_notification_recording), pendingIntentA));
            d8nVar.f(true);
            Notification notificationC = d8nVar.c();
            notificationC.getClass();
            NotificationManagerCompat.from(trackRecorderService).notify(6662, notificationC);
        }
        return Unit.a;
    }

    public final void d() {
        y.e("OffTrackNotificationLifecycleObserver", "removeNotification");
        NotificationManagerCompat.from(this.b).cancel(6662);
    }

    @Override // defpackage.ho8
    public final void h6(l8i l8iVar) {
        l8iVar.getClass();
        ln1.f0(vbh.B(l8iVar.getLifecycle()), this.c, null, new ra0((Object) this, (Continuation) null, (byte) 10), 2);
    }

    @Override // defpackage.ho8
    public final void onDestroy(l8i l8iVar) {
        this.e.c(false);
        d();
        this.i.a(false);
    }
}
