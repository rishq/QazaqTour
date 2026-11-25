package defpackage;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nb9 {
    public static final nb9 a = new nb9();
    public static final HashMap b = new HashMap();

    public static final void a(String str) {
        if (qp6.a.contains(nb9.class)) {
            return;
        }
        try {
            a.b(str);
        } catch (Throwable th) {
            qp6.a(nb9.class, th);
        }
    }

    public static final boolean c() {
        if (qp6.a.contains(nb9.class)) {
            return false;
        }
        try {
            avc avcVar = avc.a;
            xuc xucVarB = avc.b(y8c.b());
            return xucVarB != null && xucVarB.c.contains(anw.Enabled);
        } catch (Throwable th) {
            qp6.a(nb9.class, th);
            return false;
        }
    }

    public final void b(String str) {
        HashMap map = b;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) map.get(str);
            if (registrationListener != null) {
                Object systemService = y8c.a().getSystemService("servicediscovery");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
                }
                try {
                    ((NsdManager) systemService).unregisterService(registrationListener);
                } catch (IllegalArgumentException unused) {
                    y8c y8cVar = y8c.a;
                }
                map.remove(str);
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final boolean d(String str) {
        if (qp6.a.contains(this)) {
            return false;
        }
        try {
            HashMap map = b;
            if (map.containsKey(str)) {
                return true;
            }
            y8c y8cVar = y8c.a;
            String strReplace = "15.0.2".replace(CoreConstants.DOT, '|');
            strReplace.getClass();
            String str2 = "fbsdk_" + Intrinsics.j(strReplace, "android-") + '_' + ((Object) str);
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = y8c.a().getSystemService("servicediscovery");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
            }
            mb9 mb9Var = new mb9(str2, str);
            map.put(str, mb9Var);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, mb9Var);
            return true;
        } catch (Throwable th) {
            qp6.a(this, th);
            return false;
        }
    }
}
