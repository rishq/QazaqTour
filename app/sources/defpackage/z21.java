package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.f0;
import androidx.fragment.app.g;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.BatteryMonitorObserver;
import com.mapbox.common.LifecycleMonitorAndroid;
import com.mapbox.common.LifecycleState;
import com.mapbox.common.battery.AndroidBatteryMonitor;
import com.mapbox.common.location.BaseLocationProvider;
import com.mapbox.common.location.LocationObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicMarkableReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z21 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z21(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ct8 ct8Var;
        boolean zEquals = false;
        switch (this.b) {
            case 0:
                AndroidBatteryMonitor.notifyObservers$lambda$2$lambda$1((BatteryMonitorObserver) this.c, (Expected) this.d);
                return;
            case 1:
                Context context = (Context) this.c;
                ao1 ao1Var = (ao1) this.d;
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i = 0;
                int i2 = 0;
                while (true) {
                    int i3 = i + 1;
                    String str = strArr[i];
                    String str2 = strArr2[i];
                    try {
                        Class.forName(str);
                        bundle.putInt(str2, 1);
                        i2 |= 1 << i;
                    } catch (ClassNotFoundException unused) {
                    }
                    if (i3 > 10) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                        if (sharedPreferences.getInt("kitsBitmask", 0) != i2) {
                            sharedPreferences.edit().putInt("kitsBitmask", i2).apply();
                            ao1Var.f(bundle, "fb_sdk_initialize");
                            return;
                        }
                        return;
                    }
                    i = i3;
                }
                break;
            case 2:
                BaseLocationProvider.notifyLocationUpdate$lambda$1$lambda$0((LocationObserver) this.c, (List) this.d);
                return;
            case 3:
                abo aboVar = (abo) this.c;
                Cfor cfor = (Cfor) this.d;
                if (aboVar.b != abo.d) {
                    k530.f("provide() can be called only once.");
                    return;
                }
                synchronized (aboVar) {
                    ct8Var = aboVar.a;
                    aboVar.a = null;
                    aboVar.b = cfor;
                    break;
                }
                ct8Var.e(cfor);
                return;
            case 4:
                u1i u1iVar = (u1i) this.c;
                Cfor cfor2 = (Cfor) this.d;
                synchronized (u1iVar) {
                    try {
                        if (u1iVar.b == null) {
                            u1iVar.a.add(cfor2);
                        } else {
                            u1iVar.b.add(cfor2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 5:
                List<m76> list = (List) this.c;
                r86 r86Var = (r86) this.d;
                list.getClass();
                for (m76 m76Var : list) {
                    Object obj = r86Var.e;
                    n76 n76Var = m76Var.a;
                    m76Var.b.getChannel().mo44trySendJP2dKIU(n76Var.c(obj) ? new k96(n76Var.a()) : j96.a);
                }
                return;
            case 6:
                ((xp6) this.c).b((String) this.d, Boolean.FALSE);
                return;
            case 7:
                ((aq6) this.c).a((dr5) this.d);
                return;
            case 8:
                aq6 aq6Var = (aq6) this.c;
                Throwable th2 = (Throwable) this.d;
                xp6 xp6Var = aq6Var.h;
                Thread threadCurrentThread = Thread.currentThread();
                xp6Var.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ir6 ir6Var = xp6Var.n;
                if (ir6Var == null || !ir6Var.e.get()) {
                    long j = jCurrentTimeMillis / 1000;
                    String strE = xp6Var.e();
                    if (strE == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    lxc lxcVar = xp6Var.m;
                    String strConcat = "Persisting non-fatal event for session ".concat(strE);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strConcat, null);
                    }
                    lxcVar.p(th2, threadCurrentThread, strE, "error", j, false);
                    return;
                }
                return;
            case 9:
                aq6 aq6Var2 = (aq6) this.c;
                String str3 = (String) this.d;
                lxc lxcVar2 = aq6Var2.h.d;
                String strA = pih.a(1024, str3);
                synchronized (((AtomicMarkableReference) lxcVar2.g)) {
                    try {
                        String str4 = (String) ((AtomicMarkableReference) lxcVar2.g).getReference();
                        if (strA != null) {
                            zEquals = strA.equals(str4);
                        } else if (str4 == null) {
                            zEquals = true;
                        }
                        if (zEquals) {
                            return;
                        }
                        ((AtomicMarkableReference) lxcVar2.g).set(strA, true);
                        ((jr6) ((ko40) lxcVar2.c).d).b(new z1(lxcVar2, (byte) 17));
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 10:
                iw7 iw7Var = (iw7) this.c;
                Runnable runnable = (Runnable) this.d;
                Process.setThreadPriority(iw7Var.d);
                StrictMode.ThreadPolicy threadPolicy = iw7Var.e;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 11:
                z99 z99Var = (z99) this.c;
                Context context2 = (Context) this.d;
                if (z99Var.a != null || context2 == null) {
                    return;
                }
                z99Var.a = context2.getSharedPreferences("FirebasePerfSharedPrefs", 0);
                return;
            case 12:
                fi9 fi9Var = (fi9) this.c;
                if (fi9Var.d.offer((Runnable) this.d)) {
                    fi9Var.a();
                    return;
                } else {
                    k530.f("cannot enqueue any more runnables");
                    return;
                }
            case 13:
                ((FirebaseMessaging) this.c).lambda$getToken$7((hey) this.d);
                return;
            case 14:
                ArrayList<Pair> arrayList = (ArrayList) this.c;
                g4f g4fVar = (g4f) this.d;
                for (Pair pair : arrayList) {
                    b4f b4fVar = (b4f) pair.first;
                    Object obj2 = pair.second;
                    obj2.getClass();
                    b4fVar.a((h4f) obj2);
                }
                Iterator it = g4fVar.e.iterator();
                while (it.hasNext()) {
                    ((d7) it.next()).a(g4fVar);
                }
                return;
            case 15:
                ((d74) this.c).C((zhf) this.d, Unit.a);
                return;
            case 16:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.c;
                JobParameters jobParameters = (JobParameters) this.d;
                int i4 = JobInfoSchedulerService.b;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 17:
                LifecycleMonitorAndroid.notifyObservers$lambda$8$lambda$6$lambda$5((Map.Entry) this.c, (LifecycleState) this.d);
                return;
            case 18:
                ((wdv) this.c).i((n7o) this.d, Unit.a);
                return;
            case 19:
                e6t e6tVar = (e6t) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    br00.a().d.e(((qv2) e6tVar.h.b).b(n5r.HIGHEST), 1);
                    break;
                } catch (Exception unused2) {
                }
                countDownLatch.countDown();
                return;
            case 20:
                ((isg) this.c).R((Typeface) this.d);
                return;
            case 21:
                g gVar = (g) this.c;
                f0 f0Var = (f0) this.d;
                gVar.b.remove(f0Var);
                gVar.c.remove(f0Var);
                return;
            case 22:
                ((s39) ((m930) this.c).c).P((o4x) this.d, 3);
                return;
            case 23:
                ar00 ar00Var = (ar00) this.c;
                lup lupVar = (lup) this.d;
                ar00Var.d(lupVar.a, lupVar.b);
                return;
            case 24:
                lxc lxcVar3 = (lxc) this.c;
                ((d2l) lxcVar3.b).h((String) lxcVar3.a, (List) this.d);
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                o830 o830Var = (o830) this.c;
                puv puvVar = (puv) this.d;
                if (o830Var.b.b instanceof p2) {
                    puvVar.cancel(true);
                    return;
                } else {
                    puvVar.j(o830Var.e.getForegroundInfoAsync());
                    return;
                }
            default:
                la30 la30Var = (la30) this.c;
                puv puvVar2 = (puv) this.d;
                if (la30Var.q.b instanceof p2) {
                    puvVar2.cancel(true);
                    return;
                }
                return;
        }
    }
}
