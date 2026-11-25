package defpackage;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t440 extends d540 {
    public static volatile Long j;
    public static volatile Long l;
    public static volatile String n;
    public static volatile Long p;
    public final /* synthetic */ byte i;
    public static final Object k = new Object();
    public static final Object m = new Object();
    public static final Object o = new Object();
    public static final Object q = new Object();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t440(k440 k440Var, z140 z140Var, int i, byte b) {
        super(k440Var, "rg86u8Eiqxk6VzSfgrKDoC73JsO3wASlPs0PLBruSPSI51JFquvfLwP4MA3jyAkS", "9xZbPfpRHpBIYpyLBUW5yIyQeOU6mHT//sEzHeVaxyc=", z140Var, i, 44);
        this.i = b;
        switch (b) {
            case 1:
                super(k440Var, "lCB1qsaFUgDlpQrt2rxj7m3A5YhpggpEdNl1gJJq1my0pJeHpAUzwbqaBzvZY/fJ", "bxqysg92iiyTrXcgOUndsxm+L6ljg9XZlLWW9ddD2SQ=", z140Var, i, 22);
                break;
            case 2:
                super(k440Var, "496dpPiVBlKLJl+6GqQcdxxWKnNUTzi6YOwAhFFFD6beVSeyQO/1LvIZEYZZJ0Qz", "c4v1i/raIY0Ei0Tuq9iaU99feAhkgfxr3x1mgUKZTmQ=", z140Var, i, 1);
                break;
            case 3:
                super(k440Var, "dA064m2ZUYG0yhXwELrkTlzdvl2eO4aE5sy5cB8j/bTSuEue0U48dVh9pkXbFiE1", "F2M5z4XeTn27F5LKy6wt7Gr39E0q7FeQyL+BvA48crs=", z140Var, i, 33);
                break;
            case 4:
                super(k440Var, "PLWAGuc9eGGkB7fEv1NSIajm88gMwmW2vJ/BB7MwKDlAJ1VFMqlNlChGdi0N36Sv", "5Fpil0dFD8MdA8flm91gm9c/in15QVcQqRGYAh4ho8A=", z140Var, i, 89);
                break;
            case 5:
                super(k440Var, "paWE2wqxriEOnjKmZda4l7aMFrHfqXX/fY1F1oJ1dgH9mE52a/hg9qIyflHpJMem", "tie4Nx2Rx4mPGYaXTS6CVbCX9qOpzvyYTYhXBAGWcg8=", z140Var, i, 49);
                break;
            case 6:
                super(k440Var, "4Zf4Tomu37/6FX0mX97agkSMasRCdYamHdKukE8saU8mPNW4t6cVjcP7DSXNReFp", "eWfhPdiS5v8GxFs0Hf2vsL2scmctLu9oVNuwcH5ilps=", z140Var, i, 5);
                break;
            case 7:
            default:
                break;
            case 8:
                super(k440Var, "8+bnXO0i9kO3xwCEHXMjyf9ln6VuKyoHadWIYgHrTDSR3502XIoOPihKg4JaPkpy", "29l8g2/DuOCfkwwmtU7hAHVUPxWQHPSz3q8jo0Ypjjw=", z140Var, i, 12);
                break;
            case 9:
                super(k440Var, "+jpQfteoKsU8e0zyijBR7fCe8dkksM9fUkUT9joGU+rL3xYgFRn32AvsBncipL+0", "R4HkotAAh59bRbUUwmdsoAeKcxVOJxYSFLLWUd6Flbw=", z140Var, i, 3);
                break;
            case 10:
                super(k440Var, "ZQuMSqLu1gdm/gMzUvHWBkU0Sn7gMow0arYusmUfoGeG+b5t8M6fSL0HewVMmbAc", "fXma+90wsiayVNPFngiOIHN3H33XPFacSJs09CpdE6Q=", z140Var, i, 73);
                break;
            case 11:
                super(k440Var, "9izW6FUFLtk62QdjeeyIqMl6xfXLTARD/lNnuQcL/Hc/sSg4XbTVIcokF7QF16TK", "RjTdzEksaRWw8AKKv6gPwS/gYbKt5UcAWH2+r4IISBo=", z140Var, i, 51);
                break;
            case 12:
                super(k440Var, "qcIEHLTfCREySmhTcfhBykVOucbCVf1J7ci0US35SgegClSZdV4T0wPo3J98WqQi", "bWwqZRSWUz53lqOJOzvFWLzapmrfK2QHVsSIKaZ59UU=", z140Var, i, 48);
                break;
        }
    }

    private final void b() {
        z140 z140Var = this.e;
        z140Var.d();
        m240.E0((m240) z140Var.c, -1L);
        z140 z140Var2 = this.e;
        z140Var2.d();
        m240.D0((m240) z140Var2.c, -1L);
        int[] iArr = (int[]) this.f.invoke(null, this.b.a);
        synchronized (this.e) {
            try {
                z140 z140Var3 = this.e;
                long j2 = iArr[0];
                z140Var3.d();
                m240.E0((m240) z140Var3.c, j2);
                z140 z140Var4 = this.e;
                long j3 = iArr[1];
                z140Var4.d();
                m240.D0((m240) z140Var4.c, j3);
                int i = iArr[2];
                if (i != Integer.MIN_VALUE) {
                    z140 z140Var5 = this.e;
                    z140Var5.d();
                    m240.C0((m240) z140Var5.c, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        if (l == null) {
            synchronized (m) {
                try {
                    if (l == null) {
                        l = (Long) this.f.invoke(null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.e) {
            z140 z140Var = this.e;
            long jLongValue = l.longValue();
            z140Var.d();
            m240.C((m240) z140Var.c, jLongValue);
        }
    }

    private final void d() {
        z140 z140Var = this.e;
        z140Var.d();
        m240.F((m240) z140Var.c, "E");
        if (n == null) {
            synchronized (o) {
                try {
                    if (n == null) {
                        n = (String) this.f.invoke(null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.e) {
            z140 z140Var2 = this.e;
            String str = n;
            z140Var2.d();
            m240.F((m240) z140Var2.c, str);
        }
    }

    private final void e() {
        long jLongValue;
        long jLongValue2;
        Boolean bool = (Boolean) qb40.d.c.a(xa40.N2);
        bool.getClass();
        HashMap mapN0 = gfj.n0((String) this.f.invoke(null, this.b.a, bool));
        if (mapN0 != null) {
            jLongValue = ((Long) mapN0.get(0)).longValue();
            jLongValue2 = ((Long) mapN0.get(1)).longValue();
        } else {
            jLongValue = -1;
            jLongValue2 = -1;
        }
        synchronized (this.e) {
            z140 z140Var = this.e;
            z140Var.d();
            m240.B0((m240) z140Var.c, jLongValue);
            z140 z140Var2 = this.e;
            z140Var2.d();
            m240.G((m240) z140Var2.c, jLongValue2);
        }
    }

    private final void f() {
        synchronized (this.e) {
            String str = (String) this.f.invoke(null, null);
            i440 i440Var = new i440((byte) 29);
            HashMap mapN0 = gfj.n0(str);
            if (mapN0 != null) {
                i440Var.d = (Long) mapN0.get(0);
                i440Var.e = (Long) mapN0.get(1);
            }
            z140 z140Var = this.e;
            long jLongValue = i440Var.d.longValue();
            z140Var.d();
            m240.H0((m240) z140Var.c, jLongValue);
            z140 z140Var2 = this.e;
            long jLongValue2 = i440Var.e.longValue();
            z140Var2.d();
            m240.I0((m240) z140Var2.c, jLongValue2);
        }
    }

    private final void g() {
        if (p == null) {
            synchronized (q) {
                try {
                    if (p == null) {
                        p = (Long) this.f.invoke(null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this.e) {
            z140 z140Var = this.e;
            long jLongValue = p.longValue();
            z140Var.d();
            m240.a0((m240) z140Var.c, jLongValue);
        }
    }

    @Override // defpackage.d540
    public final void a() throws InvocationTargetException {
        int i = 1;
        switch (this.i) {
            case 0:
                if (j == null) {
                    synchronized (k) {
                        try {
                            if (j == null) {
                                j = (Long) this.f.invoke(null, null);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                synchronized (this.e) {
                    z140 z140Var = this.e;
                    long jLongValue = j.longValue();
                    z140Var.d();
                    m240.G0((m240) z140Var.c, jLongValue);
                    break;
                }
                return;
            case 1:
                c();
                return;
            case 2:
                d();
                return;
            case 3:
                g();
                return;
            case 4:
                String str = (String) this.f.invoke(null, null);
                synchronized (this.e) {
                    z140 z140Var2 = this.e;
                    z140Var2.d();
                    m240.y0((m240) z140Var2.c, str);
                    break;
                }
                return;
            case 5:
                z140 z140Var3 = this.e;
                z140Var3.d();
                m240.h0((m240) z140Var3.c, 3);
                try {
                    if (true == ((Boolean) this.f.invoke(null, this.b.a)).booleanValue()) {
                        i = 2;
                    }
                    z140Var3.d();
                    m240.h0((m240) z140Var3.c, i);
                    return;
                } catch (InvocationTargetException e) {
                    if (!(e.getTargetException() instanceof Settings.SettingNotFoundException)) {
                        throw e;
                    }
                    return;
                }
            case 6:
                b();
                return;
            case 7:
                i = true == ((Boolean) this.f.invoke(null, this.b.a)).booleanValue() ? 2 : 1;
                z140 z140Var4 = this.e;
                z140Var4.d();
                m240.j0((m240) z140Var4.c, i);
                return;
            case 8:
                z140 z140Var5 = this.e;
                z140Var5.d();
                m240.E((m240) z140Var5.c, -1L);
                long jLongValue2 = ((Long) this.f.invoke(null, this.b.a)).longValue();
                z140Var5.d();
                m240.E((m240) z140Var5.c, jLongValue2);
                return;
            case 9:
                e();
                return;
            case 10:
                z140 z140Var6 = this.e;
                try {
                    if (true == ((Boolean) this.f.invoke(null, this.b.a)).booleanValue()) {
                        i = 2;
                    }
                    z140Var6.d();
                    m240.l0((m240) z140Var6.c, i);
                    return;
                } catch (InvocationTargetException unused) {
                    z140Var6.d();
                    m240.l0((m240) z140Var6.c, 3);
                    return;
                }
            case 11:
                f();
                return;
            default:
                z140 z140Var7 = this.e;
                z140Var7.d();
                m240.m0((m240) z140Var7.c, 3);
                boolean zBooleanValue = ((Boolean) this.f.invoke(null, this.b.a)).booleanValue();
                synchronized (this.e) {
                    z140 z140Var8 = this.e;
                    try {
                        if (zBooleanValue) {
                            z140Var8.d();
                            m240.m0((m240) z140Var8.c, 2);
                        } else {
                            z140Var8.d();
                            m240.m0((m240) z140Var8.c, 1);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t440(k440 k440Var, String str, String str2, z140 z140Var, int i, int i2) {
        super(k440Var, str, str2, z140Var, i, i2);
        this.i = (byte) 7;
    }
}
