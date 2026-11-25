package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class es60 implements Runnable, q340 {
    public boolean e;
    public final boolean f;
    public final boolean g;
    public final ExecutorService h;
    public final rc2 i;
    public Context j;
    public final Context k;
    public VersionInfoParcel l;
    public final VersionInfoParcel m;
    public final boolean n;
    public byte p;
    public final Vector b = new Vector();
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();
    public final CountDownLatch o = new CountDownLatch(1);

    public es60(Context context, VersionInfoParcel versionInfoParcel) {
        this.j = context;
        this.k = context;
        this.l = versionInfoParcel;
        this.m = versionInfoParcel;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.h = executorServiceNewCachedThreadPool;
        qa40 qa40Var = xa40.p2;
        qb40 qb40Var = qb40.d;
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        this.n = zBooleanValue;
        this.i = rc2.o(context, executorServiceNewCachedThreadPool, zBooleanValue);
        qa40 qa40Var2 = xa40.m2;
        wa40 wa40Var = qb40Var.c;
        this.f = ((Boolean) wa40Var.a(qa40Var2)).booleanValue();
        this.g = ((Boolean) wa40Var.a(xa40.q2)).booleanValue();
        if (((Boolean) wa40Var.a(xa40.o2)).booleanValue()) {
            this.p = (byte) 2;
        } else {
            this.p = (byte) 1;
        }
        if (!((Boolean) wa40Var.a(xa40.s3)).booleanValue()) {
            this.e = k();
        }
        if (((Boolean) wa40Var.a(xa40.m3)).booleanValue()) {
            qp40.a.execute(this);
            return;
        }
        sp50 sp50Var = ua40.f.a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            qp40.a.execute(this);
        } else {
            run();
        }
    }

    public static final n340 p(Context context, VersionInfoParcel versionInfoParcel, boolean z, boolean z2) {
        n340 n340VarM;
        l140 l140VarZ = m140.z();
        l140VarZ.d();
        m140.D((m140) l140VarZ.c, z);
        String str = versionInfoParcel.b;
        l140VarZ.d();
        m140.E((m140) l140VarZ.c, str);
        m140 m140Var = (m140) l140VarZ.c();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        synchronized (n340.class) {
            lv50 lv50Var = new lv50();
            lv50Var.b = false;
            byte b = (byte) (lv50Var.f | 1);
            lv50Var.c = true;
            lv50Var.d = (byte) 100;
            lv50Var.e = (short) 300;
            lv50Var.f = (byte) (((byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16)) | HttpConstants.SP);
            String strC = m140Var.C();
            if (strC == null) {
                throw new NullPointerException("Null clientVersion");
            }
            lv50Var.a = strC;
            lv50Var.b = m140Var.F();
            lv50Var.f = (byte) (lv50Var.f | 1);
            n340VarM = n340.m(context, Executors.newCachedThreadPool(), lv50Var.a(), z2);
        }
        return n340VarM;
    }

    @Override // defpackage.q340
    public final void a(View view) {
        q340 q340VarM = m();
        if (q340VarM != null) {
            q340VarM.a(view);
        }
    }

    @Override // defpackage.q340
    public final String b(Context context) {
        return j(context);
    }

    @Override // defpackage.q340
    public final String c(Context context) {
        r660 r660Var = new r660(new y240(this, context, HttpConstants.CR));
        this.h.execute(r660Var);
        try {
            return (String) r660Var.get(((Integer) qb40.d.c.a(xa40.G2)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            String str = this.m.b;
            try {
                r240 r240VarZ = s240.z();
                r240VarZ.d();
                s240.B((s240) r240VarZ.c, str);
                r240VarZ.d();
                s240.A((s240) r240VarZ.c);
                String packageName = context.getPackageName();
                r240VarZ.d();
                s240.C((s240) r240VarZ.c, packageName);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                r240VarZ.d();
                s240.D((s240) r240VarZ.c, jCurrentTimeMillis);
                try {
                    long j = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                    r240VarZ.d();
                    s240.E((s240) r240VarZ.c, j);
                } catch (PackageManager.NameNotFoundException unused3) {
                    r240VarZ.d();
                    s240.E((s240) r240VarZ.c, -1L);
                }
                v240 v240VarA = h340.a(null, ((s240) r240VarZ.c()).c());
                v240VarA.d();
                w240.D((w240) v240VarA.c);
                v240VarA.d();
                w240.C((w240) v240VarA.c, 2);
                return Base64.encodeToString(((w240) v240VarA.c()).c(), 11);
            } catch (UnsupportedEncodingException | GeneralSecurityException unused4) {
                return Integer.toString(7);
            }
        }
    }

    @Override // defpackage.q340
    public final void d(int i, int i2, int i3) {
        q340 q340VarM = m();
        if (q340VarM != null) {
            n();
            q340VarM.d(i, i2, i3);
        } else {
            this.b.add(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // defpackage.q340
    public final void e(MotionEvent motionEvent) {
        q340 q340VarM = m();
        if (q340VarM == null) {
            this.b.add(new Object[]{motionEvent});
        } else {
            n();
            q340VarM.e(motionEvent);
        }
    }

    @Override // defpackage.q340
    public final void f(StackTraceElement[] stackTraceElementArr) {
        q340 q340VarM;
        q340 q340VarM2;
        if (((Boolean) qb40.d.c.a(xa40.M2)).booleanValue()) {
            if (this.o.getCount() != 0 || (q340VarM2 = m()) == null) {
                return;
            }
            q340VarM2.f(stackTraceElementArr);
            return;
        }
        if (!l() || (q340VarM = m()) == null) {
            return;
        }
        q340VarM.f(stackTraceElementArr);
    }

    @Override // defpackage.q340
    public final String g(Context context, String str, View view) {
        return h(context, str, view, null);
    }

    @Override // defpackage.q340
    public final String h(Context context, String str, View view, Activity activity) {
        if (!l()) {
            return "";
        }
        q340 q340VarM = m();
        if (((Boolean) qb40.d.c.a(xa40.na)).booleanValue()) {
            m170 m170Var = g470.A.c;
            m170.i(view, 4);
        }
        if (q340VarM == null) {
            return "";
        }
        n();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return q340VarM.h(context, str, view, activity);
    }

    @Override // defpackage.q340
    public final String i(Context context, View view, Activity activity) {
        qa40 qa40Var = xa40.ma;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (!((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            q340 q340VarM = m();
            if (((Boolean) wa40Var2.a(xa40.na)).booleanValue()) {
                m170 m170Var = g470.A.c;
                m170.i(view, 2);
            }
            return q340VarM != null ? q340VarM.i(context, view, activity) : "";
        }
        if (!l()) {
            return "";
        }
        q340 q340VarM2 = m();
        if (((Boolean) wa40Var2.a(xa40.na)).booleanValue()) {
            m170 m170Var2 = g470.A.c;
            m170.i(view, 2);
        }
        return q340VarM2 != null ? q340VarM2.i(context, view, activity) : "";
    }

    public final String j(Context context) {
        q340 q340VarM;
        if (!l() || (q340VarM = m()) == null) {
            return "";
        }
        n();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return q340VarM.b(context);
    }

    public final boolean k() {
        Context context = this.j;
        qt50 qt50Var = new qt50(this);
        lp3 lp3Var = new lp3(context, yv50.a(context, this.i), qt50Var, ((Boolean) qb40.d.c.a(xa40.n2)).booleanValue());
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (lp3.h) {
            try {
                k540 k540VarN = lp3Var.N(1);
                if (k540VarN == null) {
                    lp3Var.L(4025, jCurrentTimeMillis);
                    return false;
                }
                File fileG = lp3Var.G(k540VarN.H());
                if (!new File(fileG, "pcam.jar").exists()) {
                    lp3Var.L(4026, jCurrentTimeMillis);
                    return false;
                }
                if (new File(fileG, "pcbc").exists()) {
                    lp3Var.L(5019, jCurrentTimeMillis);
                    return true;
                }
                lp3Var.L(4027, jCurrentTimeMillis);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean l() {
        try {
            this.o.await();
            return true;
        } catch (InterruptedException e) {
            zvz.X("Interrupted during GADSignals creation.", e);
            return false;
        }
    }

    public final q340 m() {
        return ((!this.f || this.e) ? this.p : (byte) 1) == 2 ? (q340) this.d.get() : (q340) this.c.get();
    }

    public final void n() {
        q340 q340VarM = m();
        Vector<Object[]> vector = this.b;
        if (vector.isEmpty() || q340VarM == null) {
            return;
        }
        for (Object[] objArr : vector) {
            int length = objArr.length;
            if (length == 1) {
                q340VarM.e((MotionEvent) objArr[0]);
            } else if (length == 3) {
                q340VarM.d(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        vector.clear();
    }

    public final void o(boolean z) {
        String str = this.l.b;
        Context context = this.j;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        l140 l140VarZ = m140.z();
        l140VarZ.d();
        m140.D((m140) l140VarZ.c, z);
        l140VarZ.d();
        m140.E((m140) l140VarZ.c, str);
        this.c.set(w340.u(context, new wgw((m140) l140VarZ.c())));
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            qa40 qa40Var = xa40.s3;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                this.e = k();
            }
            boolean z2 = this.l.e;
            boolean z3 = false;
            if (!((Boolean) qb40Var.c.a(xa40.W0)).booleanValue() && z2) {
                z3 = true;
            }
            if (((!this.f || this.e) ? this.p : (byte) 1) == 1) {
                o(z3);
                if (this.p == 2) {
                    this.h.execute(new m62(this, z3, (byte) 5));
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    n340 n340VarP = p(this.j, this.l, z3, this.n);
                    this.d.set(n340VarP);
                    if (this.g) {
                        synchronized (n340VarP) {
                            z = n340VarP.q;
                        }
                        if (!z) {
                            this.p = (byte) 1;
                            o(z3);
                        }
                    }
                } catch (NullPointerException e) {
                    this.p = (byte) 1;
                    o(z3);
                    this.i.u(2031, System.currentTimeMillis() - jCurrentTimeMillis, e);
                }
            }
            this.o.countDown();
            this.j = null;
            this.l = null;
        } catch (Throwable th) {
            this.o.countDown();
            this.j = null;
            this.l = null;
            throw th;
        }
    }
}
