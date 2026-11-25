package com.qazaqtour.observations.ui.workerscheduler;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import defpackage.d8n;
import defpackage.dgh;
import defpackage.fvn;
import defpackage.hn;
import defpackage.hzg;
import defpackage.ife;
import defpackage.in;
import defpackage.k530;
import defpackage.lqn;
import defpackage.m85;
import defpackage.mwn;
import defpackage.nqn;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.szr;
import defpackage.tfj;
import defpackage.thj;
import defpackage.v0s;
import defpackage.vo6;
import defpackage.xvn;
import defpackage.yif;
import defpackage.yk6;
import defpackage.zif;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/qazaqtour/observations/ui/workerscheduler/ObservationOnTrailNotificationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lyif;", "hasAccessToFeature", "Lfvn;", "observationUpsellPreference", "Lofy;", "telemetry", "Landroidx/core/app/NotificationManagerCompat;", "notificationManager", "Lhn;", "activityUtilWrapper", "Lxvn;", "observationsAnalyticsLogger", "Llqn;", "observationOnTrailNotificationPreference", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lyif;Lfvn;Lofy;Landroidx/core/app/NotificationManagerCompat;Lhn;Lxvn;Llqn;)V", "observations-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ObservationOnTrailNotificationWorker extends CoroutineWorker {
    public final Context i;
    public final yif j;
    public final fvn k;
    public final ofy l;
    public final NotificationManagerCompat m;
    public final hn n;
    public final xvn o;
    public final lqn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservationOnTrailNotificationWorker(Context context, WorkerParameters workerParameters, yif yifVar, fvn fvnVar, ofy ofyVar, NotificationManagerCompat notificationManagerCompat, hn hnVar, xvn xvnVar, lqn lqnVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        yifVar.getClass();
        fvnVar.getClass();
        ofyVar.getClass();
        notificationManagerCompat.getClass();
        hnVar.getClass();
        xvnVar.getClass();
        lqnVar.getClass();
        this.i = context;
        this.j = yifVar;
        this.k = fvnVar;
        this.l = ofyVar;
        this.m = notificationManagerCompat;
        this.n = hnVar;
        this.o = xvnVar;
        this.p = lqnVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        nqn nqnVar;
        if (continuation instanceof nqn) {
            nqnVar = (nqn) continuation;
            int i = nqnVar.j;
            if ((i & Level.ALL_INT) != 0) {
                nqnVar.j = i - Level.ALL_INT;
            } else {
                nqnVar = new nqn(this, (yk6) continuation);
            }
        } else {
            nqnVar = new nqn(this, (yk6) continuation);
        }
        Object objB = nqnVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nqnVar.j;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(objB);
            ife ifeVar = ife.b;
            nqnVar.j = 1;
            objB = ((zif) this.j).b(ifeVar, nqnVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        fvn fvnVar = this.k;
        boolean zBooleanValue2 = ((Boolean) fvnVar.a.getValue(fvnVar, fvn.c[0])).booleanValue();
        lqn lqnVar = this.p;
        v0s v0sVar = lqnVar.a;
        dgh[] dghVarArr = lqn.b;
        if (!((Boolean) v0sVar.getValue(lqnVar, dghVarArr[0])).booleanValue() && (zBooleanValue || !zBooleanValue2)) {
            NotificationChannel notificationChannel = new NotificationChannel("offline", "Offline", 3);
            ofy ofyVar = this.l;
            tfj.b(ofyVar.a(), "ObservationOnTrailNotificationWorker", "Observation notification channel built: Offline (offline)", null, 12);
            NotificationManagerCompat notificationManagerCompat = this.m;
            notificationManagerCompat.createNotificationChannel(notificationChannel);
            ((in) this.n).getClass();
            Context context = this.i;
            context.getClass();
            int i3 = ObservationsActivity.F;
            PendingIntent activity = PendingIntent.getActivity(context, 0, thj.L(context, new mwn(CameraEntryPoint.Notification)), 201326592);
            d8n d8nVar = new d8n(context, "offline");
            d8nVar.G.icon = R.drawable.qazaqtour_notification_icon;
            d8nVar.e = d8n.e(context.getString(R.string.observation_on_trail_notification_title));
            d8nVar.f = d8n.e(context.getString(R.string.observation_on_trail_notification_body));
            d8nVar.h = activity;
            d8nVar.k = 1;
            d8nVar.l(16, true);
            Notification notificationC = d8nVar.c();
            notificationC.getClass();
            if (szr.n(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                tfj.i(ofyVar.a(), "ObservationOnTrailNotificationWorker", "showing notification", null, 12);
                notificationManagerCompat.notify(6665, notificationC);
                this.o.a.b(new m85(b));
                lqnVar.a.setValue(lqnVar, dghVarArr[0], Boolean.TRUE);
            } else {
                tfj.b(ofyVar.a(), "ObservationOnTrailNotificationWorker", "Notification permissions not granted", null, 12);
            }
        }
        return ppi.a();
    }
}
