package defpackage;

import android.os.Build;
import android.util.Log;
import io.embrace.android.embracesdk.Embrace;
import io.embrace.android.embracesdk.Severity;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u7a implements tfj {
    public u7a() {
        String str = Build.ID;
        if (str == null || str.length() == 0) {
            return;
        }
        Embrace.INSTANCE.addUserSessionProperty("android_build_id", str, qkr.PERMANENT);
    }

    @Override // defpackage.tfj
    public final void a(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        nn3.Companion.getClass();
        if (mn3.a() == nn3.Prod) {
            return;
        }
        try {
            Embrace.INSTANCE.logMessage(str2, Severity.INFO, map);
        } catch (Exception e) {
            Log.e("EngagementService", "Embrace Logging Failure", e);
        }
    }

    @Override // defpackage.tfj
    public final void d(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
    }

    @Override // defpackage.tfj
    public final void e(String str, String str2, Throwable th, Map map, Set set) {
        coi.r(str, str2, map, set);
        try {
            nn3.Companion.getClass();
            nn3 nn3VarA = mn3.a();
            Map<String, ? extends Object> mapI = sjk.i(map, new Pair("build_info", "flavor: " + nn3VarA.getFlavorName() + ", bundle_id: " + nn3VarA.getBundleId() + ", build_type: release"));
            if (th != null) {
                Embrace.INSTANCE.logException(th, Severity.ERROR, mapI, str2);
            } else {
                Embrace.INSTANCE.logMessage(str2, Severity.ERROR, mapI);
            }
        } catch (Exception e) {
            Log.e("EngagementService", "Embrace Logging Failure", e);
        }
    }

    @Override // defpackage.tfj
    public final void f(String str, String str2, Throwable th, Map map, Set set) {
        coi.r(str, str2, map, set);
        try {
            Embrace.INSTANCE.logMessage(str2, Severity.WARNING, map);
        } catch (Exception e) {
            Log.e("EngagementService", "Embrace Logging Failure", e);
        }
    }

    @Override // defpackage.tfj
    public final void g(String str, String str2, Set set) {
        str.getClass();
        str2.getClass();
        set.getClass();
        try {
            Embrace.INSTANCE.addBreadcrumb(str2);
        } catch (Exception e) {
            Log.e("EngagementService", "Embrace Logging Failure", e);
        }
    }

    @Override // defpackage.tfj
    public final void l(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        try {
            Embrace.INSTANCE.logMessage(str2, Severity.INFO, map);
        } catch (Exception e) {
            Log.e("EngagementService", "Embrace Logging Failure", e);
        }
    }

    @Override // defpackage.tfj
    public final void m(qfj qfjVar, String str, String str2, Throwable th, Map map, Set set) {
        qfjVar.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        set.getClass();
        if (!set.isEmpty()) {
            Log.w("EngagementService", "Optional Loggers were sent to Embrace, these will be ignored.");
        }
        super.m(qfjVar, str, str2, th, map, set);
    }
}
