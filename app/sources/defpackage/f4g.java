package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f4g {
    public static final Map f = sjk.e(new Pair("Content-Type", "application/json; charset=utf-8"), new Pair("Accept", HttpHeaders.Values.APPLICATION_JSON));
    public final String a;
    public final e4g b;
    public final Map c;
    public final String d;
    public final boolean e;

    public f4g(String str, e4g e4gVar, Map map, String str2, boolean z, int i) {
        if ((i & 4) != 0) {
            map = aaa.b;
            map.getClass();
        }
        str2 = (i & 8) != 0 ? null : str2;
        z = (i & 16) != 0 ? false : z;
        e4gVar.getClass();
        this.a = str;
        this.b = e4gVar;
        this.c = map;
        this.d = str2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4g)) {
            return false;
        }
        f4g f4gVar = (f4g) obj;
        return this.a.equals(f4gVar.a) && this.b == f4gVar.b && this.c.equals(f4gVar.c) && Intrinsics.f(this.d, f4gVar.d) && this.e == f4gVar.e;
    }

    public final int hashCode() {
        int iA = yjx.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        return Integer.hashCode(Level.INFO_INT) + d6e.a(15000, jg3.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(url=");
        sb.append(this.a);
        sb.append(", method=");
        sb.append(this.b);
        sb.append(", headers=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", compressBody=");
        return u.m(", connectTimeoutMs=15000, readTimeoutMs=20000)", sb, this.e);
    }
}
