package defpackage;

import androidx.preference.PreferenceFragmentCompat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vzq {
    public static void a(String str) {
        String strZ = s39.z("Settings_Action");
        HashMap map = new HashMap();
        String strK = fbu.k("action_type", map, str, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        r01.d(strK, map2);
        try {
            Map mapB = r01.b(map2);
            wk3 wk3Var = r01.e;
            if (wk3Var != null) {
                ((xk3) wk3Var).a(s39.z(strK), mapB);
            }
        } catch (Exception e) {
            y.b("AnalyticsUtil", "Error logging braze event", e);
        }
    }

    public abstract void b(PreferenceFragmentCompat preferenceFragmentCompat);

    public abstract void c(boolean z);
}
