package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.health.connect.HealthConnectException;
import android.health.connect.HealthConnectManager;
import android.health.connect.InsertRecordsResponse;
import android.health.connect.datatypes.Record;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.coroutines.Continuation;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class llf implements dlf, xvp {
    public final Executor b;
    public final Context c;
    public final HealthConnectManager d;

    public llf(Context context) {
        Executor executor;
        jq8 jq8Var = pi9.b;
        jq8 jq8Var2 = jq8Var != null ? jq8Var : null;
        this.b = (jq8Var2 == null || (executor = jq8Var2.getExecutor()) == null) ? new ni9(jq8Var) : executor;
        this.c = context;
        Object systemService = context.getSystemService("healthconnect");
        systemService.getClass();
        this.d = (HealthConnectManager) systemService;
    }

    @Override // defpackage.xvp
    public final Object a(Continuation continuation) throws PackageManager.NameNotFoundException {
        Context context = this.c;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(4096L));
        ptv ptvVar = new ptv();
        int length = packageInfo.requestedPermissions.length;
        for (int i = 0; i < length; i++) {
            String str = packageInfo.requestedPermissions[i];
            str.getClass();
            if (c.t(str, "android.permission.health.", false) && (packageInfo.requestedPermissionsFlags[i] & 2) > 0) {
                String str2 = packageInfo.requestedPermissions[i];
                str2.getClass();
                ptvVar.add(str2);
            }
        }
        return luv.a(ptvVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.dlf
    public final Object b(List list, yk6 yk6Var) throws Exception {
        ilf ilfVar;
        if (yk6Var instanceof ilf) {
            ilfVar = (ilf) yk6Var;
            int i = ilfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ilfVar.j = i - Level.ALL_INT;
            } else {
                ilfVar = new ilf(this, yk6Var);
            }
        } else {
            ilfVar = new ilf(this, yk6Var);
        }
        Object objD = ilfVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = ilfVar.j;
        if (i2 == 0) {
            hzg.W(objD);
            jlf jlfVar = new jlf(this, list, null);
            ilfVar.j = 1;
            objD = d(jlfVar, ilfVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        InsertRecordsResponse insertRecordsResponse = (InsertRecordsResponse) objD;
        insertRecordsResponse.getClass();
        List<Record> records = insertRecordsResponse.getRecords();
        records.getClass();
        List<Record> list2 = records;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            String id = ((Record) it.next()).getMetadata().getId();
            id.getClass();
            arrayList.add(id);
        }
        return new xng();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(jlf jlfVar, yk6 yk6Var) throws Exception {
        klf klfVar;
        if (yk6Var instanceof klf) {
            klfVar = (klf) yk6Var;
            int i = klfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                klfVar.j = i - Level.ALL_INT;
            } else {
                klfVar = new klf(this, yk6Var);
            }
        } else {
            klfVar = new klf(this, yk6Var);
        }
        Object obj = klfVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = klfVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                klfVar.j = 1;
                Object objInvoke = jlfVar.invoke(klfVar);
                return objInvoke == obj2 ? obj2 : objInvoke;
            }
            if (i2 == 1) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (HealthConnectException e) {
            throw n7.z(e);
        }
    }

    @Override // defpackage.dlf
    public final xvp c() {
        return this;
    }
}
