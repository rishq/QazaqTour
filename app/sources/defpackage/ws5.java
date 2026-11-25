package defpackage;

import android.os.Bundle;
import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ws5 {
    public static final b71 d = b71.d();
    public static volatile ws5 e;
    public final RemoteConfigManager a = RemoteConfigManager.getInstance();
    public hfg b = new hfg();
    public final z99 c = z99.b();

    public static synchronized ws5 e() {
        try {
            if (e == null) {
                e = new ws5();
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public static boolean l(long j) {
        return j >= 0;
    }

    public static boolean m(String str) {
        if (!str.trim().isEmpty()) {
            for (String str2 : str.split(";")) {
                if (str2.trim().equals("21.0.2")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean n(long j) {
        return j >= 0;
    }

    public static boolean p(double d2) {
        return 0.0d <= d2 && d2 <= 1.0d;
    }

    public final yao a(vbh vbhVar) {
        z99 z99Var = this.c;
        String strC = vbhVar.C();
        if (strC == null) {
            z99Var.getClass();
            z99.c.a("Key is null when getting boolean value on device cache.");
            return new yao();
        }
        if (z99Var.a == null) {
            z99Var.c(z99.a());
            if (z99Var.a == null) {
                return new yao();
            }
        }
        if (!z99Var.a.contains(strC)) {
            return new yao();
        }
        try {
            return new yao(Boolean.valueOf(z99Var.a.getBoolean(strC, false)));
        } catch (ClassCastException e2) {
            z99.c.b("Key %s from sharedPreferences has type other than long: %s", strC, e2.getMessage());
            return new yao();
        }
    }

    public final yao b(vbh vbhVar) {
        z99 z99Var = this.c;
        String strC = vbhVar.C();
        if (strC == null) {
            z99Var.getClass();
            z99.c.a("Key is null when getting double value on device cache.");
            return new yao();
        }
        if (z99Var.a == null) {
            z99Var.c(z99.a());
            if (z99Var.a == null) {
                return new yao();
            }
        }
        if (!z99Var.a.contains(strC)) {
            return new yao();
        }
        try {
            try {
                return new yao(Double.valueOf(Double.longBitsToDouble(z99Var.a.getLong(strC, 0L))));
            } catch (ClassCastException e2) {
                z99.c.b("Key %s from sharedPreferences has type other than double: %s", strC, e2.getMessage());
                return new yao();
            }
        } catch (ClassCastException unused) {
            return new yao(Double.valueOf(Float.valueOf(z99Var.a.getFloat(strC, 0.0f)).doubleValue()));
        }
    }

    public final yao c(vbh vbhVar) {
        z99 z99Var = this.c;
        String strC = vbhVar.C();
        if (strC == null) {
            z99Var.getClass();
            z99.c.a("Key is null when getting long value on device cache.");
            return new yao();
        }
        if (z99Var.a == null) {
            z99Var.c(z99.a());
            if (z99Var.a == null) {
                return new yao();
            }
        }
        if (!z99Var.a.contains(strC)) {
            return new yao();
        }
        try {
            return new yao(Long.valueOf(z99Var.a.getLong(strC, 0L)));
        } catch (ClassCastException e2) {
            z99.c.b("Key %s from sharedPreferences has type other than long: %s", strC, e2.getMessage());
            return new yao();
        }
    }

    public final yao d(vbh vbhVar) {
        z99 z99Var = this.c;
        String strC = vbhVar.C();
        if (strC == null) {
            z99Var.getClass();
            z99.c.a("Key is null when getting String value on device cache.");
            return new yao();
        }
        if (z99Var.a == null) {
            z99Var.c(z99.a());
            if (z99Var.a == null) {
                return new yao();
            }
        }
        if (!z99Var.a.contains(strC)) {
            return new yao();
        }
        try {
            return new yao(z99Var.a.getString(strC, ""));
        } catch (ClassCastException e2) {
            z99.c.b("Key %s from sharedPreferences has type other than String: %s", strC, e2.getMessage());
            return new yao();
        }
    }

    public final boolean f() {
        nt5 nt5VarK0 = nt5.k0();
        yao yaoVarH = h(nt5VarK0);
        if (yaoVarH.b()) {
            return ((Boolean) yaoVarH.a()).booleanValue();
        }
        yao yaoVar = this.a.getBoolean("fpr_experiment_app_start_ttid");
        if (yaoVar.b()) {
            this.c.g("com.google.firebase.perf.ExperimentTTID", ((Boolean) yaoVar.a()).booleanValue());
            return ((Boolean) yaoVar.a()).booleanValue();
        }
        yao yaoVarA = a(nt5VarK0);
        if (yaoVarA.b()) {
            return ((Boolean) yaoVarA.a()).booleanValue();
        }
        return false;
    }

    public final Boolean g() {
        lt5 lt5Var;
        mt5 mt5Var;
        synchronized (lt5.class) {
            lt5Var = lt5.g;
            if (lt5Var == null) {
                lt5Var = new lt5();
                lt5.g = lt5Var;
            }
        }
        yao yaoVarH = h(lt5Var);
        if ((yaoVarH.b() ? (Boolean) yaoVarH.a() : Boolean.FALSE).booleanValue()) {
            return Boolean.FALSE;
        }
        synchronized (mt5.class) {
            mt5Var = mt5.g;
            if (mt5Var == null) {
                mt5Var = new mt5();
                mt5.g = mt5Var;
            }
        }
        yao yaoVarA = a(mt5Var);
        if (yaoVarA.b()) {
            return (Boolean) yaoVarA.a();
        }
        yao yaoVarH2 = h(mt5Var);
        if (yaoVarH2.b()) {
            return (Boolean) yaoVarH2.a();
        }
        return null;
    }

    public final yao h(vbh vbhVar) {
        Bundle bundle = this.b.a;
        String strJ = vbhVar.J();
        if (strJ == null || !bundle.containsKey(strJ)) {
            return new yao();
        }
        try {
            Boolean bool = (Boolean) bundle.get(strJ);
            return bool == null ? new yao() : new yao(bool);
        } catch (ClassCastException e2) {
            hfg.b.b("Metadata key %s contains type other than boolean: %s", strJ, e2.getMessage());
            return new yao();
        }
    }

    public final yao i(vbh vbhVar) {
        Bundle bundle = this.b.a;
        String strJ = vbhVar.J();
        if (strJ == null || !bundle.containsKey(strJ)) {
            return new yao();
        }
        Object obj = bundle.get(strJ);
        if (obj == null) {
            return new yao();
        }
        if (obj instanceof Float) {
            return new yao(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return new yao((Double) obj);
        }
        hfg.b.b("Metadata key %s contains type other than double: %s", strJ);
        return new yao();
    }

    public final yao j(vbh vbhVar) {
        yao yaoVar;
        Bundle bundle = this.b.a;
        String strJ = vbhVar.J();
        if (strJ == null || !bundle.containsKey(strJ)) {
            yaoVar = new yao();
        } else {
            try {
                Integer num = (Integer) bundle.get(strJ);
                yaoVar = num == null ? new yao() : new yao(num);
            } catch (ClassCastException e2) {
                hfg.b.b("Metadata key %s contains type other than int: %s", strJ, e2.getMessage());
                yaoVar = new yao();
            }
        }
        return yaoVar.b() ? new yao(Long.valueOf(((Integer) yaoVar.a()).intValue())) : new yao();
    }

    public final long k() {
        ut5 ut5Var;
        synchronized (ut5.class) {
            ut5Var = ut5.g;
            if (ut5Var == null) {
                ut5Var = new ut5();
                ut5.g = ut5Var;
            }
        }
        yao yaoVar = this.a.getLong("fpr_rl_time_limit_sec");
        if (yaoVar.b() && ((Long) yaoVar.a()).longValue() > 0) {
            this.c.e(((Long) yaoVar.a()).longValue(), "com.google.firebase.perf.TimeLimitSec");
            return ((Long) yaoVar.a()).longValue();
        }
        yao yaoVarC = c(ut5Var);
        if (!yaoVarC.b() || ((Long) yaoVarC.a()).longValue() <= 0) {
            return 600L;
        }
        return ((Long) yaoVarC.a()).longValue();
    }

    public final boolean o() {
        wt5 wt5Var;
        boolean zBooleanValue;
        vt5 vt5Var;
        boolean zM;
        Boolean boolG = g();
        if (boolG == null || boolG.booleanValue()) {
            synchronized (wt5.class) {
                wt5Var = wt5.g;
                if (wt5Var == null) {
                    wt5Var = new wt5();
                    wt5.g = wt5Var;
                }
            }
            yao yaoVar = this.a.getBoolean("fpr_enabled");
            if (!yaoVar.b()) {
                yao yaoVarA = a(wt5Var);
                zBooleanValue = yaoVarA.b() ? ((Boolean) yaoVarA.a()).booleanValue() : true;
            } else if (this.a.isLastFetchFailed()) {
                zBooleanValue = false;
            } else {
                this.c.g("com.google.firebase.perf.SdkEnabled", ((Boolean) yaoVar.a()).booleanValue());
                zBooleanValue = ((Boolean) yaoVar.a()).booleanValue();
            }
            if (zBooleanValue) {
                synchronized (vt5.class) {
                    vt5Var = vt5.g;
                    if (vt5Var == null) {
                        vt5Var = new vt5();
                        vt5.g = vt5Var;
                    }
                }
                yao string = this.a.getString("fpr_disabled_android_versions");
                if (string.b()) {
                    this.c.f("com.google.firebase.perf.SdkDisabledVersions", (String) string.a());
                    zM = m((String) string.a());
                } else {
                    yao yaoVarD = d(vt5Var);
                    zM = yaoVarD.b() ? m((String) yaoVarD.a()) : m("");
                }
                if (!zM) {
                    return true;
                }
            }
        }
        return false;
    }
}
