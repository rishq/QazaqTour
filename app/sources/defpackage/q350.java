package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q350 {
    public static void b(Context context) {
        boolean z;
        Object obj = mt60.b;
        if (((Boolean) zb40.a.e()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
                    synchronized (mt60.b) {
                        z = mt60.c;
                    }
                    if (z) {
                        return;
                    }
                    lpi lpiVarB1 = new jp40(context).B1();
                    zvz.V("Updating ad debug logging enablement.");
                    rp40.b(lpiVarB1, "AdDebugLogUpdater.updateEnablement");
                }
            } catch (Exception e) {
                zvz.X("Fail to determine debug setting.", e);
            }
        }
    }

    public int a(b560 b560Var) {
        int i;
        synchronized (b560Var) {
            i = b560Var.j - 1;
            b560Var.j = i;
        }
        return i;
    }

    public void c(b560 b560Var, Set set) {
        synchronized (b560Var) {
            try {
                if (b560Var.i == null) {
                    b560Var.i = set;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
