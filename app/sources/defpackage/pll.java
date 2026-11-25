package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class pll {
    public static final oll Companion = new oll();
    public static final xvh[] g = {null, null, null, null, null, myh.a(f2i.PUBLICATION, new guk(HttpConstants.CR))};
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public Map f;

    public /* synthetic */ pll(int i, String str, String str2, String str3, long j, String str4, Map map) {
        if (57 != (i & 57)) {
            waj.j0(i, 57, nll.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        this.d = j;
        this.e = str4;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pll)) {
            return false;
        }
        pll pllVar = (pll) obj;
        return Intrinsics.f(this.a, pllVar.a) && Intrinsics.f(this.b, pllVar.b) && Intrinsics.f(this.c, pllVar.c) && this.d == pllVar.d && Intrinsics.f(this.e, pllVar.e) && Intrinsics.f(this.f, pllVar.f);
    }

    public final int hashCode() {
        int iB = u.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        Map map = this.f;
        StringBuilder sbW = rr4.w("NativeCrashData(nativeCrashId=", this.a, ", sessionPartId=", this.b, ", userSessionId=");
        sh5.t(this.d, this.c, ", timestamp=", sbW);
        sbW.append(", crash=");
        sbW.append(this.e);
        sbW.append(", symbols=");
        sbW.append(map);
        sbW.append(")");
        return sbW.toString();
    }
}
