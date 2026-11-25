package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o1f implements Handler.Callback {
    public static final Status q = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status r = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object s = new Object();
    public static o1f t;
    public TelemetryData d;
    public gp30 e;
    public final Context f;
    public final GoogleApiAvailability g;
    public final fzq h;
    public final ap30 o;
    public volatile boolean p;
    public long b = 10000;
    public boolean c = false;
    public final AtomicInteger i = new AtomicInteger(1);
    public final AtomicInteger j = new AtomicInteger(0);
    public final ConcurrentHashMap k = new ConcurrentHashMap(5, 0.75f, 1);
    public zm30 l = null;
    public final o52 m = new o52(0);
    public final o52 n = new o52(0);

    public o1f(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.p = true;
        this.f = context;
        ap30 ap30Var = new ap30(looper, this);
        this.o = ap30Var;
        this.g = googleApiAvailability;
        this.h = new fzq(googleApiAvailability);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = cn3.o;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            cn3.o = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.p = false;
        }
        ap30Var.sendMessage(ap30Var.obtainMessage(6));
    }

    public static Status c(ti1 ti1Var, ConnectionResult connectionResult) {
        String str = ti1Var.b.b;
        String strValueOf = String.valueOf(connectionResult);
        return new Status(17, rr4.r(new StringBuilder(str.length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), connectionResult.d, connectionResult);
    }

    public static o1f d(Context context) {
        o1f o1fVar;
        HandlerThread handlerThread;
        synchronized (s) {
            o1fVar = t;
            if (o1fVar == null) {
                synchronized (f1f.a) {
                    try {
                        handlerThread = f1f.c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            f1f.c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = f1f.c;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                o1f o1fVar2 = new o1f(context.getApplicationContext(), handlerThread.getLooper(), GoogleApiAvailability.getInstance());
                t = o1fVar2;
                o1fVar = o1fVar2;
            }
        }
        return o1fVar;
    }

    public final hn30 a(k1f k1fVar) {
        ti1 apiKey = k1fVar.getApiKey();
        ConcurrentHashMap concurrentHashMap = this.k;
        hn30 hn30Var = (hn30) concurrentHashMap.get(apiKey);
        if (hn30Var == null) {
            hn30Var = new hn30(this, k1fVar);
            concurrentHashMap.put(apiKey, hn30Var);
        }
        if (hn30Var.c.requiresSignIn()) {
            this.n.add(apiKey);
        }
        hn30Var.o();
        return hn30Var;
    }

    public final void b(hey heyVar, int i, k1f k1fVar) {
        nn30 nn30VarA;
        if (i == 0 || (nn30VarA = nn30.a(this, i, k1fVar.getApiKey())) == null) {
            return;
        }
        w470 w470Var = heyVar.a;
        ap30 ap30Var = this.o;
        Objects.requireNonNull(ap30Var);
        w470Var.addOnCompleteListener(new c71(ap30Var, (byte) 4), nn30VarA);
    }

    public final void e(zm30 zm30Var) {
        synchronized (s) {
            try {
                if (this.l != zm30Var) {
                    this.l = zm30Var;
                    this.m.clear();
                }
                this.m.addAll(zm30Var.g);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f() {
        int i;
        if (this.c) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = zvt.a().a;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.c) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.h.c;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(203400000, -1);
        }
        return i == -1 || i == 0;
    }

    public final w470 g(k1f k1fVar, jps jpsVar, vc10 vc10Var, Runnable runnable) {
        hey heyVar = new hey();
        b(heyVar, jpsVar.b, k1fVar);
        sn30 sn30Var = new sn30(new jo30(new tn30(jpsVar, vc10Var, runnable), heyVar), this.j.get(), k1fVar);
        ap30 ap30Var = this.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(8, sn30Var));
        return heyVar.a;
    }

    public final void h(ConnectionResult connectionResult, int i) {
        if (this.g.zad(this.f, connectionResult, i)) {
            return;
        }
        ap30 ap30Var = this.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(5, i, 0, connectionResult));
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x0323  */
    /* JADX WARN: Code duplicated, block: B:152:0x032d  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v9 hn30, still in use, count: 2, list:
          (r3v9 hn30) from 0x02e4: IGET (r3v9 hn30) A[WRAPPED] (LINE:741) hn30.h int
          (r3v9 hn30) from 0x02ea: PHI (r3 I:??) = (r3v6 hn30), (r3v9 hn30) binds: [B:144:0x02e9, B:208:0x02ea] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r14) {
        /*
            Method dump skipped, instruction units count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1f.handleMessage(android.os.Message):boolean");
    }
}
