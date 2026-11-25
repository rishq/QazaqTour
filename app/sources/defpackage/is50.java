package defpackage;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzduh;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class is50 implements Runnable {
    public static final Object j = new Object();
    public static final Object k = new Object();
    public static final Object l = new Object();
    public static Boolean m;
    public final Context b;
    public final VersionInfoParcel c;
    public int f;
    public final n950 g;
    public final List h;
    public final ms50 d = ps50.A();
    public String e = "";
    public boolean i = false;

    public is50(Context context, VersionInfoParcel versionInfoParcel, n950 n950Var, u4u u4uVar) {
        this.b = context;
        this.c = versionInfoParcel;
        this.g = n950Var;
        if (((Boolean) qb40.d.c.a(xa40.y8)).booleanValue()) {
            this.h = m170.y();
        } else {
            m160 m160Var = o160.c;
            this.h = g260.f;
        }
    }

    public static boolean a() {
        boolean zBooleanValue;
        synchronized (j) {
            try {
                Boolean boolValueOf = m;
                if (boolValueOf == null) {
                    if (((Boolean) xb40.b.e()).booleanValue()) {
                        boolValueOf = Boolean.valueOf(Math.random() < ((Double) xb40.a.e()).doubleValue());
                        m = boolValueOf;
                    } else {
                        boolValueOf = Boolean.FALSE;
                        m = boolValueOf;
                    }
                }
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public final void b(fs50 fs50Var) {
        qp40.a.a(new m650((Object) this, (Object) fs50Var, (byte) 8));
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrC;
        if (a()) {
            Object obj = k;
            synchronized (obj) {
                try {
                    if (((ps50) this.d.c).z() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            bArrC = ((ps50) this.d.c()).c();
                            ms50 ms50Var = this.d;
                            ms50Var.d();
                            ps50.C((ps50) ms50Var.c);
                        }
                        de50 de50Var = new de50((String) qb40.d.c.a(xa40.s8), 60000, new HashMap(), bArrC, "application/x-protobuf");
                        Context context = this.b;
                        String str = this.c.b;
                        Binder.getCallingUid();
                        new fe50(context, str).a(de50Var);
                    } catch (Exception e) {
                        if ((e instanceof zzduh) && ((zzduh) e).b == 3) {
                            return;
                        }
                        g470.A.g.g("CuiMonitor.sendCuiPing", e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
