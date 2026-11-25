package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import ch.qos.logback.core.CoreConstants;
import com.android.billingclient.api.ProxyBillingActivity;
import com.google.android.gms.common.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ua3 {
    public ExecutorService A;
    public final Long B;
    public final aij C;
    public final String c;
    public final String d;
    public volatile d9b f;
    public final Context g;
    public final f000 h;
    public volatile gz30 i;
    public volatile nd40 j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final nv5 y;
    public final boolean z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public ua3(nv5 nv5Var, Context context, bsr bsrVar, vc0 vc0Var) {
        long jNextLong = new Random().nextLong();
        this.B = Long.valueOf(jNextLong);
        this.C = l640.a;
        this.c = dn3.a;
        String strX = x();
        this.d = strX;
        this.g = context.getApplicationContext();
        wo60 wo60VarD = xo60.D();
        wo60VarD.i();
        if (strX != null) {
            wo60VarD.j(strX);
        }
        wo60VarD.g(this.g.getPackageName());
        wo60VarD.e(jNextLong);
        wo60VarD.h();
        wo60VarD.c(Build.VERSION.SDK_INT);
        wo60VarD.f();
        try {
            wo60VarD.d(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            tq40.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new f000(this.g, (xo60) wo60VarD.a());
        if (bsrVar == null) {
            tq40.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new d9b(this.g, bsrVar, this.h);
        this.y = nv5Var;
        this.z = false;
        this.g.getPackageName();
    }

    public static Future g(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new d660(futureSubmit, runnable, (byte) 17), (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            tq40.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static String x() {
        try {
            return (String) cn3.class.getField(CoreConstants.VERSION_NAME_KEY).get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(do60 do60Var, db3 db3Var, long j) {
        try {
            int i = nu40.a;
            try {
                this.h.I(nu40.b(do60Var, 2, db3Var, null, ro60.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
            } catch (Throwable th) {
                tq40.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tq40.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(do60 do60Var, int i, db3 db3Var, String str) {
        try {
            int i2 = nu40.a;
            j(nu40.b(do60Var, i, db3Var, str, ro60.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(do60 do60Var, db3 db3Var, long j, boolean z) {
        try {
            int i = nu40.a;
            try {
                this.h.M(nu40.b(do60Var, 2, db3Var, null, ro60.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
            } catch (Throwable th) {
                tq40.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tq40.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void D(do60 do60Var, db3 db3Var, String str, long j, boolean z) {
        try {
            int i = nu40.a;
            try {
                this.h.M(nu40.b(do60Var, 2, db3Var, str, ro60.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
            } catch (Throwable th) {
                tq40.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tq40.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void E(db3 db3Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new g050(this, db3Var, (byte) 10));
    }

    public void a(m860 m860Var, kx50 kx50Var) {
        if (g(new yq30(this, kx50Var, m860Var, (byte) 0), 30000L, new g050(this, kx50Var, (byte) 9), s(), f()) == null) {
            db3 db3VarV = v();
            z(do60.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, db3VarV);
            kx50Var.o(db3VarV);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #5 {, blocks: (B:20:0x0040, B:22:0x0044), top: B:50:0x0040, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void b() {
        ExecutorService executorService;
        try {
            int i = nu40.a;
            k(nu40.c(12, ro60.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
        synchronized (this.a) {
            try {
                if (this.f != null) {
                    this.f.r();
                    try {
                        tq40.g("BillingClient", "Unbinding from service.");
                        o();
                    } catch (Throwable th2) {
                        tq40.i("BillingClient", "There was an exception while unbinding from the service while ending connection!", th2);
                    }
                    try {
                        synchronized (this) {
                            executorService = this.A;
                            if (executorService != null) {
                                executorService.shutdownNow();
                                this.A = null;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            tq40.i("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th3);
                        } catch (Throwable th4) {
                            m(3);
                            throw th4;
                        }
                    }
                    m(3);
                } else {
                    tq40.g("BillingClient", "Unbinding from service.");
                    o();
                    synchronized (this) {
                        executorService = this.A;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.A = null;
                        }
                        m(3);
                    }
                }
            } catch (Throwable th5) {
                tq40.i("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th5);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.lang.Object, ua3] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [long] */
    /* JADX WARN: Type inference failed for: r5v1, types: [long] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    public db3 c(Activity activity, final lp3 lp3Var) {
        long j;
        boolean z;
        String str;
        Future futureG;
        String str2;
        ?? r6;
        ?? r4;
        ?? r7;
        ?? r5;
        do60 do60VarZzb;
        String string;
        Object obj;
        String str3;
        boolean z2;
        boolean z3;
        int i;
        final int i2;
        long jNextLong = new Random().nextLong();
        if (this.f == null || this.f.q() == null) {
            do60 do60Var = do60.MISSING_LISTENER;
            db3 db3Var = cw40.r;
            A(do60Var, db3Var, jNextLong);
            return db3Var;
        }
        if (!p()) {
            do60 do60Var2 = do60.SERVICE_CONNECTION_NOT_READY;
            db3 db3Var2 = cw40.j;
            A(do60Var2, db3Var2, jNextLong);
            E(db3Var2);
            return db3Var2;
        }
        synchronized (this.a) {
            try {
                if (this.j != null) {
                    this.j.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayListM = lp3Var.M();
        tl40 tl40VarO = lp3Var.O();
        Iterator it = arrayListM.iterator();
        fbu.u(it.hasNext() ? it.next() : null);
        Iterator it2 = tl40VarO.iterator();
        ab3 ab3Var = (ab3) (it2.hasNext() ? it2.next() : null);
        final String strB = ab3Var.a().b();
        String strC = ab3Var.a().c();
        Bundle bundle = null;
        if (strC.equals("subs") && !this.k) {
            tq40.h("BillingClient", "Current client doesn't support subscriptions.");
            do60 do60Var3 = do60.SUBSCRIPTIONS_NOT_SUPPORTED;
            db3 db3Var3 = cw40.l;
            C(do60Var3, db3Var3, jNextLong, false);
            E(db3Var3);
            return db3Var3;
        }
        if (lp3Var.P() && !this.m) {
            tq40.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            do60 do60Var4 = do60.EXTRA_PARAMS_NOT_SUPPORTED;
            db3 db3Var4 = cw40.f;
            C(do60Var4, db3Var4, jNextLong, false);
            E(db3Var4);
            return db3Var4;
        }
        if (arrayListM.size() > 1 && !this.q) {
            tq40.h("BillingClient", "Current client doesn't support multi-item purchases.");
            do60 do60Var5 = do60.MULTI_ITEM_NOT_SUPPORTED;
            db3 db3Var5 = cw40.m;
            C(do60Var5, db3Var5, jNextLong, false);
            E(db3Var5);
            return db3Var5;
        }
        if (!tl40VarO.isEmpty() && !this.r) {
            tq40.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            do60 do60Var6 = do60.PRODUCT_DETAILS_NOT_SUPPORTED;
            db3 db3Var6 = cw40.o;
            C(do60Var6, db3Var6, jNextLong, false);
            E(db3Var6);
            return db3Var6;
        }
        db3 db3VarF = lp3Var.F();
        if (db3VarF != cw40.i) {
            C(do60.INVALID_BILLING_FLOW_PARAMS, db3VarF, jNextLong, false);
            E(db3VarF);
            return db3VarF;
        }
        if (this.m) {
            boolean z4 = this.n;
            this.y.getClass();
            this.y.getClass();
            boolean z5 = this.z;
            String str4 = this.c;
            String str5 = this.d;
            long jLongValue = this.B.longValue();
            this.g.getPackageName();
            int i3 = tq40.a;
            Bundle bundle2 = new Bundle();
            tq40.b(jLongValue, bundle2, str4, str5);
            bundle2.putLong("billingClientTransactionId", jNextLong);
            if (lp3Var.D() != 0) {
                bundle2.putInt("prorationMode", lp3Var.D());
            }
            if (!TextUtils.isEmpty(lp3Var.H())) {
                bundle2.putString("accountId", lp3Var.H());
            }
            if (TextUtils.isEmpty(null)) {
                str3 = null;
            } else {
                str3 = null;
                bundle2.putString("obfuscatedProfileId", null);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle2.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str3)));
            }
            if (!TextUtils.isEmpty(lp3Var.J())) {
                bundle2.putString("oldSkuPurchaseToken", lp3Var.J());
            }
            if (!TextUtils.isEmpty(null)) {
                bundle2.putString("oldSkuPurchaseId", null);
            }
            lp3Var.K();
            if (!TextUtils.isEmpty(null)) {
                lp3Var.K();
                bundle2.putString("originalExternalTransactionId", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle2.putString("paymentsPurchaseParams", null);
            }
            if (z4) {
                z2 = true;
                bundle2.putBoolean("enablePendingPurchases", true);
            } else {
                z2 = true;
            }
            if (z5) {
                bundle2.putBoolean("enableAlternativeBilling", z2);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it3 = lp3Var.O().iterator();
            while (true) {
                ok40 ok40Var = (ok40) it3;
                if (!ok40Var.hasNext()) {
                    break;
                }
            }
            if (!arrayList.isEmpty()) {
                i750 i750VarT = u750.t();
                i750VarT.c(arrayList);
                bundle2.putByteArray("subscriptionProductReplacementParamsList", ((u750) i750VarT.a()).a());
            }
            if (arrayListM.isEmpty()) {
                ArrayList<String> arrayList2 = new ArrayList<>(tl40VarO.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>(tl40VarO.size() - 1);
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<String> arrayList6 = new ArrayList<>();
                ArrayList<Integer> arrayList7 = new ArrayList<>();
                j = jNextLong;
                for (int i4 = 0; i4 < tl40VarO.size(); i4++) {
                    ab3 ab3Var2 = (ab3) tl40VarO.get(i4);
                    gcr gcrVarA = ab3Var2.a();
                    if (!gcrVarA.e().isEmpty()) {
                        arrayList4.add(gcrVarA.e());
                    }
                    arrayList5.add(ab3Var2.b());
                    String strF = gcrVarA.f();
                    if (gcrVarA.g() != null && !gcrVarA.g().isEmpty()) {
                        for (ccr ccrVar : gcrVarA.g()) {
                            if (!TextUtils.isEmpty(ccrVar.a())) {
                                strF = ccrVar.a();
                                break;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strF)) {
                        arrayList6.add(strF);
                    }
                    if (i4 > 0) {
                        arrayList2.add(((ab3) tl40VarO.get(i4)).a().b());
                        arrayList3.add(((ab3) tl40VarO.get(i4)).a().c());
                    }
                }
                bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                if (!arrayList7.isEmpty()) {
                    bundle2.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                }
                if (!arrayList4.isEmpty()) {
                    bundle2.putStringArrayList("skuDetailsTokens", arrayList4);
                }
                if (!arrayList6.isEmpty()) {
                    bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                }
                if (!arrayList2.isEmpty()) {
                    bundle2.putStringArrayList("additionalSkus", arrayList2);
                    bundle2.putStringArrayList("additionalSkuTypes", arrayList3);
                }
            } else {
                ArrayList<String> arrayList8 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it4 = arrayListM.iterator();
                if (it4.hasNext()) {
                    fbu.u(it4.next());
                    throw null;
                }
                if (!arrayList8.isEmpty()) {
                    bundle2.putStringArrayList("skuDetailsTokens", arrayList8);
                }
                if (arrayListM.size() > 1) {
                    ArrayList<String> arrayList9 = new ArrayList<>(arrayListM.size() - 1);
                    ArrayList<String> arrayList10 = new ArrayList<>(arrayListM.size() - 1);
                    if (1 < arrayListM.size()) {
                        fbu.u(arrayListM.get(1));
                        throw null;
                    }
                    bundle2.putStringArrayList("additionalSkus", arrayList9);
                    bundle2.putStringArrayList("additionalSkuTypes", arrayList10);
                }
                j = jNextLong;
            }
            if (bundle2.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                do60 do60Var7 = do60.OFFER_ID_TOKEN_NOT_SUPPORTED;
                db3 db3Var7 = cw40.n;
                C(do60Var7, db3Var7, j, false);
                E(db3Var7);
                return db3Var7;
            }
            z = false;
            if (TextUtils.isEmpty(ab3Var.a().d())) {
                z3 = false;
            } else {
                bundle2.putString("skuPackageName", ab3Var.a().d());
                z3 = true;
            }
            str = null;
            if (!TextUtils.isEmpty(null)) {
                bundle2.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                tq40.h("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundle2.putString("proxyPackage", stringExtra);
                try {
                    bundle2.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle2.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.r && !tl40VarO.isEmpty()) {
                i = 17;
            } else if (this.p && z3) {
                i = 15;
            } else {
                if (this.n) {
                    i2 = 9;
                } else {
                    i = 6;
                }
                final Bundle bundle3 = bundle2;
                final String str6 = strC;
                futureG = g(new Callable(i2, strB, str6, lp3Var, bundle3) { // from class: c570
                    public final /* synthetic */ int c;
                    public final /* synthetic */ String d;
                    public final /* synthetic */ String e;
                    public final /* synthetic */ Bundle f;

                    {
                        this.f = bundle3;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleC;
                        gz30 gz30Var;
                        ua3 ua3Var = this.b;
                        int i5 = this.c;
                        String str7 = this.d;
                        String str8 = this.e;
                        Bundle bundle4 = this.f;
                        try {
                            synchronized (ua3Var.a) {
                                gz30Var = ua3Var.i;
                            }
                            if (gz30Var == null) {
                                return tq40.c(cw40.j, do60.SERVICE_RESET_TO_NULL);
                            }
                            return ((yx30) gz30Var).b4(i5, ua3Var.g.getPackageName(), str7, str8, bundle4);
                        } catch (DeadObjectException e) {
                            db3 db3Var8 = cw40.j;
                            do60 do60Var8 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strA = nu40.a(e);
                            bundleC = tq40.c(db3Var8, do60Var8);
                            if (strA != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                            }
                            return bundleC;
                        } catch (Exception e2) {
                            db3 db3Var9 = cw40.h;
                            do60 do60Var9 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strA2 = nu40.a(e2);
                            bundleC = tq40.c(db3Var9, do60Var9);
                            if (strA2 != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                            }
                            return bundleC;
                        }
                    }
                }, 5000L, null, this.e, f());
                str2 = str6;
                bundle = bundle3;
            }
            i2 = i;
            final Bundle bundle4 = bundle2;
            final String str7 = strC;
            futureG = g(new Callable(i2, strB, str7, lp3Var, bundle4) { // from class: c570
                public final /* synthetic */ int c;
                public final /* synthetic */ String d;
                public final /* synthetic */ String e;
                public final /* synthetic */ Bundle f;

                {
                    this.f = bundle4;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleC;
                    gz30 gz30Var;
                    ua3 ua3Var = this.b;
                    int i5 = this.c;
                    String str8 = this.d;
                    String str9 = this.e;
                    Bundle bundle5 = this.f;
                    try {
                        synchronized (ua3Var.a) {
                            gz30Var = ua3Var.i;
                        }
                        if (gz30Var == null) {
                            return tq40.c(cw40.j, do60.SERVICE_RESET_TO_NULL);
                        }
                        return ((yx30) gz30Var).b4(i5, ua3Var.g.getPackageName(), str8, str9, bundle5);
                    } catch (DeadObjectException e) {
                        db3 db3Var8 = cw40.j;
                        do60 do60Var8 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strA = nu40.a(e);
                        bundleC = tq40.c(db3Var8, do60Var8);
                        if (strA != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                        }
                        return bundleC;
                    } catch (Exception e2) {
                        db3 db3Var9 = cw40.h;
                        do60 do60Var9 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strA2 = nu40.a(e2);
                        bundleC = tq40.c(db3Var9, do60Var9);
                        if (strA2 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                        }
                        return bundleC;
                    }
                }
            }, 5000L, null, this.e, f());
            str2 = str7;
            bundle = bundle4;
        } else {
            j = jNextLong;
            z = false;
            String str8 = strC;
            str = null;
            futureG = g(new yq30(this, strB, str8, (byte) 9), 5000L, null, this.e, f());
            str2 = str8;
        }
        try {
            if (futureG == null) {
                try {
                    do60 do60Var8 = do60.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    db3 db3Var8 = cw40.c;
                    C(do60Var8, db3Var8, j, z);
                    E(db3Var8);
                    return db3Var8;
                } catch (CancellationException e) {
                    e = e;
                    r7 = z;
                    r5 = j;
                    tq40.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    do60 do60Var9 = do60.LAUNCH_BILLING_FLOW_TIMEOUT;
                    db3 db3Var9 = cw40.k;
                    D(do60Var9, db3Var9, nu40.a(e), r5, r7);
                    E(db3Var9);
                    return db3Var9;
                } catch (TimeoutException e2) {
                    e = e2;
                    r7 = z;
                    r5 = j;
                    tq40.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    do60 do60Var10 = do60.LAUNCH_BILLING_FLOW_TIMEOUT;
                    db3 db3Var10 = cw40.k;
                    D(do60Var10, db3Var10, nu40.a(e), r5, r7);
                    E(db3Var10);
                    return db3Var10;
                } catch (Exception e3) {
                    e = e3;
                    r6 = z;
                    r4 = j;
                    tq40.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    do60 do60Var11 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                    db3 db3Var11 = cw40.j;
                    D(do60Var11, db3Var11, nu40.a(e), r4, r6);
                    E(db3Var11);
                    return db3Var11;
                }
            }
            boolean z6 = z;
            long j2 = j;
            Bundle bundle5 = (Bundle) futureG.get(5000L, TimeUnit.MILLISECONDS);
            int iA = tq40.a(bundle5, "BillingClient");
            String strF2 = tq40.f(bundle5, "BillingClient");
            if (iA == 0) {
                Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle5.getParcelable("BUY_INTENT"));
                intent2.putExtra("billingClientTransactionId", j2);
                intent2.putExtra("wasServiceAutoReconnected", z6);
                activity.startActivity(intent2);
                return cw40.i;
            }
            tq40.h("BillingClient", "Unable to buy item, Error response code: " + iA);
            db3 db3VarA = cw40.a(iA, strF2);
            try {
                if (bundle5 == null || (obj = bundle5.get("LOG_REASON")) == null) {
                    do60VarZzb = do60.REASON_UNSPECIFIED;
                } else if (obj instanceof Integer) {
                    do60VarZzb = do60.zzb(((Integer) obj).intValue());
                } else {
                    tq40.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                    do60VarZzb = do60.REASON_UNSPECIFIED;
                }
            } catch (Throwable th2) {
                tq40.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                do60VarZzb = do60.REASON_UNSPECIFIED;
            }
            if (do60VarZzb == do60.REASON_UNSPECIFIED) {
                do60VarZzb = do60.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            do60 do60Var12 = do60VarZzb;
            if (bundle5 == null) {
                string = str;
            } else {
                try {
                    string = bundle5.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable th3) {
                    tq40.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                    string = str;
                }
            }
            try {
                D(do60Var12, db3VarA, string, j2, z6);
                E(db3VarA);
                return db3VarA;
            } catch (CancellationException e4) {
                e = e4;
                r5 = j2;
                r7 = z6;
                tq40.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                do60 do60Var13 = do60.LAUNCH_BILLING_FLOW_TIMEOUT;
                db3 db3Var12 = cw40.k;
                D(do60Var13, db3Var12, nu40.a(e), r5, r7);
                E(db3Var12);
                return db3Var12;
            } catch (TimeoutException e5) {
                e = e5;
                r5 = j2;
                r7 = z6;
                tq40.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                do60 do60Var14 = do60.LAUNCH_BILLING_FLOW_TIMEOUT;
                db3 db3Var13 = cw40.k;
                D(do60Var14, db3Var13, nu40.a(e), r5, r7);
                E(db3Var13);
                return db3Var13;
            } catch (Exception e6) {
                e = e6;
                r4 = j2;
                r6 = z6;
                tq40.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                do60 do60Var15 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                db3 db3Var14 = cw40.j;
                D(do60Var15, db3Var14, nu40.a(e), r4, r6);
                E(db3Var14);
                return db3Var14;
            }
        } catch (CancellationException e7) {
            e = e7;
            r5 = str2;
            r7 = bundle;
        } catch (TimeoutException e8) {
            e = e8;
            r5 = str2;
            r7 = bundle;
        } catch (Exception e9) {
            e = e9;
            r4 = str2;
            r6 = bundle;
        }
    }

    public void d(ecf ecfVar, xi50 xi50Var) {
        if (g(new yq30(this, xi50Var, ecfVar, (byte) 2), 30000L, new d660(this, xi50Var, (byte) 18), s(), f()) == null) {
            db3 db3VarV = v();
            z(do60.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, db3VarV);
            fr40 fr40VarT = tl40.t();
            tl40.t();
            xi50Var.D(db3VarV, new ptr(fr40VarT));
        }
    }

    public void e(ko40 ko40Var) {
        n(ko40Var);
    }

    public final synchronized ExecutorService f() {
        ExecutorService executorServiceNewFixedThreadPool;
        executorServiceNewFixedThreadPool = this.A;
        if (executorServiceNewFixedThreadPool == null) {
            executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(tq40.a, new h440(this));
            this.A = executorServiceNewFixedThreadPool;
        }
        return executorServiceNewFixedThreadPool;
    }

    public final void h(kx50 kx50Var, db3 db3Var, do60 do60Var, Exception exc) {
        tq40.i("BillingClient", "Error in acknowledge purchase!", exc);
        B(do60Var, 3, db3Var, nu40.a(exc));
        kx50Var.o(db3Var);
    }

    public final void i(zxm zxmVar, db3 db3Var, do60 do60Var, Exception exc) {
        tq40.i("BillingClient", "getBillingConfig got an exception.", exc);
        B(do60Var, 13, db3Var, nu40.a(exc));
        zxmVar.Q(db3Var, null);
    }

    public final void j(hn60 hn60Var) {
        try {
            this.h.D(hn60Var, this.l);
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void k(wn60 wn60Var) {
        try {
            this.h.N(wn60Var, this.l);
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void l(db3 db3Var, do60 do60Var) {
        try {
            int i = nu40.a;
            cn60 cn60Var = (cn60) nu40.b(do60Var, 6, db3Var, null, ro60.BROADCAST_ACTION_UNSPECIFIED).i();
            er60 er60VarX = ir60.x();
            er60VarX.c(false);
            er60VarX.d();
            cn60Var.d(er60VarX);
            j((hn60) cn60Var.a());
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(int i) {
        String str;
        String str2;
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return;
                }
                byte b = this.b;
                if (b == 0) {
                    str = "DISCONNECTED";
                } else if (b != 1) {
                    str = b != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str = "CONNECTING";
                }
                if (i == 0) {
                    str2 = "DISCONNECTED";
                } else if (i != 1) {
                    str2 = i != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str2 = "CONNECTING";
                }
                tq40.g("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.b = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(xa3 xa3Var) {
        do60 do60Var;
        db3 db3VarU;
        db3 db3Var;
        synchronized (this.a) {
            try {
                if (r()) {
                    db3VarU = u();
                } else {
                    if (this.b == 1) {
                        tq40.h("BillingClient", "Client is already in the process of connecting to billing service.");
                        do60 do60Var2 = do60.BILLING_CLIENT_CONNECTING;
                        db3Var = cw40.d;
                        l(db3Var, do60Var2);
                    } else if (this.b == 3) {
                        tq40.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        do60 do60Var3 = do60.BILLING_CLIENT_CLOSED;
                        db3Var = cw40.j;
                        l(db3Var, do60Var3);
                    } else {
                        m(1);
                        o();
                        tq40.g("BillingClient", "Starting in-app billing setup.");
                        this.j = new nd40(this, xa3Var);
                        this.j.b();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage(a.GOOGLE_PLAY_STORE_PACKAGE);
                        List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            do60Var = do60.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, a.GOOGLE_PLAY_STORE_PACKAGE) || str2 == null) {
                                    do60Var = do60.INVALID_PHONESKY_PACKAGE;
                                    tq40.h("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.a) {
                                        try {
                                            if (this.b == 2) {
                                                db3VarU = u();
                                            } else if (this.b != 1) {
                                                tq40.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                do60 do60Var4 = do60.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                db3Var = cw40.j;
                                                l(db3Var, do60Var4);
                                            } else {
                                                nd40 nd40Var = this.j;
                                                if (this.g.bindService(intent2, nd40Var, 1)) {
                                                    tq40.g("BillingClient", "Service was bonded successfully.");
                                                    db3VarU = null;
                                                } else {
                                                    do60Var = do60.BILLING_SERVICE_BLOCKED;
                                                    tq40.h("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                do60Var = do60.INVALID_PHONESKY_PACKAGE;
                                tq40.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        m(0);
                        tq40.g("BillingClient", "Billing service unavailable on device.");
                        db3 db3Var2 = cw40.b;
                        l(db3Var2, do60Var);
                        db3VarU = db3Var2;
                    }
                    db3VarU = db3Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (db3VarU != null) {
            xa3Var.b(db3VarU);
        }
    }

    public final void o() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                    this.i = null;
                    this.j = null;
                } catch (Throwable th) {
                    try {
                        tq40.i("BillingClient", "There was an exception while unbinding service!", th);
                        this.i = null;
                        this.j = null;
                    } catch (Throwable th2) {
                        this.i = null;
                        this.j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean p() {
        try {
            tq40.g("BillingClient", "Already connected or not opted into auto reconnection.");
            f250 f250VarF = u050.f(cw40.i);
            TimeUnit.MILLISECONDS.getClass();
            int i = ((db3) f250VarF.b).a;
            if (i == 0) {
                tq40.g("BillingClient", "Reconnection succeeded with result: " + i);
            } else {
                tq40.h("BillingClient", "Reconnection failed with result: " + i);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            tq40.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        return r();
    }

    public final boolean q() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aij aijVar = this.C;
        uhj.X(aijVar, "ticker");
        int i = 1;
        uhj.Z("This stopwatch is already running.", !false);
        long jU = aijVar.U();
        long j = 30000;
        long jU2 = 30000;
        while (i <= 3) {
            try {
                if (Math.max(0L, jU2) <= 0) {
                    tq40.h("BillingClient", "No time remaining for reconnection attempt.");
                    return r();
                }
                tq40.g("BillingClient", "Already connected or not opted into auto reconnection.");
                f250 f250VarF = u050.f(cw40.i);
                timeUnit.getClass();
                int i2 = ((db3) f250VarF.b).a;
                if (i2 == 0) {
                    tq40.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return r();
                }
                tq40.h("BillingClient", "Reconnection failed with result: " + i2);
                jU2 = j - (((aijVar.U() - jU) + 0) / 1000000);
                long j2 = j;
                long jPow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (jU2 < jPow) {
                    tq40.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return r();
                }
                if (i < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jU2 = j2 - (((aijVar.U() - jU) + 0) / 1000000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        tq40.i("BillingClient", "Error sleeping during reconnection attempt: ", e);
                    }
                }
                i++;
                j = j2;
            } catch (Exception e2) {
                if (e2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                tq40.i("BillingClient", "Error during reconnection attempt: ", e2);
            }
        }
        tq40.h("BillingClient", "Max retries reached.");
        return r();
    }

    public final boolean r() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.b == 2 && this.i != null && this.j != null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final Handler s() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final t040 t(db3 db3Var, do60 do60Var, String str, Exception exc) {
        tq40.i("BillingClient", str, exc);
        B(do60Var, 7, db3Var, nu40.a(exc));
        return new t040(db3Var.a, db3Var.c, new ArrayList(), new ArrayList());
    }

    public final db3 u() {
        tq40.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        mn60 mn60VarZ = wn60.z();
        mn60VarZ.d(6);
        er60 er60VarX = ir60.x();
        er60VarX.e();
        er60VarX.c(false);
        er60VarX.d();
        mn60VarZ.c(er60VarX);
        k((wn60) mn60VarZ.a());
        return cw40.i;
    }

    public final db3 v() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return cw40.j;
                }
            }
            return cw40.h;
        }
    }

    public final void w() {
        if (TextUtils.isEmpty(null)) {
            this.g.getPackageName();
        }
    }

    public final g620 y(db3 db3Var, do60 do60Var, String str, Exception exc) {
        B(do60Var, 9, db3Var, nu40.a(exc));
        tq40.i("BillingClient", str, exc);
        return new g620(db3Var, null, false, (byte) 17);
    }

    public final void z(do60 do60Var, int i, db3 db3Var) {
        try {
            int i2 = nu40.a;
            j(nu40.b(do60Var, i, db3Var, null, ro60.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            tq40.i("BillingClient", "Unable to log.", th);
        }
    }

    public ua3(nv5 nv5Var, Context context, vc0 vc0Var) {
        long jNextLong = new Random().nextLong();
        this.B = Long.valueOf(jNextLong);
        this.C = l640.a;
        this.c = dn3.a;
        String strX = x();
        this.d = strX;
        this.g = context.getApplicationContext();
        wo60 wo60VarD = xo60.D();
        wo60VarD.i();
        if (strX != null) {
            wo60VarD.j(strX);
        }
        wo60VarD.g(this.g.getPackageName());
        wo60VarD.e(jNextLong);
        wo60VarD.h();
        wo60VarD.c(Build.VERSION.SDK_INT);
        wo60VarD.f();
        try {
            wo60VarD.d(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            tq40.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new f000(this.g, (xo60) wo60VarD.a());
        tq40.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new d9b(this.g, (bsr) null, this.h);
        this.y = nv5Var;
        this.g.getPackageName();
    }
}
