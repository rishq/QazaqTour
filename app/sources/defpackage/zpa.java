package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zpa {
    public final long a;
    public final long b;
    public final String c;
    public final long d;
    public final String e;
    public final Map f;
    public final int g;
    public final String h;
    public final String i;
    public final pe8 j;

    public zpa(long j, long j2, String str, long j3, String str2, Map map, int i, String str3, String str4, pe8 pe8Var) {
        d6e.y(str2, str3, str4);
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = j3;
        this.e = str2;
        this.f = map;
        this.g = i;
        this.h = str3;
        this.i = str4;
        this.j = pe8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zpa)) {
            return false;
        }
        zpa zpaVar = (zpa) obj;
        return this.a == zpaVar.a && this.b == zpaVar.b && Intrinsics.f(this.c, zpaVar.c) && this.d == zpaVar.d && Intrinsics.f(this.e, zpaVar.e) && Intrinsics.f(this.f, zpaVar.f) && this.g == zpaVar.g && Intrinsics.f(this.h, zpaVar.h) && Intrinsics.f(this.i, zpaVar.i) && this.j.equals(zpaVar.j);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iA = fbu.a(u.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e);
        Map map = this.f;
        return this.j.hashCode() + fbu.a(fbu.a(d6e.a(this.g, (iA + (map != null ? map.hashCode() : 0)) * 31, 31), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityLogEvent(_rowId=", ", sessionId=");
        jg3.j(this.b, ", spanId=", this.c, sbP);
        u.B(this.d, ", timestamp=", ", message=", sbP);
        sbP.append(this.e);
        sbP.append(", metadata=");
        sbP.append(this.f);
        sbP.append(", logLevel=");
        jwo.n(this.g, ", subsystem=", this.h, ", category=", sbP);
        sbP.append(this.i);
        sbP.append(", sourceInfo=");
        sbP.append(this.j);
        sbP.append(")");
        return sbP.toString();
    }
}
