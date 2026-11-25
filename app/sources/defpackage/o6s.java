package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import bo.p000app.m1;
import com.qazaqtour.qazaqtour.StartActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraChangedCoalescedCallback;
import com.mapbox.maps.CameraState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o6s implements x3e, ct8, CameraChangedCoalescedCallback, uin, nyq, q2y, oxa, wk6, OnCompleteListener, ksx {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o6s(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.q2y
    public Object a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 14:
                tfu tfuVar = (tfu) obj;
                tfuVar.getClass();
                int i = hq4.e;
                q3y q3yVar = new q3y();
                q3yVar.b = null;
                q3yVar.c = new ArrayList();
                q3yVar.d = null;
                q3yVar.e = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseA = tfuVar.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    hq4 hq4Var = (hq4) tfu.i(sQLiteDatabaseA.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new v90(tfuVar, map, q3yVar, (byte) 20));
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return hq4Var;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            default:
                tfu tfuVar2 = (tfu) ((iu) obj).i;
                SQLiteDatabase sQLiteDatabaseA2 = tfuVar2.a();
                sQLiteDatabaseA2.beginTransaction();
                try {
                    sQLiteDatabaseA2.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseA2.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + tfuVar2.c.a()).execute();
                    sQLiteDatabaseA2.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseA2.endTransaction();
                }
        }
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (xd5) ((n6s) obj2).invoke(obj);
            case 1:
            case 2:
            case 6:
            default:
                obj.getClass();
                return (xd5) ((um2) obj2).invoke(obj);
            case 3:
                obj.getClass();
                return (List) ((f3v) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (qyi) ((ftu) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (xd5) ((um2) obj2).invoke(obj);
            case 7:
                int i = StartActivity.K1;
                obj.getClass();
                return (lgw) ((ftu) obj2).invoke(obj);
            case 8:
                int i2 = StartActivity.K1;
                obj.getClass();
                return (xd5) ((ftu) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (xd5) ((f3v) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (List) ((ftu) obj2).invoke(obj);
        }
    }

    @Override // defpackage.oxa
    public pxa b(n1s n1sVar) {
        pxa pxaVar = (pxa) this.c;
        pxaVar.getClass();
        return pxaVar;
    }

    @Override // defpackage.ksx
    public lsx c(tin tinVar) {
        Context context = (Context) this.c;
        String str = (String) tinVar.e;
        jsx jsxVar = (jsx) tinVar.f;
        jsxVar.getClass();
        if (str != null && str.length() != 0) {
            return new w0e(context, str, jsxVar, true, true);
        }
        k530.l("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    public void d() {
        Function2 function2 = (Function2) this.c;
        synchronized (cqw.c) {
            cqw.h = CollectionsKt.o0(function2, cqw.h);
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.ct8
    public void e(Cfor cfor) {
        dq6 dq6Var = (dq6) this.c;
        opv opvVar = ((czs) ((i4d) cfor.get())).b("firebase").j;
        ((Set) opvVar.e).add(dq6Var);
        Task taskB = ((rq5) opvVar.b).b();
        taskB.addOnSuccessListener((Executor) opvVar.d, new f4d(opvVar, taskB, dq6Var, (byte) 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registering RemoteConfig Rollouts subscriber", null);
        }
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        wq10 wq10VarZ;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 12:
                sd00 sd00Var = ((oe00) obj).s.A;
                sd00Var.getClass();
                rd00 rd00Var = sd00Var.a;
                LinkedList linkedList = new LinkedList();
                ArrayList<af00> arrayList = new ArrayList();
                ((List) khg.x0(sd00Var.b.Q().a, true, false, new ftu((byte) 27))).forEach(new u78(arrayList, (byte) 1));
                if (!arrayList.isEmpty()) {
                    for (af00 af00Var : arrayList) {
                        pd00 pd00VarJ = c88.j(af00Var);
                        pd00VarJ.getClass();
                        sd00Var.d(pd00VarJ, af00Var);
                        ca20 ca20VarR = ((v78) rd00Var).x.r(af00Var.i);
                        if (ca20VarR != null && (wq10VarZ = ((v78) rd00Var).z(ca20VarR, false)) != null) {
                            pd00VarJ.setUser(wq10VarZ);
                        }
                        linkedList.add(pd00VarJ);
                    }
                }
                if (!linkedList.isEmpty()) {
                    ihnVar.c(linkedList);
                }
                ihnVar.a();
                break;
            default:
                ba20 ba20Var = (ba20) obj;
                if (ba20Var.u.k.t()) {
                    wq10 wq10Var = (wq10) ba20Var.c0(ba20Var.u.k.p()).e(null);
                    if (wq10Var == null) {
                        ihnVar.b(new Throwable("user is null"));
                    } else if (wq10Var.isMarkedForSync()) {
                        ihnVar.c(wq10Var);
                        ihnVar.a();
                    } else {
                        ihnVar.a();
                    }
                } else {
                    ihnVar.a();
                }
                break;
        }
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        ((CountDownLatch) this.c).countDown();
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 19:
                ((i830) obj).b.d(null);
                break;
            case 20:
                ((ScheduledFuture) obj).cancel(false);
                break;
            default:
                m1.a((m1) obj, task);
                break;
        }
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced cameraChangedCoalesced) {
        duu duuVar = (duu) this.c;
        cameraChangedCoalesced.getClass();
        CameraState cameraState = cameraChangedCoalesced.getCameraState();
        cameraState.getClass();
        duuVar.a(cameraState);
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        ul3 ul3Var = (ul3) this.c;
        obj.getClass();
        return ((Boolean) ul3Var.invoke(obj)).booleanValue();
    }
}
