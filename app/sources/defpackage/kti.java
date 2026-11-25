package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.track.recorder.LiveShareNotificationService;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kti {
    public final Context a;
    public final long[] b = {0, 400, 1000, 400, 1000, 400};

    public kti(Context context) {
        this.a = context;
    }

    public final Notification a(int i, String str) {
        Context context = this.a;
        if (i == 11) {
            d8n d8nVar = new d8n(context, "live_share_notification_channel");
            d8nVar.i(b(false));
            d8nVar.z(System.currentTimeMillis());
            d8nVar.s(1);
            d8nVar.v(R.drawable.alltrails_notification_icon);
            d8nVar.k(context.getString(R.string.live_share_notification_before_end_time_title));
            d8nVar.j(context.getString(R.string.live_share_notification_before_end_time_content, str));
            d8nVar.b(new z7n(0, context.getString(R.string.live_share_notification_before_end_time_button), b(true)));
            d8nVar.f(true);
            Notification notificationC = d8nVar.c();
            notificationC.getClass();
            return notificationC;
        }
        if (i != 12) {
            y.h("LiveShareNotificationBuilderImpl", "Unknown notification id: " + i);
            return null;
        }
        d8n d8nVar2 = new d8n(context, "live_share_notification_channel");
        d8nVar2.i(b(false));
        d8nVar2.z(System.currentTimeMillis());
        d8nVar2.s(1);
        d8nVar2.v(R.drawable.alltrails_notification_icon);
        d8nVar2.k(context.getString(R.string.live_share_notification_after_end_time_title));
        d8nVar2.j(context.getString(R.string.live_share_notification_after_end_time_content, str));
        d8nVar2.b(new z7n(0, context.getString(R.string.live_share_notification_after_end_time_button), b(true)));
        d8nVar2.f(true);
        Notification notificationC2 = d8nVar2.c();
        notificationC2.getClass();
        return notificationC2;
    }

    public final PendingIntent b(boolean z) {
        Context context = this.a;
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(context);
        int i = HomepageActivity.O1;
        ezf ezfVar = ezf.Default;
        ezfVar.getClass();
        Intent intent = new Intent(context, (Class<?>) HomepageActivity.class);
        intent.putExtra("HomepageLauncherOriginKey", ezfVar.ordinal());
        taskStackBuilderCreate.addNextIntent(intent);
        int i2 = NavigatorActivity.K;
        taskStackBuilderCreate.addNextIntent(vo5.d(context, z));
        PendingIntent pendingIntent = taskStackBuilderCreate.getPendingIntent(z ? 5004 : 5003, 201326592);
        pendingIntent.getClass();
        return pendingIntent;
    }

    public final PendingIntent c() {
        int i = LiveShareNotificationService.c;
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 8982, zti.C(context), 201326592);
        broadcast.getClass();
        return broadcast;
    }
}
