package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Trace;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.mapbox.common.location.GoogleDeviceLocationProvider;
import com.mapbox.common.location.PermissionStatus;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tg5 implements sg5, pox, wk6, b5o, ct8, uin, rfu, q2y {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tg5(b7t b7tVar, String str) {
        this.b = (byte) 6;
        this.d = b7tVar;
        this.c = str;
    }

    @Override // defpackage.q2y
    public Object a() {
        byte b = this.b;
        Object obj = this.d;
        iu iuVar = (iu) this.c;
        switch (b) {
            case 10:
                Iterable iterable = (Iterable) obj;
                tfu tfuVar = (tfu) iuVar.c;
                tfuVar.getClass();
                if (iterable.iterator().hasNext()) {
                    tfuVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(tfu.h(iterable))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((tfu) iuVar.i).f(((Integer) entry.getValue()).intValue(), fdj.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.rfu
    public Object apply(Object obj) {
        tfu tfuVar = (tfu) this.c;
        qv2 qv2Var = (qv2) this.d;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        zs2 zs2Var = tfuVar.e;
        ArrayList arrayListE = tfuVar.e(sQLiteDatabase, qv2Var, zs2Var.b);
        for (n5r n5rVar : n5r.values()) {
            if (n5rVar != qv2Var.c) {
                int size = zs2Var.b - arrayListE.size();
                if (size <= 0) {
                    break;
                }
                arrayListE.addAll(tfuVar.e(sQLiteDatabase, qv2Var.b(n5rVar), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayListE.size(); i++) {
            sb.append(((iu2) arrayListE.get(i)).a);
            if (i < arrayListE.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new sfu(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListE.listIterator();
        while (listIterator.hasNext()) {
            iu2 iu2Var = (iu2) listIterator.next();
            long j2 = iu2Var.a;
            if (map.containsKey(Long.valueOf(j2))) {
                xs2 xs2VarC = iu2Var.c.c();
                for (sfu sfuVar : (Set) map.get(Long.valueOf(j2))) {
                    xs2VarC.a(sfuVar.a, sfuVar.b);
                }
                listIterator.set(new iu2(j2, iu2Var.b, xs2VarC.b()));
            }
        }
        return arrayListE;
    }

    @Override // defpackage.ct8
    public void e(Cfor cfor) {
        ct8 ct8Var = (ct8) this.c;
        ct8 ct8Var2 = (ct8) this.d;
        ct8Var.e(cfor);
        ct8Var2.e(cfor);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 7:
                jj9.set(ihnVar, new e74(new seu(ln1.e0(z0f.b, pi9.c.plus((CoroutineContext) obj2), yo6.ATOMIC, new ed1((ycd) obj, ihnVar, null, (byte) 10))), (byte) 0));
                break;
            default:
                xh xhVar = (xh) obj2;
                List list = (List) obj;
                lvw lvwVar = (lvw) xhVar.g;
                if (list != null) {
                    try {
                        ke00.b(lvwVar, list.size());
                        qgn.t(list).b(new vnh(new qbz(xhVar, (byte) 5), cn1.g, cn1.e));
                        ihnVar.c(Boolean.TRUE);
                    } catch (Exception e) {
                        ke00.a(lvwVar, e);
                        ((je00) xhVar.h).C(e);
                        ihnVar.c(Boolean.FALSE);
                    }
                }
                ihnVar.a();
                break;
        }
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        byte b = this.b;
        Object obj = this.d;
        String str = (String) this.c;
        switch (b) {
            case 0:
                yf5 yf5Var = (yf5) obj;
                try {
                    Trace.beginSection(str);
                    return yf5Var.f.j(lxcVar);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) lxcVar.get(Context.class);
                byte b2 = ((rbc) obj).b;
                String strValueOf = "";
                switch (b2) {
                    case 4:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 5:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 6:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new vt2(str, strValueOf);
        }
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        rq5 rq5Var = (rq5) this.c;
        uq5 uq5Var = (uq5) this.d;
        synchronized (rq5Var) {
            rq5Var.c = Tasks.d(uq5Var);
        }
        return Tasks.d(uq5Var);
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        switch (this.b) {
            case 2:
                dr5 dr5Var = (dr5) this.c;
                Date date = (Date) this.d;
                if (task.isSuccessful()) {
                    yr5 yr5Var = (yr5) dr5Var.g;
                    synchronized (yr5Var.b) {
                        yr5Var.a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
                        break;
                    }
                } else {
                    Exception exception = task.getException();
                    if (exception != null) {
                        boolean z = exception instanceof FirebaseRemoteConfigFetchThrottledException;
                        yr5 yr5Var2 = (yr5) dr5Var.g;
                        Object obj = yr5Var2.b;
                        if (!z) {
                            synchronized (obj) {
                                yr5Var2.a.edit().putInt("last_fetch_status", 1).apply();
                            }
                        } else {
                            synchronized (obj) {
                                yr5Var2.a.edit().putInt("last_fetch_status", 2).apply();
                            }
                        }
                    }
                    break;
                }
                return task;
            default:
                b7t b7tVar = (b7t) this.d;
                String str = (String) this.c;
                synchronized (b7tVar) {
                    b7tVar.b.remove(str);
                    break;
                }
                return task;
        }
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        GoogleDeviceLocationProvider.doStart$lambda$1((PermissionStatus) this.c, (GoogleDeviceLocationProvider) this.d, exc);
    }

    public /* synthetic */ tg5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
