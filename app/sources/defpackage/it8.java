package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class it8 implements rrw {
    public final ht8 a;
    public rrw b;

    public it8(ht8 ht8Var) {
        this.a = ht8Var;
    }

    @Override // defpackage.rrw
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    @Override // defpackage.rrw
    public final boolean b() {
        return true;
    }

    @Override // defpackage.rrw
    public final String c(SSLSocket sSLSocket) {
        rrw rrwVarE = e(sSLSocket);
        if (rrwVarE != null) {
            return rrwVarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.rrw
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        rrw rrwVarE = e(sSLSocket);
        if (rrwVarE != null) {
            rrwVarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized rrw e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.e(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
