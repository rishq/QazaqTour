package defpackage;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m3d implements n3d {
    public static final Object l = new Object();
    public final a3d a;
    public final j3d b;
    public final k930 c;
    public final hb20 d;
    public final yvh e;
    public final Object f;
    public final ExecutorService g;
    public final cmv h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public m3d(a3d a3dVar, Cfor cfor, ExecutorService executorService, cmv cmvVar) {
        a3dVar.a();
        j3d j3dVar = new j3d(a3dVar.a, cfor);
        k930 k930Var = new k930(a3dVar);
        dwx dwxVar = dwx.b;
        if (dwxVar == null) {
            dwxVar = new dwx();
            dwx.b = dwxVar;
        }
        hb20 hb20Var = hb20.b;
        if (hb20Var == null) {
            hb20Var = new hb20(dwxVar);
            hb20.b = hb20Var;
        }
        yvh yvhVar = new yvh(new qg5(a3dVar, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = a3dVar;
        this.b = j3dVar;
        this.c = k930Var;
        this.d = hb20Var;
        this.e = yvhVar;
        this.g = executorService;
        this.h = cmvVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0033, B:22:0x005d, B:23:0x0061, B:17:0x0040, B:19:0x0046, B:21:0x0058), top: B:39:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0046 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0033, B:22:0x005d, B:23:0x0061, B:17:0x0040, B:19:0x0046, B:21:0x0058), top: B:39:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0058 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0033, B:22:0x005d, B:23:0x0061, B:17:0x0040, B:19:0x0046, B:21:0x0058), top: B:39:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005d A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:5:0x000e, B:7:0x001a, B:13:0x0024, B:15:0x0033, B:22:0x005d, B:23:0x0061, B:17:0x0040, B:19:0x0046, B:21:0x0058), top: B:39:0x000e, outer: #1 }] */
    public final void a() {
        ju2 ju2VarX;
        String strA;
        synchronized (l) {
            try {
                a3d a3dVar = this.a;
                a3dVar.a();
                z930 z930VarF = z930.f(a3dVar.a);
                try {
                    ju2VarX = this.c.x();
                    k2q k2qVar = ju2VarX.b;
                    if (k2qVar == k2q.NOT_GENERATED || k2qVar == k2q.ATTEMPT_MIGRATION) {
                        a3d a3dVar2 = this.a;
                        a3dVar2.a();
                        if (!a3dVar2.b.equals("CHIME_ANDROID_SDK")) {
                            a3dVar2.a();
                            if (!"[DEFAULT]".equals(a3dVar2.b)) {
                                strA = dxr.a();
                            } else if (ju2VarX.b == k2q.ATTEMPT_MIGRATION) {
                                strA = ((sag) this.e.get()).a();
                                if (TextUtils.isEmpty(strA)) {
                                    strA = dxr.a();
                                }
                            } else {
                                strA = dxr.a();
                            }
                        } else if (ju2VarX.b == k2q.ATTEMPT_MIGRATION) {
                            strA = ((sag) this.e.get()).a();
                            if (TextUtils.isEmpty(strA)) {
                                strA = dxr.a();
                            }
                        } else {
                            strA = dxr.a();
                        }
                        k930 k930Var = this.c;
                        lxc lxcVarA = ju2VarX.a();
                        lxcVarA.a = strA;
                        lxcVarA.u(k2q.UNREGISTERED);
                        ju2VarX = lxcVarA.i();
                        k930Var.p(ju2VarX);
                    }
                    if (z930VarF != null) {
                        z930VarF.u();
                    }
                } catch (Throwable th) {
                    if (z930VarF != null) {
                        z930VarF.u();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        h(ju2VarX);
        this.h.execute(new k3d(this, (byte) 2));
    }

    public final ju2 b(ju2 ju2Var) throws FirebaseInstallationsException {
        HttpURLConnection httpURLConnectionC;
        ov2 ov2VarF;
        j3d j3dVar = this.b;
        a3d a3dVar = this.a;
        a3dVar.a();
        String str = a3dVar.c.a;
        String str2 = ju2Var.a;
        a3d a3dVar2 = this.a;
        a3dVar2.a();
        String str3 = a3dVar2.c.g;
        String str4 = ju2Var.d;
        j7t j7tVar = j3dVar.c;
        if (!j7tVar.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = j3d.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionC = j3dVar.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    j3d.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    j7tVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        ov2VarF = j3d.f(httpURLConnectionC);
                        break;
                    }
                    j3d.b(httpURLConnectionC, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        ko40 ko40VarA = ov2.a();
                        ko40VarA.C(nxy.AUTH_ERROR);
                        ov2VarF = ko40VarA.e();
                        break;
                    }
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        ko40 ko40VarA2 = ov2.a();
                        ko40VarA2.C(nxy.BAD_CONFIG);
                        ov2VarF = ko40VarA2.e();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i2 = l3d.b[ov2VarF.b().ordinal()];
        if (i2 == 1) {
            String strC = ov2VarF.c();
            long jD = ov2VarF.d();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            lxc lxcVarA = ju2Var.a();
            lxcVarA.c = strC;
            lxcVarA.e = Long.valueOf(jD);
            lxcVarA.f = Long.valueOf(jCurrentTimeMillis);
            return lxcVarA.i();
        }
        if (i2 == 2) {
            lxc lxcVarA2 = ju2Var.a();
            lxcVarA2.g = "BAD CONFIG";
            lxcVarA2.u(k2q.REGISTER_ERROR);
            return lxcVarA2.i();
        }
        if (i2 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.i = null;
        }
        lxc lxcVarA3 = ju2Var.a();
        lxcVarA3.u(k2q.NOT_GENERATED);
        return lxcVarA3.i();
    }

    public final w470 c() {
        String str;
        e();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return Tasks.d(str);
        }
        hey heyVar = new hey();
        upe upeVar = new upe(heyVar);
        synchronized (this.f) {
            this.k.add(upeVar);
        }
        w470 w470Var = heyVar.a;
        this.g.execute(new k3d(this, (byte) 0));
        return w470Var;
    }

    public final w470 d() {
        e();
        hey heyVar = new hey();
        ome omeVar = new ome(this.d, heyVar);
        synchronized (this.f) {
            this.k.add(omeVar);
        }
        w470 w470Var = heyVar.a;
        this.g.execute(new k3d(this, (byte) 1));
        return w470Var;
    }

    public final void e() {
        a3d a3dVar = this.a;
        a3dVar.a();
        cn1.v(a3dVar.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        a3dVar.a();
        cn1.v(a3dVar.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        a3dVar.a();
        cn1.v(a3dVar.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        a3dVar.a();
        String str = a3dVar.c.b;
        Pattern pattern = hb20.a;
        cn1.o("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(ServerSentEventKt.COLON));
        a3dVar.a();
        cn1.o("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", hb20.a.matcher(a3dVar.c.a).matches());
    }

    public final ju2 f(ju2 ju2Var) throws FirebaseInstallationsException {
        HttpURLConnection httpURLConnectionC;
        qt2 qt2VarE;
        String str = ju2Var.a;
        String strC = (str == null || str.length() != 11) ? null : ((sag) this.e.get()).c();
        a3d a3dVar = this.a;
        a3dVar.a();
        String str2 = a3dVar.c.a;
        a3dVar.a();
        String str3 = a3dVar.c.g;
        a3dVar.a();
        String str4 = a3dVar.c.b;
        j3d j3dVar = this.b;
        j7t j7tVar = j3dVar.c;
        if (!j7tVar.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = j3d.a("projects/" + str3 + "/installations");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32769);
            httpURLConnectionC = j3dVar.c(urlA, str2);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (strC != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", strC);
                    }
                    j3d.g(httpURLConnectionC, str, str4);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    j7tVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        qt2VarE = j3d.e(httpURLConnectionC);
                        break;
                    }
                    j3d.b(httpURLConnectionC, str4, str2, str3);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        xs4 xs4VarA = qt2.a();
                        xs4VarA.I(lsg.BAD_CONFIG);
                        qt2VarE = xs4VarA.d();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i2 = l3d.a[qt2VarE.e().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.");
            }
            lxc lxcVarA = ju2Var.a();
            lxcVarA.g = "BAD CONFIG";
            lxcVarA.u(k2q.REGISTER_ERROR);
            return lxcVarA.i();
        }
        String strC2 = qt2VarE.c();
        String strD = qt2VarE.d();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strC3 = qt2VarE.b().c();
        long jD = qt2VarE.b().d();
        lxc lxcVarA2 = ju2Var.a();
        lxcVarA2.a = strC2;
        lxcVarA2.u(k2q.REGISTERED);
        lxcVarA2.c = strC3;
        lxcVarA2.d = strD;
        lxcVarA2.e = Long.valueOf(jD);
        lxcVarA2.f = Long.valueOf(jCurrentTimeMillis);
        return lxcVarA2.i();
    }

    public final void g(Exception exc) {
        synchronized (this.f) {
            try {
                Iterator it = this.k.iterator();
                while (it.hasNext()) {
                    if (((h6x) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(ju2 ju2Var) {
        synchronized (this.f) {
            try {
                Iterator it = this.k.iterator();
                while (it.hasNext()) {
                    if (((h6x) it.next()).b(ju2Var)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
