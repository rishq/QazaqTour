package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.internal.ads.zzftt;
import com.google.android.gms.measurement.internal.zzo;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p830 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ p830(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.g = obj;
        this.c = obj2;
        this.d = (Serializable) obj3;
        this.e = obj4;
        this.f = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0241  */
    /* JADX WARN: Code duplicated, block: B:87:0x0207  */
    /* JADX WARN: Code duplicated, block: B:96:0x0224  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v24, types: [ou60, x0] */
    /* JADX WARN: Type inference failed for: r7v25, types: [x0] */
    /* JADX WARN: Type inference failed for: r7v27, types: [x0] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0058 -> B:127:0x005f). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.b) {
            case 0:
                try {
                    if (!(((puv) this.c).b instanceof p2)) {
                        String string = ((UUID) this.d).toString();
                        t930 t930VarM = ((q830) this.g).c.m(string);
                        if (t930VarM == null || t930VarM.b.isFinished()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((q830) this.g).b.g(string, (cud) this.e);
                        ((Context) this.f).startService(j3y.b((Context) this.f, ghz.c(t930VarM), (cud) this.e));
                    }
                    ((puv) this.c).h(null);
                    return;
                } catch (Throwable th) {
                    ((puv) this.c).i(th);
                    return;
                }
            case 1:
                String str2 = (String) this.f;
                String str3 = "internal";
                String str4 = (String) this.e;
                HashMap map = new HashMap();
                map.put("event", "precacheCanceled");
                map.put("src", (String) this.c);
                String str5 = (String) this.d;
                if (!TextUtils.isEmpty(str5)) {
                    map.put("cachedSrc", str5);
                }
                switch (str4.hashCode()) {
                    case -1947652542:
                        str = "interrupted";
                        str4.equals(str);
                        break;
                    case -1396664534:
                        if (str4.equals("badUrl")) {
                            str3 = "network";
                        }
                        break;
                    case -1347010958:
                        str = "inProgress";
                        str4.equals(str);
                        break;
                    case -918817863:
                        if (str4.equals("downloadTimeout")) {
                            str3 = "network";
                        }
                        break;
                    case -659376217:
                        str = "contentLengthMissing";
                        str4.equals(str);
                        break;
                    case -642208130:
                        str = "playerFailed";
                        str4.equals(str);
                        break;
                    case -354048396:
                        if (str4.equals("sizeExceeded")) {
                            str3 = "policy";
                        }
                        break;
                    case -32082395:
                        if (str4.equals("externalAbort")) {
                            str3 = "policy";
                        }
                        break;
                    case 3387234:
                        str = "noop";
                        str4.equals(str);
                        break;
                    case 96784904:
                        str = "error";
                        str4.equals(str);
                        break;
                    case 580119100:
                        if (str4.equals("expireFailed")) {
                            str3 = "io";
                        }
                        break;
                    case 725497484:
                        if (str4.equals("noCacheDir")) {
                            str3 = "io";
                        }
                        break;
                }
                map.put(LinkHeader.Parameters.Type, str3);
                map.put("reason", str4);
                if (!TextUtils.isEmpty(str2)) {
                    map.put(ContentType.Message.TYPE, str2);
                }
                ds40.i((ds40) this.g, map);
                return;
            case 2:
                boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.V9)).booleanValue();
                gi40 gi40Var = (gi40) this.c;
                Throwable th2 = (Throwable) this.d;
                yw40 yw40Var = (yw40) gi40Var.f;
                if (zBooleanValue) {
                    yw40Var.i = vl40.g(yw40Var.a);
                    yw40Var.i.c("AttributionReporting.registerSourceAndPingClickUrl", th2);
                } else {
                    yw40Var.h = vl40.e(yw40Var.a);
                    yw40Var.h.c("AttributionReportingSampled.registerSourceAndPingClickUrl", th2);
                }
                ((it50) this.e).a((String) this.f, (sk40) this.g, null);
                return;
            case 3:
                pb50 pb50Var = (pb50) this.c;
                String str6 = (String) this.d;
                ob50 ob50Var = (ob50) this.e;
                oq50 oq50Var = (oq50) this.f;
                ArrayList arrayList = (ArrayList) this.g;
                try {
                    try {
                        if (Objects.equals(str6, "com.google.ads.mediation.admob.AdMobAdapter")) {
                            ob50Var.d();
                            return;
                        }
                        Context context = (Context) pb50Var.g.get();
                        if (context == null) {
                            context = pb50Var.f;
                        }
                        try {
                            oq50Var.a.A3(new ngn(context), ob50Var, arrayList);
                            return;
                        } catch (Throwable th3) {
                            throw new zzfaw(th3);
                        }
                    } catch (RemoteException e) {
                        zvz.U("", e);
                        return;
                    }
                } catch (RemoteException e2) {
                    throw new zzftt(e2);
                } catch (zzfaw unused) {
                    ob50Var.b4("Failed to initialize adapter. " + str6 + " does not implement the initialize() method.");
                    return;
                }
            case 4:
                synchronized (((AtomicReference) this.c)) {
                    try {
                        try {
                            ou60 ou60Var = (ou60) this.g;
                            j660 j660Var = ou60Var.f;
                            if (j660Var == null) {
                                ou60Var.j().h.d("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.d, (String) this.e);
                                ((AtomicReference) this.c).set(Collections.EMPTY_LIST);
                                ((AtomicReference) this.c).notify();
                                return;
                            } else {
                                if (TextUtils.isEmpty(null)) {
                                    ((AtomicReference) this.c).set(j660Var.r0((String) this.d, (String) this.e, (zzo) this.f));
                                } else {
                                    ((AtomicReference) this.c).set(j660Var.n1(null, (String) this.d, (String) this.e));
                                }
                                ((ou60) this.g).m2();
                                ((AtomicReference) this.c).notify();
                                return;
                            }
                        } catch (RemoteException e3) {
                            ((ou60) this.g).j().h.d("(legacy) Failed to get conditional properties; remote exception", null, (String) this.d, e3);
                            ((AtomicReference) this.c).set(Collections.EMPTY_LIST);
                            ((AtomicReference) this.c).notify();
                        }
                    } catch (Throwable th4) {
                        ((AtomicReference) this.c).notify();
                        throw th4;
                    }
                }
                break;
            default:
                zzo zzoVar = (zzo) this.e;
                String str7 = (String) this.d;
                String str8 = (String) this.c;
                q950 q950Var = (q950) this.f;
                ?? r7 = (ou60) this.g;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        j660 j660Var2 = r7.f;
                        if (j660Var2 == null) {
                            r7.j().h.c("Failed to get conditional properties; not connected to service", str8, str7);
                            qy60 qy60VarQ1 = r7.Q1();
                            qy60VarQ1.u2(q950Var, arrayList2);
                            r7 = qy60VarQ1;
                        } else {
                            arrayList2 = qy60.Q2(j660Var2.r0(str8, str7, zzoVar));
                            r7.m2();
                            qy60 qy60VarQ2 = r7.Q1();
                            qy60VarQ2.u2(q950Var, arrayList2);
                            r7 = qy60VarQ2;
                        }
                    } catch (Throwable th5) {
                        r7.Q1().u2(q950Var, arrayList2);
                        throw th5;
                    }
                } catch (RemoteException e4) {
                    r7.j().h.d("Failed to get conditional properties; remote exception", str8, str7, e4);
                    qy60 qy60VarQ3 = r7.Q1();
                    qy60VarQ3.u2(q950Var, arrayList2);
                    r7 = qy60VarQ3;
                }
                return;
        }
    }

    public /* synthetic */ p830(Object obj, Serializable serializable, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = serializable;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }
}
