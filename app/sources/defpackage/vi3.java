package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vi3 implements rrw {
    public static final ui3 a = new ui3();

    @Override // defpackage.rrw
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.rrw
    public final boolean b() {
        boolean z = ti3.d;
        return si3.I();
    }

    @Override // defpackage.rrw
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.rrw
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            yeq yeqVar = yeq.a;
            parameters.setApplicationProtocols((String[]) ug5.d(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
