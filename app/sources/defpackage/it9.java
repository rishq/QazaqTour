package defpackage;

import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationManagerCompat;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class it9 {
    public final Context a;
    public final lj4 b;
    public final hn c;
    public final hz0 d;
    public final NotificationManagerCompat e;
    public boolean f;
    public vie g;

    public it9(Context context, lj4 lj4Var, hn hnVar, hz0 hz0Var) {
        hnVar.getClass();
        hz0Var.getClass();
        this.a = context;
        this.b = lj4Var;
        this.c = hnVar;
        this.d = hz0Var;
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
        notificationManagerCompatFrom.getClass();
        this.e = notificationManagerCompatFrom;
        String string = context.getString(R.string.drive_off_notification_channel_name);
        string.getClass();
        NotificationChannel notificationChannel = new NotificationChannel("drive_off_notification_channel", string, 2);
        notificationChannel.enableVibration(false);
        String string2 = context.getString(R.string.drive_off_notification_channel_description);
        string2.getClass();
        notificationChannel.setDescription(string2);
        notificationManagerCompatFrom.createNotificationChannel(notificationChannel);
    }

    public final void a() {
        this.f = false;
    }

    public final void b(dez dezVar) {
        long jQ;
        g40 g40Var;
        if (this.f || dezVar.getTrackRecorderStatus() != eez.RECORDING) {
            return;
        }
        sdz stats = dezVar.getStats();
        double distanceTotal = stats != null ? stats.getDistanceTotal() : 0.0d;
        udz location = dezVar.getLocation();
        vie start = location != null ? location.getStart() : null;
        vie vieVar = this.g;
        boolean z = start != null && vieVar != null && distanceTotal >= 1609.34d && new xih(vieVar.b(start)).c() < 50.0d;
        tfj.b(this.b.a.a(), "CheckDriveOffUseCase", d6e.p("Is Drive Off: ", z), null, 12);
        this.f = z;
        if (z) {
            h40 h40Var = dezVar.getB40.PRESENTATION_TYPE_MAP java.lang.String();
            Long lValueOf = (h40Var == null || (g40Var = h40Var.e) == null) ? null : Long.valueOf(g40Var.a);
            sdz stats2 = dezVar.getStats();
            ArrayList arrayList = new ArrayList();
            in inVar = (in) this.c;
            inVar.getClass();
            int i = HomepageActivity.O1;
            ezf ezfVar = ezf.Default;
            ezfVar.getClass();
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) HomepageActivity.class);
            intent.putExtra("HomepageLauncherOriginKey", ezfVar.ordinal());
            arrayList.add(intent);
            arrayList.add(inVar.a(context, null, null));
            if (arrayList.isEmpty()) {
                k530.f("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            PendingIntent activities = PendingIntent.getActivities(context, 5774, intentArr, 201326592, null);
            d8n d8nVar = new d8n(context, "drive_off_notification_channel");
            d8nVar.e = d8n.e(context.getText(R.string.drive_off_crop_notification_title));
            d8nVar.f = d8n.e(context.getText(R.string.drive_off_crop_notification_message_emoji));
            d8nVar.G.icon = R.drawable.alltrails_notification_icon;
            d8nVar.k = 1;
            d8nVar.h = activities;
            d8nVar.l(16, true);
            if (szr.n(context, "android.permission.POST_NOTIFICATIONS") != 0) {
                return;
            }
            double speedAverage = stats2 != null ? stats2.getSpeedAverage() : 0.0d;
            long jQ2 = 0;
            long distanceTotal2 = stats2 != null ? (long) stats2.getDistanceTotal() : 0L;
            double speedMax = stats2 != null ? stats2.getSpeedMax() : 0.0d;
            if (stats2 != null) {
                long timeMoving = stats2.getTimeMoving();
                vu9 vu9Var = wu9.c;
                jQ = wu9.q(timeMoving, cv9.SECONDS);
            } else {
                jQ = 0;
            }
            if (stats2 != null) {
                long timeTotal = stats2.getTimeTotal();
                vu9 vu9Var2 = wu9.c;
                jQ2 = wu9.q(timeTotal, cv9.SECONDS);
            }
            this.d.b(new ey2(speedAverage, distanceTotal2, speedMax, jQ, jQ2, lValueOf != null ? String.valueOf(lValueOf.longValue()) : null));
            this.e.notify(1313, d8nVar.c());
        }
    }
}
