package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b81 extends yeq {
    public static final boolean e;
    public final ArrayList c;
    public final ko40 d;

    static {
        boolean z = false;
        if (ug5.o() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public b81() throws NoSuchMethodException {
        b2x b2xVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl");
            Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            b2xVar = new b2x(cls);
        } catch (Exception e2) {
            yeq.a.getClass();
            yeq.i(5, "unable to load android socket classes", e2);
            b2xVar = null;
        }
        ArrayList arrayListV = w52.v(new rrw[]{b2xVar, new it8(c91.f), new it8(v66.a), new it8(vi3.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListV) {
            if (((rrw) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new ko40(method3, method2, method, (byte) 10);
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
    public final wz00 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new a81(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        socket.connect(inetSocketAddress, i);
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
    public final Object g() {
        ko40 ko40Var = this.d;
        ko40Var.getClass();
        Method method = (Method) ko40Var.c;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = (Method) ko40Var.d;
                method2.getClass();
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.yeq
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.yeq
    public final void k(Object obj, String str) {
        ko40 ko40Var = this.d;
        ko40Var.getClass();
        if (obj != null) {
            try {
                Method method = (Method) ko40Var.e;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        yeq.j(this, str, 4);
    }
}
