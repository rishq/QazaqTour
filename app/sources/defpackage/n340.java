package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import ch.qos.logback.classic.Level;
import com.google.android.gms.internal.ads.zzfnh;
import com.google.android.gms.internal.ads.zzfnl;
import com.google.android.gms.internal.ads.zzgwz;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n340 implements q340 {
    public static n340 s;
    public final Context b;
    public final uc50 c;
    public final lp3 d;
    public final mw50 e;
    public final m45 f;
    public final rc2 g;
    public final Executor h;
    public final ypu i;
    public final p440 k;
    public final gb3 l;
    public final cc4 m;
    public volatile boolean p;
    public volatile boolean q;
    public final int r;
    public volatile long n = 0;
    public final Object o = new Object();
    public final CountDownLatch j = new CountDownLatch(1);

    public n340(Context context, rc2 rc2Var, uc50 uc50Var, lp3 lp3Var, mw50 mw50Var, m45 m45Var, Executor executor, gjk gjkVar, int i, p440 p440Var, gb3 gb3Var, cc4 cc4Var) {
        this.q = false;
        this.b = context;
        this.g = rc2Var;
        this.c = uc50Var;
        this.d = lp3Var;
        this.e = mw50Var;
        this.f = m45Var;
        this.h = executor;
        this.r = i;
        this.k = p440Var;
        this.l = gb3Var;
        this.m = cc4Var;
        this.q = false;
        this.i = new ypu(gjkVar);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d0 A[Catch: all -> 0x0098, zzgwz -> 0x009b, TryCatch #2 {zzgwz -> 0x009b, blocks: (B:6:0x001d, B:8:0x002b, B:12:0x0031, B:13:0x003f, B:15:0x004d, B:17:0x005b, B:20:0x0068, B:32:0x009e, B:36:0x00b7, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00eb, B:48:0x00ee, B:39:0x00c1, B:40:0x00c8, B:23:0x006f, B:25:0x0085, B:49:0x00f8, B:50:0x0105, B:51:0x0112), top: B:58:0x001d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8 A[Catch: all -> 0x0098, zzgwz -> 0x009b, TryCatch #2 {zzgwz -> 0x009b, blocks: (B:6:0x001d, B:8:0x002b, B:12:0x0031, B:13:0x003f, B:15:0x004d, B:17:0x005b, B:20:0x0068, B:32:0x009e, B:36:0x00b7, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00eb, B:48:0x00ee, B:39:0x00c1, B:40:0x00c8, B:23:0x006f, B:25:0x0085, B:49:0x00f8, B:50:0x0105, B:51:0x0112), top: B:58:0x001d, outer: #0 }] */
    public static void j(n340 n340Var) {
        String strH;
        String strG;
        int length;
        boolean zP;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f2w f2wVarN = n340Var.n();
        if (f2wVarN != null) {
            strH = ((k540) f2wVarN.c).H();
            strG = ((k540) f2wVarN.c).G();
        } else {
            strH = null;
            strG = null;
        }
        try {
            try {
                zzfnh zzfnhVarB = rv50.b(n340Var.b, n340Var.r, strH, strG, n340Var.g);
                byte[] bArr = zzfnhVarB.c;
                if (bArr == null || (length = bArr.length) == 0) {
                    n340Var.g.v(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        xg60 xg60VarA = bh60.A(bArr, 0, length);
                        jh60 jh60Var = jh60.b;
                        si60 si60Var = si60.c;
                        e540 e540VarZ = e540.z(xg60VarA, jh60.c);
                        if (e540VarZ.A().H().isEmpty() || e540VarZ.A().G().isEmpty() || e540VarZ.B().d().length == 0) {
                            n340Var.g.v(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            f2w f2wVarN2 = n340Var.n();
                            if (f2wVarN2 != null) {
                                k540 k540Var = (k540) f2wVarN2.c;
                                if (e540VarZ.A().H().equals(k540Var.H()) && e540VarZ.A().G().equals(k540Var.G())) {
                                    n340Var.g.v(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                            }
                            ypu ypuVar = n340Var.i;
                            int i = zzfnhVarB.d;
                            if (!((Boolean) qb40.d.c.a(xa40.l2)).booleanValue()) {
                                zP = n340Var.c.p(e540VarZ, ypuVar);
                            } else if (i == 3) {
                                zP = n340Var.d.C(e540VarZ);
                            } else if (i == 4) {
                                zP = n340Var.d.E(e540VarZ, ypuVar);
                            } else {
                                n340Var.g.v(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zP) {
                                f2w f2wVarN3 = n340Var.n();
                                if (f2wVarN3 != null) {
                                    if (n340Var.e.b(f2wVarN3)) {
                                        n340Var.q = true;
                                    }
                                    n340Var.n = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                n340Var.g.v(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        n340Var.g.v(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } finally {
                n340Var.j.countDown();
            }
        } catch (zzgwz e) {
            n340Var.g.u(4002, System.currentTimeMillis() - jCurrentTimeMillis, e);
        }
    }

    public static synchronized n340 m(Context context, ExecutorService executorService, mv50 mv50Var, boolean z) {
        try {
            if (s == null) {
                rc2 rc2VarO = rc2.o(context, executorService, z);
                qa40 qa40Var = xa40.o3;
                qb40 qb40Var = qb40.d;
                z340 z340VarA = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue() ? z340.A(context) : null;
                p440 p440VarA = ((Boolean) qb40Var.c.a(xa40.p3)).booleanValue() ? p440.a(context, executorService) : null;
                gb3 gb3Var = ((Boolean) qb40Var.c.a(xa40.D2)).booleanValue() ? new gb3() : null;
                cc4 cc4Var = ((Boolean) qb40Var.c.a(xa40.L2)).booleanValue() ? new cc4() : null;
                gi40 gi40Var = new gi40(context, executorService, rc2VarO, new tv50());
                w470 w470VarB = Tasks.b(executorService, new im50(gi40Var, (byte) 9));
                byte b = 21;
                w470VarB.addOnFailureListener(executorService, new vo30(gi40Var, b));
                gi40Var.f = w470VarB;
                c440 c440Var = new c440(context);
                m45 m45Var = new m45(mv50Var, gi40Var, new n440(context, c440Var), c440Var, z340VarA, p440VarA, gb3Var, cc4Var);
                int iA = yv50.a(context, rc2VarO);
                gjk gjkVar = new gjk(b);
                n340 n340Var = new n340(context, rc2VarO, new uc50(context, iA), new lp3(context, iA, new w030((Object) rc2VarO, (byte) 5), ((Boolean) qb40Var.c.a(xa40.n2)).booleanValue()), new mw50(context, m45Var, rc2VarO, gjkVar), m45Var, executorService, gjkVar, iA, p440VarA, gb3Var, cc4Var);
                s = n340Var;
                n340Var.k();
                s.l();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s;
    }

    @Override // defpackage.q340
    public final void a(View view) {
        ((n440) this.f.d).a(view);
    }

    @Override // defpackage.q340
    public final String b(Context context) {
        String strN;
        p440 p440Var = this.k;
        if (p440Var != null && p440Var.d) {
            p440Var.b = System.currentTimeMillis();
        }
        if (((Boolean) qb40.d.c.a(xa40.D2)).booleanValue()) {
            gb3 gb3Var = this.l;
            gb3Var.b = gb3Var.a;
            gb3Var.a = SystemClock.uptimeMillis();
        }
        l();
        gi40 gi40VarA = this.e.a();
        if (gi40VarA == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (gi40VarA) {
            HashMap mapZ = ((m45) gi40VarA.e).z();
            mapZ.put("f", "q");
            mapZ.put("ctx", context);
            mapZ.put("aid", null);
            strN = gi40.N(gi40VarA.O(mapZ));
        }
        this.g.w(5001, System.currentTimeMillis() - jCurrentTimeMillis, null, strN, null);
        return strN;
    }

    @Override // defpackage.q340
    public final String c(Context context) {
        return "19";
    }

    @Override // defpackage.q340
    public final void d(int i, int i2, int i3) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) qb40.d.c.a(xa40.Db)).booleanValue() || (displayMetrics = this.b.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i;
        float f2 = displayMetrics.density;
        float f3 = i2;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        e(motionEventObtain);
        motionEventObtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        e(motionEventObtain2);
        motionEventObtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i3, 1, f * f5, f3 * f5, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        e(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // defpackage.q340
    public final void e(MotionEvent motionEvent) {
        gi40 gi40VarA = this.e.a();
        if (gi40VarA != null) {
            try {
                gi40VarA.C(motionEvent);
            } catch (zzfnl e) {
                this.g.u(e.b, -1L, e);
            }
        }
    }

    @Override // defpackage.q340
    public final void f(StackTraceElement[] stackTraceElementArr) {
        cc4 cc4Var = this.m;
        if (cc4Var != null) {
            cc4Var.b = new ArrayList(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // defpackage.q340
    public final String g(Context context, String str, View view) {
        return h(context, str, view, null);
    }

    @Override // defpackage.q340
    public final String h(Context context, String str, View view, Activity activity) {
        String strN;
        p440 p440Var = this.k;
        if (p440Var != null && p440Var.d) {
            p440Var.b = System.currentTimeMillis();
        }
        if (((Boolean) qb40.d.c.a(xa40.D2)).booleanValue()) {
            gb3 gb3Var = this.l;
            gb3Var.h = gb3Var.g;
            gb3Var.g = SystemClock.uptimeMillis();
        }
        l();
        gi40 gi40VarA = this.e.a();
        if (gi40VarA == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (gi40VarA) {
            m45 m45Var = (m45) gi40VarA.e;
            n440 n440Var = (n440) m45Var.d;
            HashMap mapZ = m45Var.z();
            if (n440Var.m <= -2) {
                WeakReference weakReference = n440Var.i;
                if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                    n440Var.m = -3L;
                }
            }
            mapZ.put("lts", Long.valueOf(n440Var.m));
            mapZ.put("f", "c");
            mapZ.put("ctx", context);
            mapZ.put("cs", str);
            mapZ.put("aid", null);
            mapZ.put("view", view);
            mapZ.put("act", activity);
            strN = gi40.N(gi40VarA.O(mapZ));
        }
        this.g.w(Level.TRACE_INT, System.currentTimeMillis() - jCurrentTimeMillis, null, strN, null);
        return strN;
    }

    @Override // defpackage.q340
    public final String i(Context context, View view, Activity activity) {
        String strN;
        p440 p440Var = this.k;
        if (p440Var != null && p440Var.d) {
            p440Var.b = System.currentTimeMillis();
        }
        if (((Boolean) qb40.d.c.a(xa40.D2)).booleanValue()) {
            this.l.c(context, view);
        }
        l();
        gi40 gi40VarA = this.e.a();
        if (gi40VarA == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (gi40VarA) {
            m45 m45Var = (m45) gi40VarA.e;
            cc4 cc4Var = (cc4) m45Var.i;
            HashMap mapZ = m45Var.z();
            if (cc4Var != null) {
                List list = cc4Var.b;
                cc4Var.b = Collections.EMPTY_LIST;
                mapZ.put("vst", list);
            }
            mapZ.put("f", "v");
            mapZ.put("ctx", context);
            mapZ.put("aid", null);
            mapZ.put("view", view);
            mapZ.put("act", activity);
            strN = gi40.N(gi40VarA.O(mapZ));
        }
        this.g.w(5002, System.currentTimeMillis() - jCurrentTimeMillis, null, strN, null);
        return strN;
    }

    public final synchronized void k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f2w f2wVarN = n();
        if (f2wVarN == null) {
            this.g.v(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.e.b(f2wVarN)) {
            this.q = true;
            this.j.countDown();
        }
    }

    public final void l() {
        f2w f2wVar;
        if (this.p) {
            return;
        }
        synchronized (this.o) {
            try {
                if (!this.p) {
                    if ((System.currentTimeMillis() / 1000) - this.n < 3600) {
                        return;
                    }
                    mw50 mw50Var = this.e;
                    synchronized (mw50Var.e) {
                        try {
                            gi40 gi40Var = mw50Var.d;
                            f2wVar = gi40Var != null ? (f2w) gi40Var.c : null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (f2wVar == null || ((k540) f2wVar.c).A() - (System.currentTimeMillis() / 1000) < 3600) {
                        int i = this.r - 1;
                        if (i == 2 || i == 4 || i == 5 || i == 6 || i == 7) {
                            this.h.execute(new vd(this, (byte) 29));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final f2w n() {
        int i = this.r - 1;
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return null;
        }
        if (!((Boolean) qb40.d.c.a(xa40.l2)).booleanValue()) {
            uc50 uc50Var = this.c;
            k540 k540VarS = uc50Var.s(1);
            if (k540VarS == null) {
                return null;
            }
            String strH = k540VarS.H();
            File fileI = jw50.i(strH, "pcam.jar", uc50Var.v());
            if (!fileI.exists()) {
                fileI = jw50.i(strH, "pcam", uc50Var.v());
            }
            return new f2w(k540VarS, fileI, jw50.i(strH, "pcbc", uc50Var.v()), jw50.i(strH, "pcopt", uc50Var.v()));
        }
        lp3 lp3Var = this.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (lp3.h) {
            try {
                k540 k540VarN = lp3Var.N(1);
                if (k540VarN == null) {
                    lp3Var.L(4022, jCurrentTimeMillis);
                    return null;
                }
                File fileG = lp3Var.G(k540VarN.H());
                File file = new File(fileG, "pcam.jar");
                if (!file.exists()) {
                    file = new File(fileG, "pcam");
                }
                File file2 = new File(fileG, "pcbc");
                File file3 = new File(fileG, "pcopt");
                lp3Var.L(5016, jCurrentTimeMillis);
                return new f2w(k540VarN, file, file2, file3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
