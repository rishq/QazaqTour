package defpackage;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.WorkerParameters;
import com.qazaqtour.infra.parks.downloads.worker.ParkImagePreCacheWorker;
import com.qazaqtour.observations.ui.workerscheduler.ObservationOfflineWorker;
import com.qazaqtour.observations.ui.workerscheduler.ObservationOnTrailNotificationWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jqn implements q73 {
    public final /* synthetic */ byte a = 2;
    public final ofy b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public jqn(ene eneVar, NotificationManagerCompat notificationManagerCompat, hn hnVar, dsn dsnVar, hqn hqnVar, xvn xvnVar, ofy ofyVar) {
        this.f = eneVar;
        this.c = notificationManagerCompat;
        this.d = hnVar;
        this.g = dsnVar;
        this.h = hqnVar;
        this.e = xvnVar;
        this.b = ofyVar;
    }

    @Override // defpackage.q73
    public final String a() {
        switch (this.a) {
            case 0:
                return "ObservationOfflineWorker";
            case 1:
                return "ObservationOnTrailNotificationWorker";
            default:
                return "ParkImagePreCacheWorker";
        }
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                context.getClass();
                workerParameters.getClass();
                return new ObservationOfflineWorker(context, workerParameters, (ene) obj6, (NotificationManagerCompat) obj5, (hn) obj4, (dsn) obj3, (hqn) obj2, (xvn) obj, this.b);
            case 1:
                context.getClass();
                workerParameters.getClass();
                return new ObservationOnTrailNotificationWorker(context, workerParameters, (yif) obj6, (fvn) obj3, this.b, (NotificationManagerCompat) obj5, (hn) obj4, (xvn) obj, (lqn) obj2);
            default:
                context.getClass();
                workerParameters.getClass();
                return new ParkImagePreCacheWorker(context, workerParameters, (bsc) obj6, this.b, (nep) obj5, (j6b) obj4, (to6) obj3, (io6) obj2, (nt3) obj);
        }
    }

    public jqn(yif yifVar, fvn fvnVar, ofy ofyVar, NotificationManagerCompat notificationManagerCompat, hn hnVar, xvn xvnVar, lqn lqnVar) {
        this.f = yifVar;
        this.g = fvnVar;
        this.b = ofyVar;
        this.c = notificationManagerCompat;
        this.d = hnVar;
        this.e = xvnVar;
        this.h = lqnVar;
    }

    public jqn(bsc bscVar, ofy ofyVar, nep nepVar, j6b j6bVar, to6 to6Var, io6 io6Var, nt3 nt3Var) {
        this.f = bscVar;
        this.b = ofyVar;
        this.c = nepVar;
        this.d = j6bVar;
        this.g = to6Var;
        this.h = io6Var;
        this.e = nt3Var;
    }
}
