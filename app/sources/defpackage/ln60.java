package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzdw;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ln60 implements sp60 {
    public static volatile ln60 J;
    public long A;
    public volatile Boolean B;
    public final Boolean C;
    public final Boolean D;
    public volatile boolean E;
    public int F;
    public int G;
    public final long I;
    public final Context b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final sju g;
    public final wu30 h;
    public final uj60 i;
    public final qc60 j;
    public final dn60 k;
    public final vv60 l;
    public final qy60 m;
    public final o960 n;
    public final vl8 o;
    public final cu60 p;
    public final uq60 q;
    public final r740 r;
    public final wt60 s;
    public final String t;
    public q860 u;
    public ou60 v;
    public m640 w;
    public e960 x;
    public Boolean z;
    public boolean y = false;
    public final AtomicInteger H = new AtomicInteger(0);

    public ln60(zzq zzqVar) {
        Context context;
        Bundle bundle;
        boolean z = false;
        Context context2 = zzqVar.a;
        sju sjuVar = new sju((byte) 11);
        this.g = sjuVar;
        t950.a = sjuVar;
        this.b = context2;
        this.c = zzqVar.b;
        this.d = (String) zzqVar.e;
        this.e = (String) zzqVar.f;
        this.f = zzqVar.d;
        this.B = (Boolean) zzqVar.g;
        this.t = (String) zzqVar.j;
        this.E = true;
        zzdw zzdwVar = (zzdw) zzqVar.h;
        if (zzdwVar != null && (bundle = zzdwVar.h) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.C = (Boolean) obj;
            }
            Object obj2 = zzdwVar.h.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.D = (Boolean) obj2;
            }
        }
        if (qm60.h == null) {
            Object obj3 = qm60.g;
            synchronized (obj3) {
                try {
                    if (qm60.h == null) {
                        synchronized (obj3) {
                            try {
                                yg60 yg60Var = qm60.h;
                                Context applicationContext = context2.getApplicationContext();
                                applicationContext = applicationContext == null ? context2 : applicationContext;
                                if (yg60Var == null || yg60Var.a != applicationContext) {
                                    if (yg60Var != null) {
                                        mg60.c();
                                        fn60.a();
                                        synchronized (zk60.class) {
                                            try {
                                                zk60 zk60Var = zk60.e;
                                                if (zk60Var != null && (context = (Context) zk60Var.c) != null && ((am60) zk60Var.d) != null) {
                                                    context.getContentResolver().unregisterContentObserver((am60) zk60.e.d);
                                                }
                                                zk60.e = null;
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    om60 om60Var = new om60();
                                    om60Var.b = applicationContext;
                                    qm60.h = new yg60(applicationContext, u2j.J(om60Var));
                                    qm60.i.incrementAndGet();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.o = vl8.a;
        Long l = (Long) zzqVar.i;
        this.I = l != null ? l.longValue() : System.currentTimeMillis();
        wu30 wu30Var = new wu30(this);
        byte b = 12;
        wu30Var.f = new u4u(b);
        this.h = wu30Var;
        uj60 uj60Var = new uj60(this);
        uj60Var.W1();
        this.i = uj60Var;
        qc60 qc60Var = new qc60(this);
        qc60Var.W1();
        this.j = qc60Var;
        qy60 qy60Var = new qy60(this);
        qy60Var.W1();
        this.m = qy60Var;
        this.n = new o960(new yg20(this, (byte) 22));
        this.r = new r740(this);
        cu60 cu60Var = new cu60(this);
        cu60Var.Z1();
        this.p = cu60Var;
        uq60 uq60Var = new uq60(this);
        uq60Var.Z1();
        this.q = uq60Var;
        vv60 vv60Var = new vv60(this);
        vv60Var.Z1();
        this.l = vv60Var;
        wt60 wt60Var = new wt60(this);
        ((ln60) wt60Var.c).F++;
        wt60Var.W1();
        this.s = wt60Var;
        dn60 dn60Var = new dn60(this);
        dn60Var.W1();
        this.k = dn60Var;
        zzdw zzdwVar2 = (zzdw) zzqVar.h;
        boolean z2 = (zzdwVar2 == null || zzdwVar2.c == 0) ? false : true;
        if (context2.getApplicationContext() instanceof Application) {
            d(uq60Var);
            ln60 ln60Var = (ln60) uq60Var.c;
            if (ln60Var.b.getApplicationContext() instanceof Application) {
                Application application = (Application) ln60Var.b.getApplicationContext();
                ji jiVar = uq60Var.e;
                if (jiVar == null) {
                    jiVar = new ji(uq60Var, (byte) 3);
                    uq60Var.e = jiVar;
                }
                if (!z2) {
                    application.unregisterActivityLifecycleCallbacks(jiVar);
                    application.registerActivityLifecycleCallbacks(uq60Var.e);
                    uq60Var.j().p.b("Registered activity lifecycle callback");
                }
            }
        } else {
            e(qc60Var);
            qc60Var.k.b("Application context is not an Application");
        }
        dn60Var.d2(new m650(this, zzqVar, z, b));
    }

    public static ln60 a(Context context, zzdw zzdwVar, Long l) {
        Bundle bundle;
        if (zzdwVar != null && (zzdwVar.f == null || zzdwVar.g == null)) {
            zzdwVar = new zzdw(zzdwVar.b, zzdwVar.c, zzdwVar.d, zzdwVar.e, null, null, zzdwVar.h, null);
        }
        cn1.x(context);
        cn1.x(context.getApplicationContext());
        if (J == null) {
            synchronized (ln60.class) {
                try {
                    if (J == null) {
                        J = new ln60(new zzq(context, zzdwVar, l));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (zzdwVar != null && (bundle = zzdwVar.h) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            cn1.x(J);
            J.B = Boolean.valueOf(zzdwVar.h.getBoolean("dataCollectionDefaultEnabled"));
        }
        cn1.x(J);
        return J;
    }

    public static void c(x0 x0Var) {
        if (x0Var != null) {
            return;
        }
        k530.f("Component not created");
    }

    public static void d(mj60 mj60Var) {
        if (mj60Var == null) {
            k530.f("Component not created");
        } else {
            if (mj60Var.d) {
                return;
            }
            k530.f("Component not initialized: ".concat(String.valueOf(mj60Var.getClass())));
        }
    }

    public static void e(vp60 vp60Var) {
        if (vp60Var == null) {
            k530.f("Component not created");
        } else {
            if (vp60Var.d) {
                return;
            }
            k530.f("Component not initialized: ".concat(String.valueOf(vp60Var.getClass())));
        }
    }

    @Override // defpackage.sp60
    public final Context b() {
        return this.b;
    }

    public final boolean f() {
        return i() == 0;
    }

    @Override // defpackage.sp60
    public final vl8 g() {
        return this.o;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    public final boolean h() {
        qy60 qy60Var;
        boolean z;
        String strC2;
        e960 e960VarO;
        boolean z2;
        if (!this.y) {
            k530.f("AppMeasurement is not initialized");
            return false;
        }
        dn60 dn60Var = this.k;
        e(dn60Var);
        dn60Var.S1();
        Boolean bool = this.z;
        vl8 vl8Var = this.o;
        if (bool == null || this.A == 0) {
            vl8Var.getClass();
            this.A = SystemClock.elapsedRealtime();
            qy60Var = this.m;
            c(qy60Var);
            if (qy60Var.Y2("android.permission.INTERNET") || !qy60Var.Y2("android.permission.ACCESS_NETWORK_STATE")) {
                z = false;
            } else {
                Context context = this.b;
                if (va30.a(context).d() || this.h.h2() || (qy60.D2(context) && qy60.N2(context))) {
                    z = true;
                } else {
                    z = false;
                }
            }
            this.z = Boolean.valueOf(z);
            if (z) {
                strC2 = o().c2();
                e960VarO = o();
                e960VarO.Y1();
                if (!qy60Var.G2(strC2, e960VarO.o)) {
                    e960 e960VarO2 = o();
                    e960VarO2.Y1();
                    z2 = TextUtils.isEmpty(e960VarO2.o) ? false : true;
                }
                this.z = Boolean.valueOf(z2);
            }
        } else if (!bool.booleanValue()) {
            vl8Var.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.A) > 1000) {
                vl8Var.getClass();
                this.A = SystemClock.elapsedRealtime();
                qy60Var = this.m;
                c(qy60Var);
                if (qy60Var.Y2("android.permission.INTERNET")) {
                    z = false;
                } else {
                    z = false;
                }
                this.z = Boolean.valueOf(z);
                if (z) {
                    strC2 = o().c2();
                    e960VarO = o();
                    e960VarO.Y1();
                    if (!qy60Var.G2(strC2, e960VarO.o)) {
                        e960 e960VarO3 = o();
                        e960VarO3.Y1();
                        if (TextUtils.isEmpty(e960VarO3.o)) {
                        }
                    }
                    this.z = Boolean.valueOf(z2);
                }
            }
        }
        return this.z.booleanValue();
    }

    public final int i() {
        dn60 dn60Var = this.k;
        e(dn60Var);
        dn60Var.S1();
        Boolean boolD2 = this.h.d2("firebase_analytics_collection_deactivated");
        if (boolD2 != null && boolD2.booleanValue()) {
            return 1;
        }
        Boolean bool = this.D;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        dn60 dn60Var2 = this.k;
        e(dn60Var2);
        dn60Var2.S1();
        if (!this.E) {
            return 8;
        }
        uj60 uj60Var = this.i;
        c(uj60Var);
        uj60Var.S1();
        Boolean boolValueOf = uj60Var.c2().contains("measurement_enabled") ? Boolean.valueOf(uj60Var.c2().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        Boolean boolD3 = this.h.d2("firebase_analytics_collection_enabled");
        if (boolD3 != null) {
            return boolD3.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.C;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.B == null || this.B.booleanValue()) ? 0 : 7;
    }

    @Override // defpackage.sp60
    public final qc60 j() {
        qc60 qc60Var = this.j;
        e(qc60Var);
        return qc60Var;
    }

    @Override // defpackage.sp60
    public final sju k() {
        return this.g;
    }

    public final r740 l() {
        r740 r740Var = this.r;
        if (r740Var != null) {
            return r740Var;
        }
        k530.f("Component not created");
        return null;
    }

    @Override // defpackage.sp60
    public final dn60 m() {
        dn60 dn60Var = this.k;
        e(dn60Var);
        return dn60Var;
    }

    public final m640 n() {
        e(this.w);
        return this.w;
    }

    public final e960 o() {
        d(this.x);
        return this.x;
    }

    public final q860 p() {
        d(this.u);
        return this.u;
    }

    public final ou60 q() {
        d(this.v);
        return this.v;
    }

    public final void r() {
        c(this.m);
    }
}
