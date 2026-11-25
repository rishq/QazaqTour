package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jc9 {
    public final Map a;
    public final Map b;
    public final Map c;
    public final List d;

    public jc9(Map map, Map map2, Map map3, List list) {
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc9)) {
            return false;
        }
        jc9 jc9Var = (jc9) obj;
        return Intrinsics.f(this.a, jc9Var.a) && Intrinsics.f(this.b, jc9Var.b) && Intrinsics.f(this.c, jc9Var.c) && Intrinsics.f(this.d, jc9Var.d);
    }

    public final int hashCode() {
        Map map = this.a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.b;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.c;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        List list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticsSnapshot(tags=");
        sb.append(this.a);
        sb.append(", counters=");
        sb.append(this.b);
        sb.append(", histograms=");
        sb.append(this.c);
        sb.append(", events=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.d, sb);
    }
}
