package defpackage;

import android.app.Service;
import android.app.job.JobParameters;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.measurement.internal.zzo;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cv60 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ Object c;
    public /* synthetic */ Object d;
    public /* synthetic */ Object e;

    public cv60(ou60 ou60Var, zzo zzoVar, Bundle bundle) {
        this.b = (byte) 0;
        this.c = zzoVar;
        this.d = bundle;
        this.e = ou60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                zzo zzoVar = (zzo) this.c;
                ou60 ou60Var = (ou60) this.e;
                j660 j660Var = ou60Var.f;
                if (j660Var == null) {
                    ou60Var.j().h.b("Failed to send default event parameters to service");
                } else {
                    try {
                        j660Var.mo549Z((Bundle) this.d, zzoVar);
                    } catch (RemoteException e) {
                        ou60Var.j().h.a(e, "Failed to send default event parameters to service");
                        return;
                    }
                }
                break;
            case 1:
                iq60 iq60Var = (iq60) this.c;
                qc60 qc60Var = (qc60) this.d;
                JobParameters jobParameters = (JobParameters) this.e;
                qc60Var.p.b("AppMeasurementJobService processed last upload request.");
                ((xv60) ((Service) iq60Var.b)).c(jobParameters);
                break;
            case 2:
                ir30 ir30Var = (ir30) this.c;
                r670 r670Var = (r670) this.d;
                km60 km60Var = (km60) this.e;
                int i = vi50.a;
                ow60 ow60Var = ir30Var.b.b.s;
                gu60 gu60VarL = ow60Var.l();
                ow60Var.i(gu60VarL, 1009, new zv60(gu60VarL, r670Var, km60Var));
                break;
            case 3:
                d9b d9bVar = (d9b) this.c;
                String str = (String) this.d;
                HashMap map = (HashMap) this.e;
                gt40 gt40Var = (gt40) d9bVar.e;
                if (gt40Var != null) {
                    gt40Var.c(str, map);
                }
                break;
            default:
                sa50 sa50Var = (sa50) this.c;
                String str2 = (String) this.d;
                Pair[] pairArr = (Pair[]) this.e;
                sa50Var.getClass();
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(sa50Var.a);
                if (!TextUtils.isEmpty("action") && !TextUtils.isEmpty(str2)) {
                    concurrentHashMap.put("action", str2);
                }
                for (Pair pair : pairArr) {
                    String str3 = (String) pair.first;
                    String str4 = (String) pair.second;
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                        concurrentHashMap.put(str3, str4);
                    }
                }
                sa50Var.b(concurrentHashMap, false);
                break;
        }
    }

    public /* synthetic */ cv60(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
