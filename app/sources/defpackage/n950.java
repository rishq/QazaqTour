package defpackage;

import com.google.android.gms.internal.ads.zzbqr;
import com.google.android.gms.internal.ads.zzfaw;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n950 {
    public final HashMap a = new HashMap();

    public final synchronized m950 a(String str) {
        return (m950) this.a.get(str);
    }

    public final synchronized void b(String str, oq50 oq50Var) {
        zzbqr zzbqrVarM;
        if (this.a.containsKey(str)) {
            return;
        }
        zzbqr zzbqrVarO = null;
        if (oq50Var == null) {
            zzbqrVarM = null;
        } else {
            try {
                zzbqrVarM = oq50Var.a.m();
            } catch (Throwable th) {
                try {
                    throw new zzfaw(th);
                } catch (zzfaw unused) {
                }
            }
        }
        if (oq50Var != null) {
            try {
                zzbqrVarO = oq50Var.a.o();
            } catch (Throwable th2) {
                try {
                    throw new zzfaw(th2);
                } catch (zzfaw unused2) {
                }
            }
        }
        boolean z = true;
        if (((Boolean) qb40.d.c.a(xa40.Z8)).booleanValue()) {
            if (oq50Var == null) {
                z = false;
            } else {
                try {
                    oq50Var.a();
                } catch (zzfaw unused3) {
                    z = false;
                }
            }
        }
        this.a.put(str, new m950(str, zzbqrVarM, zzbqrVarO, z));
    }
}
