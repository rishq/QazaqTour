package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wqv {
    public static final vqv Companion = new vqv();
    public static final xvh[] h = {null, null, myh.a(f2i.PUBLICATION, new kqv(8)), null, null, null, null};
    public final long a;
    public final String b;
    public final Map c;
    public final int d;
    public final String e;
    public final String f;
    public final grv g;

    public /* synthetic */ wqv(int i, long j, String str, Map map, int i2, String str2, String str3, grv grvVar) {
        if (123 != (i & 123)) {
            waj.j0(i, 123, uqv.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
        this.d = i2;
        this.e = str2;
        this.f = str3;
        this.g = grvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wqv)) {
            return false;
        }
        wqv wqvVar = (wqv) obj;
        return this.a == wqvVar.a && Intrinsics.f(this.b, wqvVar.b) && Intrinsics.f(this.c, wqvVar.c) && this.d == wqvVar.d && Intrinsics.f(this.e, wqvVar.e) && Intrinsics.f(this.f, wqvVar.f) && Intrinsics.f(this.g, wqvVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        Map map = this.c;
        return this.g.hashCode() + fbu.a(fbu.a(d6e.a(this.d, (iA + (map == null ? 0 : map.hashCode())) * 31, 31), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "SessionDataEvent(timestamp=", ", message=", this.b);
        sbS.append(", metadata=");
        sbS.append(this.c);
        sbS.append(", logLevel=");
        sbS.append(this.d);
        rr4.B(sbS, ", subsystem=", this.e, ", category=", this.f);
        sbS.append(", sourceInfo=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }

    public wqv(long j, String str, Map map, int i, String str2, String str3, grv grvVar) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = str;
        this.c = map;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.g = grvVar;
    }
}
