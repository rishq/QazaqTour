package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wu30 extends x0 {
    public Boolean d;
    public String e;
    public qw30 f;
    public Boolean g;

    public final double V1(String str, i460 i460Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) i460Var.a(null)).doubleValue();
        }
        String strY = this.f.y(str, i460Var.a);
        if (TextUtils.isEmpty(strY)) {
            return ((Double) i460Var.a(null)).doubleValue();
        }
        try {
            return ((Double) i460Var.a(Double.valueOf(Double.parseDouble(strY)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) i460Var.a(null)).doubleValue();
        }
    }

    public final String W1(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            cn1.x(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            j().h.a(e, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e2) {
            j().h.a(e2, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e3) {
            j().h.a(e3, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e4) {
            j().h.a(e4, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final boolean X1(i460 i460Var) {
        return e2(null, i460Var);
    }

    public final Bundle Y1() {
        ln60 ln60Var = (ln60) this.c;
        try {
            Context context = ln60Var.b;
            Context context2 = ln60Var.b;
            if (context.getPackageManager() == null) {
                j().h.b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoB = va30.a(context2).b(128, context2.getPackageName());
            if (applicationInfoB != null) {
                return applicationInfoB.metaData;
            }
            j().h.b("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            j().h.a(e, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final int Z1(String str, i460 i460Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) i460Var.a(null)).intValue();
        }
        String strY = this.f.y(str, i460Var.a);
        if (TextUtils.isEmpty(strY)) {
            return ((Integer) i460Var.a(null)).intValue();
        }
        try {
            return ((Integer) i460Var.a(Integer.valueOf(Integer.parseInt(strY)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) i460Var.a(null)).intValue();
        }
    }

    public final long a2(String str, i460 i460Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) i460Var.a(null)).longValue();
        }
        String strY = this.f.y(str, i460Var.a);
        if (TextUtils.isEmpty(strY)) {
            return ((Long) i460Var.a(null)).longValue();
        }
        try {
            return ((Long) i460Var.a(Long.valueOf(Long.parseLong(strY)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) i460Var.a(null)).longValue();
        }
    }

    public final gq60 b2(String str, boolean z) {
        Object obj;
        cn1.u(str);
        Bundle bundleY1 = Y1();
        if (bundleY1 == null) {
            j().h.b("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleY1.get(str);
        }
        if (obj == null) {
            return gq60.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return gq60.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return gq60.DENIED;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return gq60.POLICY;
        }
        j().k.a(str, "Invalid manifest metadata for");
        return gq60.UNINITIALIZED;
    }

    public final String c2(String str, i460 i460Var) {
        return TextUtils.isEmpty(str) ? (String) i460Var.a(null) : (String) i460Var.a(this.f.y(str, i460Var.a));
    }

    public final Boolean d2(String str) {
        cn1.u(str);
        Bundle bundleY1 = Y1();
        if (bundleY1 == null) {
            j().h.b("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleY1.containsKey(str)) {
            return Boolean.valueOf(bundleY1.getBoolean(str));
        }
        return null;
    }

    public final boolean e2(String str, i460 i460Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) i460Var.a(null)).booleanValue();
        }
        String strY = this.f.y(str, i460Var.a);
        return TextUtils.isEmpty(strY) ? ((Boolean) i460Var.a(null)).booleanValue() : ((Boolean) i460Var.a(Boolean.valueOf("1".equals(strY)))).booleanValue();
    }

    public final boolean f2(String str) {
        return "1".equals(this.f.y(str, "measurement.event_sampling_enabled"));
    }

    public final boolean g2() {
        Boolean boolD2 = d2("google_analytics_automatic_screen_reporting_enabled");
        return boolD2 == null || boolD2.booleanValue();
    }

    public final boolean h2() {
        Boolean boolD2 = this.d;
        if (boolD2 == null) {
            boolD2 = d2("app_measurement_lite");
            this.d = boolD2;
            if (boolD2 == null) {
                boolD2 = Boolean.FALSE;
                this.d = boolD2;
            }
        }
        return boolD2.booleanValue() || !((ln60) this.c).f;
    }
}
