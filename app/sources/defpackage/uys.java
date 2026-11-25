package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uys implements vys {
    public final Map a;
    public final long b;
    public final long c;

    public uys(Map map, long j, long j2) {
        map.getClass();
        this.a = map;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uys)) {
            return false;
        }
        uys uysVar = (uys) obj;
        return Intrinsics.f(this.a, uysVar.a) && this.b == uysVar.b && this.c == uysVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(blob=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", fetchId=");
        return u.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
