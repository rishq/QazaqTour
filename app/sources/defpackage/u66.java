package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u66 implements ht8 {
    @Override // defpackage.ht8
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = t66.d;
        return r66.c() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.ht8
    public final rrw e(SSLSocket sSLSocket) {
        return new v66();
    }
}
