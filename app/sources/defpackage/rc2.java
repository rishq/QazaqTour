package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.SparseArray;
import com.bumptech.glide.a;
import com.google.android.gms.internal.ads.zzaoy;
import com.google.android.gms.tasks.Task;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback;
import com.mapbox.maps.MapboxLogger;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rc2 implements GeofencingUtilsUserConsentResponseCallback, mzn, p0f, e7c, iys, ka50, w570 {
    public static volatile byte f = 1;
    public boolean b;
    public final Object c;
    public Object d;
    public final Object e;

    public rc2(Context context, Looper looper, Looper looper2, g2b g2bVar) {
        this.c = context.getApplicationContext();
        this.e = new n3y(new Handler(looper, null));
        this.d = new qc2(this, new n3y(new Handler(looper2, null)), g2bVar);
    }

    public static void f(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f2 = fArr2[10];
        float f3 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
        float f4 = fArr2[10] / fSqrt;
        fArr[0] = f4;
        float f5 = fArr2[8];
        fArr[2] = f5 / fSqrt;
        fArr[8] = (-f5) / fSqrt;
        fArr[10] = f4;
    }

    public static rc2 o(Context context, Executor executor, boolean z) {
        hey heyVar = new hey();
        if (z) {
            executor.execute(new l650(context, heyVar, (byte) 9));
        } else {
            executor.execute(new wr30(heyVar, (byte) 1));
        }
        return new rc2(context, executor, heyVar.a, z);
    }

    @Override // defpackage.e7c
    public void E() {
        SparseArray sparseArray = (SparseArray) this.e;
        ((e7c) this.c).E();
        if (this.b) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((mox) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    @Override // defpackage.e7c
    public jbz I(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.e;
        e7c e7cVar = (e7c) this.c;
        if (i2 != 3 && i2 != 5) {
            this.b = true;
        }
        if (i2 != 3) {
            return e7cVar.I(i, i2);
        }
        mox moxVar = (mox) sparseArray.get(i);
        if (moxVar != null) {
            return moxVar;
        }
        mox moxVar2 = new mox(e7cVar.I(i, i2), (iox) this.d);
        sparseArray.put(i, moxVar2);
        return moxVar2;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        if (!this.b) {
            ((mzn) this.c).a();
        } else {
            this.b = false;
            ((oin) this.d).b(this);
        }
    }

    @Override // defpackage.ka50
    /* JADX INFO: renamed from: b */
    public synchronized tpi mo405b() {
        return (tpi) this.d;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.set((e74) this.e, cj9Var);
    }

    public void d() {
        ((xh9) this.e).b(this, false);
    }

    @Override // defpackage.w570
    public g260 e(int i, ri40 ri40Var, int[] iArr) {
        h570 h570Var = new h570((z570) this.c);
        int i2 = ((int[]) this.e)[i];
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i3 = 0;
        int i4 = 0;
        while (i3 < ri40Var.a) {
            int i5 = i;
            ri40 ri40Var2 = ri40Var;
            i570 i570Var = new i570(i5, ri40Var2, i3, (t570) this.d, iArr[i3], this.b, h570Var);
            int length = objArrCopyOf.length;
            int i6 = i4 + 1;
            int iD = i160.d(length, i6);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i4] = i570Var;
            i3++;
            i4 = i6;
            i = i5;
            ri40Var = ri40Var2;
        }
        return o160.s(i4, objArrCopyOf);
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        if (this.b) {
            this.b = false;
        }
        ((mzn) this.c).g(obj);
    }

    @Override // defpackage.p0f
    public Object get() {
        if (this.b) {
            k530.f("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        Trace.beginSection(u9z.f("Glide registry"));
        this.b = true;
        try {
            return r9j.H((a) this.c, (List) this.d, (kf60) this.e);
        } finally {
            this.b = false;
            Trace.endSection();
        }
    }

    public File h() {
        File file;
        synchronized (((xh9) this.e)) {
            try {
                qh9 qh9Var = (qh9) this.c;
                if (qh9Var.f != this) {
                    throw new IllegalStateException();
                }
                if (!qh9Var.e) {
                    ((boolean[]) this.d)[0] = true;
                }
                file = qh9Var.d[0];
                ((xh9) this.e).b.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    @Override // defpackage.ka50
    public void i() {
        rpi rpiVar;
        synchronized (this) {
            this.b = false;
            rpiVar = ((tpi) this.d).b;
        }
        if (rpiVar != null) {
            ((lu40) this.e).doUnregisterEventListener(rpiVar, 2441);
        }
    }

    @Override // defpackage.ka50
    public synchronized void j(tpi tpiVar) {
        tpi tpiVar2 = (tpi) this.d;
        if (tpiVar2 != tpiVar) {
            tpiVar2.b = null;
            this.d = tpiVar;
        }
    }

    public w0r k(int i, long j, tuc tucVar, boolean z, Function1 function1) {
        x0r x0rVar = (x0r) this.e;
        boolean z2 = x0rVar instanceof p81;
        w0r w0rVar = new w0r(this, i, tucVar, function1);
        w0rVar.d = new b96(j);
        if (!z2) {
            x0rVar.a(w0rVar);
        } else if (z) {
            p81 p81Var = (p81) x0rVar;
            p81Var.c.add(new u5r(1, w0rVar));
            if (!p81Var.d) {
                p81Var.d = true;
                p81Var.b.post(p81Var);
            }
        } else {
            p81 p81Var2 = (p81) x0rVar;
            p81Var2.c.add(new u5r(0, w0rVar));
            if (!p81Var2.d) {
                p81Var2.d = true;
                p81Var2.b.post(p81Var2);
            }
        }
        j61.z0(i, "compose:lazy:schedule_prefetch:index");
        return w0rVar;
    }

    public void l() {
        if (this.b) {
            ((n3y) this.e).e(new a7(this, (byte) 9));
            this.b = false;
        }
    }

    @Override // defpackage.e7c
    public void m(vav vavVar) {
        ((e7c) this.c).m(vavVar);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        rpi rpiVar;
        boolean z;
        zg50 zg50Var = (zg50) mh1Var;
        synchronized (this) {
            rpiVar = ((tpi) this.d).b;
            z = this.b;
            ((tpi) this.d).b = null;
        }
        if (rpiVar == null) {
            heyVar.b(Boolean.FALSE);
        } else {
            ((kt40) this.c).e(zg50Var, rpiVar, z, heyVar);
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        ((mzn) this.c).onError(th);
    }

    public String p() {
        if (!this.b) {
            this.b = true;
            this.d = ((uj60) this.e).c2().getString((String) this.c, null);
        }
        return (String) this.d;
    }

    public qm60 q(long j, String str) {
        Long lValueOf = Long.valueOf(j);
        Object obj = qm60.g;
        return new qm60(this, str, lValueOf, (byte) 0);
    }

    public qm60 r(String str, String str2) {
        Object obj = qm60.g;
        return new qm60(this, str, str2, (byte) 3);
    }

    @Override // com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback
    public void run(Expected expected) {
        expected.getClass();
        d74 d74Var = (d74) this.c;
        ect ectVar = gct.c;
        d74Var.resumeWith(expected.getError());
        uhl uhlVar = ((hpj) this.d).c;
        yb2 yb2Var = (yb2) this.e;
        ((nqw) uhlVar).setValue(new mpj(yb2Var.a().b.getUserTelemetryRequestState(), yb2Var.a().c.getUserConsent()));
        MapboxLogger.logD("MapboxAttributionScope", "User set geofencingUserConsentState: " + this.b + ", error: " + expected.getError());
    }

    public qm60 s(String str, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Object obj = qm60.g;
        return new qm60(this, str, boolValueOf, (byte) 2);
    }

    public void t(String str) {
        SharedPreferences.Editor editorEdit = ((uj60) this.e).c2().edit();
        editorEdit.putString((String) this.c, str);
        editorEdit.apply();
        this.d = str;
    }

    public void u(int i, long j, Exception exc) {
        w(i, j, exc, null, null);
    }

    public void v(int i, long j) {
        w(i, j, null, null, null);
    }

    public Task w(final int i, long j, Exception exc, String str, String str2) {
        if (!this.b) {
            return ((Task) this.e).continueWith((Executor) this.d, new sju((byte) 29));
        }
        Context context = (Context) this.c;
        final o140 o140VarZ = r140.z();
        String packageName = context.getPackageName();
        o140VarZ.d();
        r140.A((r140) o140VarZ.c, packageName);
        o140VarZ.d();
        r140.E((r140) o140VarZ.c, j);
        byte b = f;
        o140VarZ.d();
        r140.G((r140) o140VarZ.c, b);
        if (exc != null) {
            Object obj = h060.a;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            o140VarZ.d();
            r140.F((r140) o140VarZ.c, string);
            String name = exc.getClass().getName();
            o140VarZ.d();
            r140.D((r140) o140VarZ.c, name);
        }
        if (str2 != null) {
            o140VarZ.d();
            r140.B((r140) o140VarZ.c, str2);
        }
        if (str != null) {
            o140VarZ.d();
            r140.C((r140) o140VarZ.c, str);
        }
        return ((Task) this.e).continueWith((Executor) this.d, new wk6() { // from class: kv50
            @Override // defpackage.wk6
            public final Object l(Task task) {
                if (!task.isSuccessful()) {
                    return Boolean.FALSE;
                }
                nw50 nw50Var = (nw50) task.getResult();
                byte[] bArrC = ((r140) o140VarZ.c()).c();
                nw50Var.getClass();
                bq8 bq8Var = new bq8(nw50Var, bArrC);
                bq8Var.b = i;
                bq8Var.o();
                return Boolean.TRUE;
            }
        });
    }

    public /* synthetic */ rc2(Object obj, Object obj2, Object obj3, boolean z) {
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public rc2(Object obj, a040 a040Var) {
        this.b = false;
        this.c = obj;
        this.d = a040Var;
        this.e = null;
    }

    public /* synthetic */ rc2(z570 z570Var, t570 t570Var, boolean z, int[] iArr) {
        this.c = z570Var;
        this.d = t570Var;
        this.b = z;
        this.e = iArr;
    }

    public rc2(lu40 lu40Var, tpi tpiVar, kt40 kt40Var) {
        this.e = lu40Var;
        this.b = true;
        this.d = tpiVar;
        this.c = kt40Var;
    }

    public rc2(uj60 uj60Var, String str) {
        this.e = uj60Var;
        cn1.u(str);
        this.c = str;
    }

    public rc2(Uri uri, String str, String str2, boolean z, boolean z2) {
        this.c = uri;
        this.d = str;
        this.e = str2;
        this.b = z;
    }

    public rc2(wic wicVar, g1s g1sVar, ofy ofyVar, boolean z) {
        wicVar.getClass();
        ofyVar.getClass();
        this.c = wicVar;
        this.d = g1sVar;
        this.e = ofyVar;
        this.b = z;
    }

    public rc2(ixn ixnVar) {
        this.c = ixnVar;
        this.d = new iyu((byte) 3);
        this.e = new ArrayList();
    }

    public rc2() {
        this.c = new float[16];
        this.d = new float[16];
        this.e = new quy((byte) 0);
    }

    public rc2(mzn mznVar, oin oinVar) {
        this.c = mznVar;
        this.d = oinVar;
        this.b = true;
        this.e = new e74((byte) 3);
    }

    public rc2(e7c e7cVar, iox ioxVar) {
        this.c = e7cVar;
        this.d = ioxVar;
        this.e = new SparseArray();
    }

    public rc2(zzaoy zzaoyVar) {
        this.b = false;
        this.c = null;
        this.d = null;
        this.e = zzaoyVar;
    }

    public rc2(a aVar, List list, kf60 kf60Var) {
        this.c = aVar;
        this.d = list;
        this.e = kf60Var;
    }

    public rc2(yna ynaVar, ugw ugwVar) {
        this.e = new vgw(this, (byte) 0);
        this.d = ynaVar;
        this.c = ugwVar;
    }

    public rc2(izh izhVar, ehx ehxVar, x0r x0rVar) {
        this.c = izhVar;
        this.d = ehxVar;
        this.e = x0rVar;
        this.b = true;
    }

    public rc2(xh9 xh9Var, qh9 qh9Var) {
        this.e = xh9Var;
        this.c = qh9Var;
        this.d = qh9Var.e ? null : new boolean[xh9Var.h];
    }
}
