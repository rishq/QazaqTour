package defpackage;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import java.time.Instant;
import java.time.ZonedDateTime;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yti {
    public final gvi a;
    public final pui b;
    public final j4d c;
    public final zt9 d;
    public final NotificationManagerCompat e;
    public final kti f;
    public final AlarmManager g;
    public final hz0 h;
    public final to6 i;
    public final Context j;
    public final ofy k;
    public y1x l;
    public final v2y m;
    public final v2y n;

    public yti(gvi gviVar, pui puiVar, j4d j4dVar, zt9 zt9Var, NotificationManagerCompat notificationManagerCompat, kti ktiVar, AlarmManager alarmManager, hz0 hz0Var, to6 to6Var, Context context, ofy ofyVar) {
        gviVar.getClass();
        j4dVar.getClass();
        notificationManagerCompat.getClass();
        ktiVar.getClass();
        alarmManager.getClass();
        hz0Var.getClass();
        to6Var.getClass();
        ofyVar.getClass();
        this.a = gviVar;
        this.b = puiVar;
        this.c = j4dVar;
        this.d = zt9Var;
        this.e = notificationManagerCompat;
        this.f = ktiVar;
        this.g = alarmManager;
        this.h = hz0Var;
        this.i = to6Var;
        this.j = context;
        this.k = ofyVar;
        final byte b = 0;
        this.m = myh.b(new Function0(this) { // from class: mti
            public final /* synthetic */ yti c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jA;
                byte b2 = b;
                yti ytiVar = this.c;
                switch (b2) {
                    case 0:
                        jA = ytiVar.c.a("lifeline_notification_approaching_end_minutes_android");
                        break;
                    default:
                        jA = ytiVar.c.a("lifeline_notification_overdue_minutes_android");
                        break;
                }
                return Long.valueOf(jA);
            }
        });
        final byte b2 = 1;
        this.n = myh.b(new Function0(this) { // from class: mti
            public final /* synthetic */ yti c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jA;
                byte b3 = b2;
                yti ytiVar = this.c;
                switch (b3) {
                    case 0:
                        jA = ytiVar.c.a("lifeline_notification_approaching_end_minutes_android");
                        break;
                    default:
                        jA = ytiVar.c.a("lifeline_notification_overdue_minutes_android");
                        break;
                }
                return Long.valueOf(jA);
            }
        });
        NotificationChannel notificationChannel = new NotificationChannel("live_share_notification_channel", ktiVar.a.getString(R.string.live_share_notification_channel_name), 4);
        notificationChannel.setVibrationPattern(ktiVar.b);
        notificationChannel.enableVibration(true);
        notificationChannel.enableLights(true);
        notificationManagerCompat.createNotificationChannel(notificationChannel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(jri jriVar, yk6 yk6Var) {
        xti xtiVar;
        ZonedDateTime zonedDateTimeC;
        ZonedDateTime zonedDateTime;
        if (yk6Var instanceof xti) {
            xtiVar = (xti) yk6Var;
            int i = xtiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xtiVar.k = i - Level.ALL_INT;
            } else {
                xtiVar = new xti(this, yk6Var);
            }
        } else {
            xtiVar = new xti(this, yk6Var);
        }
        Object obj = xtiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xtiVar.k;
        v2y v2yVar = this.m;
        kti ktiVar = this.f;
        AlarmManager alarmManager = this.g;
        ofy ofyVar = this.k;
        if (i2 == 0) {
            hzg.W(obj);
            alarmManager.cancel(ktiVar.c());
            zonedDateTimeC = lti.c(jriVar);
            if (zonedDateTimeC == null) {
                tfj.k(ofyVar.a(), "LiveShareNotificationManager", "Cannot schedule notification for null end time", null, null, null, 28);
            } else if (lti.a(jriVar, ((Number) v2yVar.getValue()).longValue())) {
                long jE = jriVar.e();
                xtiVar.h = zonedDateTimeC;
                xtiVar.k = 1;
                Object objB = this.b.b(jE, xtiVar);
                if (objB == vo6Var) {
                    return vo6Var;
                }
                zonedDateTime = zonedDateTimeC;
                obj = objB;
            } else {
                tfj.b(ofyVar.a(), "LiveShareNotificationManager", "Scheduling overdue notification", null, 12);
                Instant instant = zonedDateTimeC.plusMinutes(((Number) this.n.getValue()).longValue()).toInstant();
                instant.getClass();
                alarmManager.setAndAllowWhileIdle(0, instant.toEpochMilli(), ktiVar.c());
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zonedDateTime = xtiVar.h;
        hzg.W(obj);
        if (((Boolean) obj).booleanValue()) {
            zonedDateTimeC = zonedDateTime;
            tfj.b(ofyVar.a(), "LiveShareNotificationManager", "Scheduling overdue notification", null, 12);
            Instant instant2 = zonedDateTimeC.plusMinutes(((Number) this.n.getValue()).longValue()).toInstant();
            instant2.getClass();
            alarmManager.setAndAllowWhileIdle(0, instant2.toEpochMilli(), ktiVar.c());
        } else {
            tfj.b(ofyVar.a(), "LiveShareNotificationManager", "Scheduling approaching end notification", null, 12);
            Instant instant3 = zonedDateTime.minusMinutes(((Number) v2yVar.getValue()).longValue()).toInstant();
            instant3.getClass();
            alarmManager.setAndAllowWhileIdle(0, instant3.toEpochMilli(), ktiVar.c());
        }
        return Unit.a;
    }
}
