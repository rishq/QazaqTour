package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g21 extends yeq {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = ug5.o() && Build.VERSION.SDK_INT >= 29;
    }

    public g21() {
        ArrayList arrayListV = w52.v(new rrw[]{(!ug5.o() || Build.VERSION.SDK_INT < 29) ? null : new h21(), new it8(c91.f), new it8(v66.a), new it8(vi3.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListV) {
            if (((rrw) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.yeq
    public final wc4 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        f31 f31Var = x509TrustManagerExtensions != null ? new f31(x509TrustManager, x509TrustManagerExtensions) : null;
        return f31Var != null ? f31Var : new u73(c(x509TrustManager));
    }

    @Override // defpackage.yeq
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        list.getClass();
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((rrw) next).a(sSLSocket));
        rrw rrwVar = (rrw) next;
        if (rrwVar != null) {
            rrwVar.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.yeq
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((rrw) next).a(sSLSocket));
        rrw rrwVar = (rrw) next;
        if (rrwVar != null) {
            return rrwVar.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.yeq
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
