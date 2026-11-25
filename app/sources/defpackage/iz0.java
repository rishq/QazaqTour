package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iz0 implements hz0 {
    public final un8 a;
    public final gb0 b;
    public final gb0 c;
    public final s0f d;
    public final c9j e;
    public final Set f;

    public iz0(un8 un8Var, gb0 gb0Var, gb0 gb0Var2, s0f s0fVar, c9j c9jVar, Set set) {
        gb0Var.getClass();
        gb0Var2.getClass();
        this.a = un8Var;
        this.b = gb0Var;
        this.c = gb0Var2;
        this.d = s0fVar;
        this.e = c9jVar;
        this.f = set;
    }

    @Override // defpackage.hz0
    public final void a(Map map) {
        byte b;
        map.getClass();
        y.e("AnalyticsLoggerImpl", "Updating user properties: " + map);
        gb0 gb0Var = this.c;
        gb0Var.getClass();
        try {
            gb0Var.b.getClass();
            s39 s39Var = new s39((byte) 11);
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    b = -1;
                } else if (value instanceof String) {
                    b = 0;
                } else {
                    b = value instanceof Boolean ? (byte) 1 : (byte) -2;
                }
                if (b == -1) {
                    str.getClass();
                    s39Var.N(iag.UNSET, str, "-");
                } else if (b == 0) {
                    s39Var.M(str, (String) value);
                } else if (b == 1) {
                    Boolean bool = (Boolean) value;
                    bool.getClass();
                    str.getClass();
                    s39Var.N(iag.SET, str, bool);
                }
            }
            va0.h(gb0Var.a, s39Var);
        } catch (Exception e) {
            y.b("AmplitudeLoggerImpl", "Error setting Amplitude user properties", e);
        }
    }

    @Override // defpackage.hz0
    public final void b(sy0 sy0Var) {
        sy0Var.getClass();
        try {
            y.e("AnalyticsLoggerImpl", sy0Var.c());
        } catch (Throwable th) {
            y.b("AnalyticsLoggerImpl", "Exception logging event in QazaqTour: " + sy0Var, th);
        }
        Continuation continuation = null;
        try {
            w2d w2dVar = sy0Var instanceof w2d ? (w2d) sy0Var : null;
            if (w2dVar != null) {
                w2dVar.a(this.a);
            }
        } catch (Throwable th2) {
            y.b("AnalyticsLoggerImpl", "Exception logging event in Firebase: " + sy0Var, th2);
        }
        try {
            xa0 xa0Var = sy0Var instanceof xa0 ? (xa0) sy0Var : null;
            if (xa0Var != null) {
                xa0Var.b(this.b);
            }
        } catch (Throwable th3) {
            y.b("AnalyticsLoggerImpl", "Exception logging event in Amplitude: " + sy0Var, th3);
        }
        try {
            kk3 kk3Var = sy0Var instanceof kk3 ? (kk3) sy0Var : null;
            if (kk3Var != null) {
                kk3Var.a(this.d);
            }
        } catch (Throwable th4) {
            y.b("AnalyticsLoggerImpl", "Exception logging event in Braze: " + sy0Var, th4);
        }
        try {
            bzw bzwVar = sy0Var instanceof bzw ? (bzw) sy0Var : null;
            if (bzwVar != null) {
                c9j c9jVar = this.e;
                ln1.f0((to6) c9jVar.c, null, null, new h7x(bzwVar, c9jVar, continuation, (byte) 6), 3);
            }
        } catch (Throwable th5) {
            y.b("AnalyticsLoggerImpl", "Exception logging event in Sprig: " + sy0Var, th5);
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((uy0) it.next()).a(sy0Var);
        }
    }

    @Override // defpackage.hz0
    public final void c(lb20 lb20Var) {
        y.e("AnalyticsLoggerImpl", "Adding UTM params to Amplitude identity: " + lb20Var);
        gb0 gb0Var = this.c;
        gb0Var.getClass();
        gb0Var.b.getClass();
        s39 s39Var = new s39((byte) 11);
        wvh wvhVar = gb0Var.c;
        boolean z = ((g0r) wvhVar.get()).a.getBoolean("INITIAL_UTM_PARAMS_TRACKED", false);
        try {
            if (!lb20Var.f() || z) {
                y.e("AmplitudeLoggerImpl", "Amplitude user already has initial UTM params");
            } else {
                y.e("AmplitudeLoggerImpl", "Setting Amplitude initial UTM params");
                String strD = lb20Var.d();
                if (strD != null) {
                    s39Var.N(iag.SET_ONCE, zti.W("utm_source"), strD);
                }
                String strC = lb20Var.c();
                if (strC != null) {
                    s39Var.N(iag.SET_ONCE, zti.W("utm_medium"), strC);
                }
                String strA = lb20Var.a();
                if (strA != null) {
                    s39Var.N(iag.SET_ONCE, zti.W("utm_campaign"), strA);
                }
                String strE = lb20Var.e();
                if (strE != null) {
                    s39Var.N(iag.SET_ONCE, zti.W("utm_term"), strE);
                }
                String strB = lb20Var.b();
                if (strB != null) {
                    s39Var.N(iag.SET_ONCE, zti.W("utm_content"), strB);
                }
                ((g0r) wvhVar.get()).h("INITIAL_UTM_PARAMS_TRACKED", true);
            }
            String strD2 = lb20Var.d();
            if (strD2 != null) {
                s39Var.M("utm_source", strD2);
            }
            String strC2 = lb20Var.c();
            if (strC2 != null) {
                s39Var.M("utm_medium", strC2);
            }
            String strA2 = lb20Var.a();
            if (strA2 != null) {
                s39Var.M("utm_campaign", strA2);
            }
            String strE2 = lb20Var.e();
            if (strE2 != null) {
                s39Var.M("utm_term", strE2);
            }
            String strB2 = lb20Var.b();
            if (strB2 != null) {
                s39Var.M("utm_content", strB2);
            }
            va0.h(gb0Var.a, s39Var);
        } catch (Exception e) {
            y.b("AmplitudeLoggerImpl", "Error setting Amplitude UTM params", e);
        }
    }
}
