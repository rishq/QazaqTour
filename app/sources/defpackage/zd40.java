package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.FileProvider;
import com.alltrails.alltrails.R;
import com.alltrails.infra.wear.datalayer.AllTrailsWearableListenerService;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.internal.zzbu;
import java.io.File;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zd40 implements dh4 {
    public final qt50 b;

    public zd40(qt50 qt50Var) {
        this.b = qt50Var;
    }

    @Override // defpackage.dh4
    public final void a(Channel channel) {
        cn1.y(channel, "channel must not be null");
    }

    @Override // defpackage.dh4
    public final void c(Channel channel) {
        Object next;
        cn1.y(channel, "channel must not be null");
        zzbu zzbuVar = (zzbu) channel;
        AllTrailsWearableListenerService allTrailsWearableListenerService = (AllTrailsWearableListenerService) this.b.b;
        yv20 yv20Var = zv20.Companion;
        String str = zzbuVar.d;
        yv20Var.getClass();
        Iterator<E> it = zv20.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((zv20) next).getRoute(), str));
        zv20 zv20Var = (zv20) next;
        if (zv20Var == null) {
            zv20Var = zv20.Unknown;
        }
        if (f30.a[zv20Var.ordinal()] == 1) {
            nu50 nu50Var = allTrailsWearableListenerService.o;
            if (nu50Var == null) {
                Intrinsics.l("shareWearBugReport");
                throw null;
            }
            File file = new File(nu50Var.b.getFilesDir(), "logs");
            file.mkdirs();
            File file2 = new File(file, d6e.j(System.currentTimeMillis(), "wear-bugreport-", ".zip"));
            allTrailsWearableListenerService.q.put(AllTrailsWearableListenerService.f(zzbuVar), file2);
            te40 te40Var = (te40) allTrailsWearableListenerService.p.getValue();
            Uri uriFromFile = Uri.fromFile(file2);
            n1f n1fVarAsGoogleApiClient = te40Var.asGoogleApiClient();
            cn1.y(n1fVarAsGoogleApiClient, "client is null");
            cn1.y(uriFromFile, "uri is null");
            jq6.r0(((jn30) n1fVarAsGoogleApiClient).b.doRead(new jj40(zzbuVar, n1fVarAsGoogleApiClient, uriFromFile)), new w5u((byte) 11)).addOnFailureListener(new e30((Object) allTrailsWearableListenerService, (Object) zzbuVar, (byte) 0));
        }
    }

    @Override // defpackage.dh4
    public final void d(Channel channel) {
        cn1.y(channel, "channel must not be null");
    }

    @Override // defpackage.dh4
    public final void e(Channel channel) {
        cn1.y(channel, "channel must not be null");
        zzbu zzbuVar = (zzbu) channel;
        AllTrailsWearableListenerService allTrailsWearableListenerService = (AllTrailsWearableListenerService) this.b.b;
        File file = (File) allTrailsWearableListenerService.q.remove(AllTrailsWearableListenerService.f(zzbuVar));
        if (file != null) {
            y.e("WearableListenerService", "Received wear bug report: " + file.getName());
            nu50 nu50Var = allTrailsWearableListenerService.o;
            if (nu50Var == null) {
                Intrinsics.l("shareWearBugReport");
                throw null;
            }
            Context context = nu50Var.b;
            Uri uriC = FileProvider.c(context, context.getPackageName() + ".provider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/zip");
            intent.putExtra("android.intent.extra.STREAM", uriC);
            intent.putExtra("android.intent.extra.SUBJECT", context.getString(R.string.wear_bug_report_email_subject));
            intent.addFlags(1);
            Intent intentAddFlags = Intent.createChooser(intent, context.getString(R.string.wear_bug_report_share_title)).addFlags(268435456);
            intentAddFlags.getClass();
            PendingIntent activity = PendingIntent.getActivity(context, file.getName().hashCode(), intentAddFlags, 201326592);
            activity.getClass();
            int iHashCode = file.getName().hashCode();
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
            notificationManagerCompatFrom.getClass();
            w7n w7nVar = new w7n("wear_bug_report", 3);
            w7nVar.b = context.getString(R.string.wear_bug_report_notification_title);
            notificationManagerCompatFrom.createNotificationChannel(w7nVar);
            d8n d8nVar = new d8n(context, "wear_bug_report");
            d8nVar.G.icon = R.drawable.alltrails_notification_icon;
            d8nVar.e = d8n.e(context.getString(R.string.wear_bug_report_notification_title));
            d8nVar.f = d8n.e(context.getString(R.string.wear_bug_report_notification_text));
            d8nVar.h = activity;
            d8nVar.l(16, true);
            Notification notificationC = d8nVar.c();
            notificationC.getClass();
            try {
                ect ectVar = gct.c;
                notificationManagerCompatFrom.notify(iHashCode, notificationC);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
        }
        n1f n1fVarAsGoogleApiClient = ((te40) allTrailsWearableListenerService.p.getValue()).asGoogleApiClient();
        jq6.r0(((jn30) n1fVarAsGoogleApiClient).b.doRead(new vg40(zzbuVar, n1fVarAsGoogleApiClient)), new w5u((byte) 11));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zd40.class == obj.getClass() && this.b == ((zd40) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
