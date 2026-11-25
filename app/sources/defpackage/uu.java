package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uu {
    public final mk9 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final yc4 e;
    public final fn2 f;
    public final Proxy g;
    public final ProxySelector h;
    public final n5g i;
    public final List j;
    public final List k;

    public uu(String str, int i, mk9 mk9Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, yc4 yc4Var, fn2 fn2Var, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        mk9Var.getClass();
        socketFactory.getClass();
        fn2Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = mk9Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = yc4Var;
        this.f = fn2Var;
        this.g = proxy;
        this.h = proxySelector;
        m5g m5gVar = new m5g();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            m5gVar.d = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                k530.l("unexpected scheme: ".concat(str2));
                throw null;
            }
            m5gVar.d = "https";
        }
        String strI0 = uq50.i0(pk5.I(0, 0, 7, str));
        if (strI0 == null) {
            k530.l("unexpected host: ".concat(str));
            throw null;
        }
        m5gVar.g = strI0;
        if (1 > i || i >= 65536) {
            wg3.l(fbu.f(i, "unexpected port: "));
            throw null;
        }
        m5gVar.b = i;
        this.i = m5gVar.c();
        this.j = ua20.x(list);
        this.k = ua20.x(list2);
    }

    public final boolean a(uu uuVar) {
        return Intrinsics.f(this.a, uuVar.a) && Intrinsics.f(this.f, uuVar.f) && Intrinsics.f(this.j, uuVar.j) && Intrinsics.f(this.k, uuVar.k) && Intrinsics.f(this.h, uuVar.h) && Intrinsics.f(this.g, uuVar.g) && Intrinsics.f(this.c, uuVar.c) && Intrinsics.f(this.d, uuVar.d) && Intrinsics.f(this.e, uuVar.e) && this.i.e == uuVar.i.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uu)) {
            return false;
        }
        uu uuVar = (uu) obj;
        return this.i.equals(uuVar.i) && a(uuVar);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.h.hashCode() + fbu.b(fbu.b((this.f.hashCode() + ((this.a.hashCode() + fbu.a(527, 31, this.i.i)) * 31)) * 31, 31, this.j), 31, this.k)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        n5g n5gVar = this.i;
        sb.append(n5gVar.d);
        sb.append(CoreConstants.COLON_CHAR);
        sb.append(n5gVar.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.h;
        }
        return u.o(sb, str, CoreConstants.CURLY_RIGHT);
    }
}
