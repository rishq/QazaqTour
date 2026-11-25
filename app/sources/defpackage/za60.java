package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class za60 {
    public static final za60 b = new za60();
    public final HashMap a = new HashMap();

    public final synchronized void a(z760 z760Var, Class cls) {
        try {
            z760 z760Var2 = (z760) this.a.get(cls);
            if (z760Var2 != null && !z760Var2.equals(z760Var)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.a.put(cls, z760Var);
        } catch (Throwable th) {
            throw th;
        }
    }
}
