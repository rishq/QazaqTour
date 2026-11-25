package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.alltrails.alltrails.apiclient.IsUnauthorizedAlltrailsRequestUseCase;
import com.alltrails.infra.map.data.offline.DatabaseOfflineTileCache;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qq5 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qq5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ServiceInfo serviceInfo;
        String str;
        String str2;
        int i;
        ComponentName componentNameStartService;
        q0e q0eVarL0;
        String str3 = null;
        switch (this.b) {
            case 0:
                rq5 rq5Var = (rq5) this.c;
                uq5 uq5Var = (uq5) this.d;
                at5 at5Var = rq5Var.b;
                synchronized (at5Var) {
                    FileOutputStream fileOutputStreamOpenFileOutput = at5Var.a.openFileOutput(at5Var.b, 0);
                    try {
                        fileOutputStreamOpenFileOutput.write(uq5Var.a.toString().getBytes("UTF-8"));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Throwable th) {
                        fileOutputStreamOpenFileOutput.close();
                        throw th;
                    }
                }
                return null;
            case 1:
                Context context = (Context) this.c;
                Intent intent = (Intent) this.d;
                opv opvVarD = opv.d();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) opvVarD.e).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (opvVarD) {
                    try {
                        String str4 = (String) opvVarD.b;
                        if (str4 != null) {
                            str3 = str4;
                        } else {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str = serviceInfo.name) == null) {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            } else {
                                if (str.startsWith(".")) {
                                    str2 = context.getPackageName() + serviceInfo.name;
                                    opvVarD.b = str2;
                                } else {
                                    str2 = serviceInfo.name;
                                    opvVarD.b = str2;
                                }
                                str3 = str2;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (str3 != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str3));
                    }
                    intent2.setClassName(context.getPackageName(), str3);
                }
                try {
                    if (opvVarD.g(context)) {
                        componentNameStartService = zvz.L(context, intent2);
                    } else {
                        componentNameStartService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (componentNameStartService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i = 404;
                    } else {
                        i = -1;
                    }
                } catch (IllegalStateException e) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
                    i = 402;
                } catch (SecurityException e2) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e2);
                    i = IsUnauthorizedAlltrailsRequestUseCase.UnauthorizedResponseCode;
                }
                return Integer.valueOf(i);
            case 2:
                g4d g4dVar = (g4d) this.c;
                k4d k4dVar = (k4d) this.d;
                yr5 yr5Var = g4dVar.h;
                synchronized (yr5Var.b) {
                    yr5Var.a.edit().putLong("fetch_timeout_in_seconds", k4dVar.a).putLong("minimum_fetch_interval_in_seconds", k4dVar.b).commit();
                    break;
                }
                return null;
            case 3:
                k930 k930Var = (k930) this.c;
                w8c w8cVar = (w8c) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) k930Var.d;
                try {
                    k930Var.c = w8cVar.call();
                    return null;
                } finally {
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            case 4:
                qty qtyVar = (qty) this.c;
                hvp hvpVar = (hvp) this.d;
                File file = new File(qtyVar.b);
                long length = file.length();
                boolean zCanRead = file.canRead();
                boolean zCanWrite = file.canWrite();
                StringBuilder sbV = rr4.v("size: ", length, " - readable: ", zCanRead);
                sbV.append(" - writable: ");
                sbV.append(zCanWrite);
                hvpVar.e(sbV.toString());
                try {
                    q0eVarL0 = qtyVar.d().l().L0();
                    break;
                } catch (Exception e3) {
                    y.b(qtyVar.d, "Error opening OTCDatabase", e3);
                    Object obj = DatabaseOfflineTileCache.l;
                    Context context2 = qtyVar.a;
                    String str5 = qtyVar.b;
                    ofy ofyVar = qtyVar.c;
                    str5.getClass();
                    ofyVar.getClass();
                    synchronized (DatabaseOfflineTileCache.l) {
                        j740.Q(str5);
                        j740.G(context2, str5, ofyVar);
                        q0eVarL0 = qtyVar.d().l().L0();
                    }
                }
                hvpVar.e("Database opened");
                qtyVar.e.g(Boolean.TRUE);
                y.e(qtyVar.d, "Database opened: " + qtyVar.b + " , " + qtyVar.hashCode());
                return q0eVarL0;
            default:
                ba20 ba20Var = (ba20) this.c;
                wq10 wq10Var = (wq10) this.d;
                y.a("UserWorker", "Updating current user");
                vax vaxVar = ba20Var.A;
                v78 v78Var = ba20Var.s;
                hm2 hm2Var = ba20Var.u;
                wq10Var.setLocalId(vaxVar.a(wq10Var, v78Var, hm2Var, ba20Var.y));
                hm2Var.i(wq10Var);
                return wq10Var;
        }
    }
}
