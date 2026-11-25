package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class edj implements d7c, e7c, ds30, es30, or50, b5o {
    public long b;
    public Object c;

    public edj(byte b) {
        switch (b) {
            case 8:
                this.c = new ArrayList();
                break;
            case 11:
                this.c = null;
                this.b = -1L;
                break;
            default:
                this.b = 0L;
                this.c = fdj.REASON_UNKNOWN;
                break;
        }
    }

    public static void O(edj edjVar) {
        edjVar.b = 0L;
    }

    public static final void Q(pa50 pa50Var, String str, long j) {
        if (pa50Var != null) {
            if (((Boolean) qb40.d.c.a(xa40.lc)).booleanValue()) {
                f000 f000VarA = pa50Var.a();
                f000VarA.B("action", "lat_init");
                f000VarA.B(str, Long.toString(j));
                f000VarA.Q();
            }
        }
    }

    @Override // defpackage.ds30
    public boolean A(byte[] bArr, int i, int i2, boolean z) {
        return ((ds30) this.c).A(bArr, 0, i2, z);
    }

    @Override // defpackage.ds30
    public boolean B(byte[] bArr, int i, int i2, boolean z) {
        return ((ds30) this.c).B(bArr, 0, i2, z);
    }

    @Override // defpackage.ds30
    public int C(byte[] bArr, int i, int i2) {
        return ((ds30) this.c).C(bArr, i, i2);
    }

    @Override // defpackage.ds30
    public void D(byte[] bArr, int i, int i2) {
        ((ds30) this.c).D(bArr, i, i2);
    }

    @Override // defpackage.e7c
    public void E() {
        ((e7c) this.c).E();
    }

    @Override // defpackage.ds30
    public void F(byte[] bArr, int i, int i2) {
        ((ds30) this.c).F(bArr, i, i2);
    }

    @Override // defpackage.d7c
    public int G(byte[] bArr, int i, int i2) {
        return ((d7c) this.c).G(bArr, i, i2);
    }

    @Override // defpackage.d7c
    public void H(int i) {
        ((d7c) this.c).H(i);
    }

    @Override // defpackage.e7c
    public jbz I(int i, int i2) {
        return ((e7c) this.c).I(i, i2);
    }

    @Override // defpackage.d7c
    public void J(byte[] bArr, int i, int i2) {
        ((d7c) this.c).J(bArr, i, i2);
    }

    public gdj K() {
        return new gdj(this.b, (fdj) this.c);
    }

    public long L(float f, long j, boolean z) {
        long jI;
        long j2 = this.b;
        if (z) {
            jI = z1o.i(j2, j);
            this.b = jI;
        } else {
            jI = z1o.i(j2, j);
        }
        if ((((lbo) this.c) == null ? z1o.e(jI) : Math.abs(N(jI))) < f) {
            return 9205357640488583168L;
        }
        lbo lboVar = (lbo) this.c;
        long j3 = this.b;
        if (lboVar == null) {
            return z1o.h(this.b, z1o.j(z1o.c(j3, z1o.e(j3)), f));
        }
        float fN = N(j3) - (Math.signum(N(this.b)) * f);
        long j4 = this.b;
        lbo lboVar2 = (lbo) this.c;
        lbo lboVar3 = lbo.Horizontal;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lboVar2 == lboVar3 ? j4 & 4294967295L : j4 >> 32));
        if (((lbo) this.c) != lboVar3) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fN)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(fN)) << 32);
    }

    public float N(long j) {
        return Float.intBitsToFloat((int) (((lbo) this.c) == lbo.Horizontal ? j >> 32 : j & 4294967295L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void P(Context context, VersionInfoParcel versionInfoParcel, boolean z, gp40 gp40Var, String str, String str2, Runnable runnable, is50 is50Var, pa50 pa50Var, Long l) {
        ds50 ds50Var;
        Exception exc;
        PackageInfo packageInfoC;
        is50 is50Var2 = is50Var;
        g470 g470Var = g470.A;
        g470Var.getClass();
        if (SystemClock.elapsedRealtime() - this.b < 5000) {
            zvz.W("Not retrying to fetch app settings");
            return;
        }
        this.b = SystemClock.elapsedRealtime();
        if (gp40Var != null && !TextUtils.isEmpty(gp40Var.e)) {
            if (System.currentTimeMillis() - gp40Var.f <= ((Long) qb40.d.c.a(xa40.b4)).longValue() && gp40Var.h) {
                return;
            }
        }
        if (context == null) {
            zvz.W("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            zvz.W("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.c = applicationContext;
        ds50 ds50VarA = cs50.a(4, context);
        ds50VarA.e();
        fi40 fi40VarC = g470Var.p.C((Context) this.c, versionInfoParcel, is50Var2);
        xpu xpuVar = ei40.b;
        ii40 ii40VarA = fi40VarC.a("google.afma.config.fetchAppSettings", xpuVar, xpuVar);
        boolean z2 = false;
        Object[] objArr = 0;
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("app_id", str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("ad_unit_id", str2);
                }
                jSONObject.put("is_init", z);
                jSONObject.put("pn", context.getPackageName());
                qa40 qa40Var = xa40.a;
                jSONObject.put("experiment_ids", TextUtils.join(",", qb40.d.a.a()));
                jSONObject.put("js", versionInfoParcel.b);
                try {
                    ApplicationInfo applicationInfo = ((Context) this.c).getApplicationInfo();
                    if (applicationInfo != null && (packageInfoC = va30.a(context).c(0, applicationInfo.packageName)) != null) {
                        jSONObject.put("version", packageInfoC.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    zvz.N("Error fetching PackageInfo.");
                }
                sp40 sp40VarB = ii40VarA.b(jSONObject);
                try {
                    ii40 ii40Var = new ii40(this, l, pa50Var, is50Var2, ds50VarA);
                    is50Var2 = is50Var2;
                    ds50Var = ds50VarA;
                    try {
                        pp40 pp40Var = qp40.g;
                        y460 y460VarH = ha50.h(sp40VarB, ii40Var, pp40Var);
                        if (runnable != null) {
                            sp40VarB.b.k(runnable, pp40Var);
                        }
                        byte b = 3;
                        if (l != null) {
                            sp40VarB.b.k(new m650(this, pa50Var, l, b), pp40Var);
                        }
                        String str3 = "ConfigLoader.maybeFetchNewAppSettings";
                        if (((Boolean) qb40.d.c.a(xa40.t7)).booleanValue()) {
                            y460VarH.k(new d660(y460VarH, new x860(b, str3, z2), objArr == true ? 1 : 0), pp40Var);
                        } else {
                            rp40.b(y460VarH, "ConfigLoader.maybeFetchNewAppSettings");
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        zvz.U("Error requesting application settings", exc);
                        ds50Var.g(exc);
                        ds50Var.d(false);
                        is50Var2.b(ds50Var.o());
                    }
                } catch (Exception e2) {
                    e = e2;
                    is50Var2 = is50Var2;
                    ds50Var = ds50VarA;
                }
            } catch (Exception e3) {
                exc = e3;
                ds50Var = ds50VarA;
                zvz.U("Error requesting application settings", exc);
                ds50Var.g(exc);
                ds50Var.d(false);
                is50Var2.b(ds50Var.o());
            }
        } catch (Exception e4) {
            e = e4;
            ds50Var = ds50VarA;
            exc = e;
            zvz.U("Error requesting application settings", exc);
            ds50Var.g(exc);
            ds50Var.d(false);
            is50Var2.b(ds50Var.o());
        }
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (((mp60) ((ue50) this.c).a).k()) {
            return null;
        }
        long j = this.b;
        r840 r840VarO = s840.O();
        r840VarO.d();
        ((s840) r840VarO.c).K(j);
        byte[] bArrC = ((s840) r840VarO.c()).c();
        sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'total_requests'");
        ze50.b(sQLiteDatabase, j, bArrC);
        return null;
    }

    @Override // defpackage.ds30
    public long c() {
        return ((ds30) this.c).c() - this.b;
    }

    @Override // defpackage.ds30
    public long d() {
        return ((ds30) this.c).d() - this.b;
    }

    @Override // defpackage.d7c
    public boolean f(int i, boolean z) {
        return ((d7c) this.c).f(i, true);
    }

    @Override // defpackage.d7c
    public boolean g(byte[] bArr, int i, int i2, boolean z) {
        return ((d7c) this.c).g(bArr, i, i2, z);
    }

    @Override // defpackage.d7c
    public long getLength() {
        return ((d7c) this.c).getLength() - this.b;
    }

    @Override // defpackage.d7c
    public long getPosition() {
        return ((d7c) this.c).getPosition() - this.b;
    }

    @Override // defpackage.ds30
    public int i() {
        return ((ds30) this.c).i();
    }

    @Override // defpackage.ds30
    public void j() {
        ((ds30) this.c).j();
    }

    @Override // defpackage.ds30
    public long k() {
        return ((ds30) this.c).k() - this.b;
    }

    @Override // defpackage.d7c
    public void l() {
        ((d7c) this.c).l();
    }

    @Override // defpackage.e7c
    public void m(vav vavVar) {
        ((e7c) this.c).m(new c4x(this, vavVar, vavVar));
    }

    @Override // defpackage.d7c
    public boolean o(byte[] bArr, int i, int i2, boolean z) {
        return ((d7c) this.c).o(bArr, 0, i2, z);
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        qb60 qb60Var = (qb60) this.c;
        qb60Var.c.set(this.b);
    }

    @Override // defpackage.d7c
    public long q() {
        return ((d7c) this.c).q() - this.b;
    }

    @Override // defpackage.d7c
    public void r(int i) {
        ((d7c) this.c).r(i);
    }

    @Override // defpackage.s88
    public int read(byte[] bArr, int i, int i2) {
        return ((d7c) this.c).read(bArr, i, i2);
    }

    @Override // defpackage.d7c
    public void readFully(byte[] bArr, int i, int i2) {
        ((d7c) this.c).readFully(bArr, i, i2);
    }

    @Override // defpackage.qt60
    public int s(byte[] bArr, int i, int i2) {
        return ((ds30) this.c).s(bArr, i, i2);
    }

    @Override // defpackage.es30
    public void u() {
        ((es30) this.c).u();
    }

    @Override // defpackage.es30
    public xs30 v(int i, int i2) {
        return ((es30) this.c).v(i, i2);
    }

    @Override // defpackage.es30
    public void w(rs30 rs30Var) {
        ((es30) this.c).w(new fu30(this, rs30Var, rs30Var));
    }

    @Override // defpackage.d7c
    public int x(int i) {
        return ((d7c) this.c).x(i);
    }

    @Override // defpackage.ds30
    public void y(int i) {
        ((ds30) this.c).y(i);
    }

    @Override // defpackage.ds30
    public void z(int i) {
        ((ds30) this.c).z(i);
    }

    public edj(lbo lboVar, int i) {
        this((Object) ((i & 1) != 0 ? null : lboVar), 0L);
    }

    public /* synthetic */ edj(lbo lboVar, long j, int i) {
        this(lboVar, j);
    }

    public /* synthetic */ edj(Object obj, long j) {
        this.c = obj;
        this.b = j;
    }

    public edj(ds30 ds30Var, long j) {
        this.c = ds30Var;
        i150.d(ds30Var.d() >= j);
        this.b = j;
    }

    public edj(d7c d7cVar, long j) {
        this.c = d7cVar;
        ln1.w(d7cVar.getPosition() >= j);
        this.b = j;
    }

    public /* synthetic */ edj(long j, Object obj) {
        this.b = j;
        this.c = obj;
    }
}
