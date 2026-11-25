package com.alltrails.observations.ui.workerscheduler;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.infra.deeplink.navtypes.LogbookEntryPoint;
import defpackage.bsn;
import defpackage.csn;
import defpackage.d8n;
import defpackage.dgh;
import defpackage.dsn;
import defpackage.ene;
import defpackage.hn;
import defpackage.hqn;
import defpackage.hzg;
import defpackage.in;
import defpackage.iqn;
import defpackage.jnn;
import defpackage.jxm;
import defpackage.k530;
import defpackage.npi;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.rwn;
import defpackage.szr;
import defpackage.tfj;
import defpackage.thj;
import defpackage.uln;
import defpackage.v0s;
import defpackage.vo6;
import defpackage.xvn;
import defpackage.yk6;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/alltrails/observations/ui/workerscheduler/ObservationOfflineWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lene;", "getCurrentNetworkConstraintTierUseCase", "Landroidx/core/app/NotificationManagerCompat;", "notificationManager", "Lhn;", "activityUtilWrapper", "Ldsn;", "observationRepository", "Lhqn;", "observationOfflinePreference", "Lxvn;", "observationsAnalyticsLogger", "Lofy;", "telemetry", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lene;Landroidx/core/app/NotificationManagerCompat;Lhn;Ldsn;Lhqn;Lxvn;Lofy;)V", "observations-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ObservationOfflineWorker extends CoroutineWorker {
    public final Context i;
    public final ene j;
    public final NotificationManagerCompat k;
    public final hn l;
    public final dsn m;
    public final hqn n;
    public final xvn o;
    public final ofy p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservationOfflineWorker(Context context, WorkerParameters workerParameters, ene eneVar, NotificationManagerCompat notificationManagerCompat, hn hnVar, dsn dsnVar, hqn hqnVar, xvn xvnVar, ofy ofyVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        eneVar.getClass();
        notificationManagerCompat.getClass();
        hnVar.getClass();
        dsnVar.getClass();
        hqnVar.getClass();
        xvnVar.getClass();
        ofyVar.getClass();
        this.i = context;
        this.j = eneVar;
        this.k = notificationManagerCompat;
        this.l = hnVar;
        this.m = dsnVar;
        this.n = hqnVar;
        this.o = xvnVar;
        this.p = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        iqn iqnVar;
        LocalDateTime localDateTime;
        if (continuation instanceof iqn) {
            iqnVar = (iqn) continuation;
            int i = iqnVar.k;
            if ((i & Level.ALL_INT) != 0) {
                iqnVar.k = i - Level.ALL_INT;
            } else {
                iqnVar = new iqn(this, (yk6) continuation);
            }
        } else {
            iqnVar = new iqn(this, (yk6) continuation);
        }
        Object objH = iqnVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iqnVar.k;
        hqn hqnVar = this.n;
        ofy ofyVar = this.p;
        if (i2 == 0) {
            hzg.W(objH);
            tfj.i(ofyVar.a(), "ObservationOfflineWorker", "doWork", null, 12);
            v0s v0sVar = hqnVar.a;
            dgh[] dghVarArr = hqn.f;
            LocalDateTime localDateTime2 = LocalDateTime.parse((String) v0sVar.getValue(hqnVar, dghVarArr[0]));
            localDateTime2.getClass();
            LocalDateTime localDateTimeNow = LocalDateTime.now();
            LocalDateTime localDateTimeMinusMinutes = localDateTimeNow.minusMinutes(((Number) hqnVar.d.getValue(hqnVar, dghVarArr[2])).longValue());
            if (!Intrinsics.f(this.j.a(), jxm.c) || localDateTime2.isAfter(localDateTimeMinusMinutes)) {
                return new npi();
            }
            iqnVar.h = localDateTimeNow;
            iqnVar.k = 1;
            objH = ((jnn) this.m).h(iqnVar);
            if (objH == vo6Var) {
                return vo6Var;
            }
            localDateTime = localDateTimeNow;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            localDateTime = iqnVar.h;
            hzg.W(objH);
        }
        csn csnVar = (csn) objH;
        if (csnVar instanceof bsn) {
            List list = ((bsn) csnVar).a;
            if (!list.isEmpty()) {
                NotificationChannel notificationChannel = new NotificationChannel("offline", "Offline", 3);
                tfj.b(ofyVar.a(), "ObservationOfflineWorker", "Observation notification channel built: Offline (offline)", null, 12);
                NotificationManagerCompat notificationManagerCompat = this.k;
                notificationManagerCompat.createNotificationChannel(notificationChannel);
                ((in) this.l).getClass();
                Context context = this.i;
                context.getClass();
                int i3 = ObservationsActivity.F;
                PendingIntent activity = PendingIntent.getActivity(context, 0, thj.L(context, new rwn(LogbookEntryPoint.Result)), 201326592);
                d8n d8nVar = new d8n(context, "offline");
                d8nVar.G.icon = R.drawable.alltrails_notification_icon;
                d8nVar.e = d8n.e(context.getResources().getQuantityString(R.plurals.observation_offline_notification_title, list.size()));
                d8nVar.f = d8n.e(context.getResources().getString(R.string.observation_offline_notification_body));
                d8nVar.h = activity;
                d8nVar.k = 1;
                d8nVar.l(16, true);
                Notification notificationC = d8nVar.c();
                notificationC.getClass();
                if (szr.n(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                    tfj.i(ofyVar.a(), "ObservationOfflineWorker", "showing notification", null, 12);
                    this.o.a.b(new uln((byte) 2));
                    notificationManagerCompat.notify(6664, notificationC);
                    localDateTime.getClass();
                    hqnVar.getClass();
                    String str = localDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                    str.getClass();
                    hqnVar.a.setValue(hqnVar, hqn.f[0], str);
                } else {
                    tfj.b(ofyVar.a(), "ObservationOfflineWorker", "Notification permissions not granted", null, 12);
                }
            }
        }
        return ppi.a();
    }
}
