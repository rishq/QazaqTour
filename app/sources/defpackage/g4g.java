package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g4g {
    public final int a;
    public final String b;
    public final Map c;
    public final String d;

    public g4g(Map map, int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = map;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4g)) {
            return false;
        }
        g4g g4gVar = (g4g) obj;
        return this.a == g4gVar.a && Intrinsics.f(this.b, g4gVar.b) && this.c.equals(g4gVar.c) && Intrinsics.f(this.d, g4gVar.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iA = yjx.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Response(statusCode=");
        sb.append(this.a);
        sb.append(", body=");
        sb.append(this.b);
        sb.append(", headers=");
        sb.append(this.c);
        sb.append(", statusMessage=");
        return u.o(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
