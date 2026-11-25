package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qys {
    public final Map a;
    public final long b;

    public qys(LinkedHashMap linkedHashMap, long j) {
        this.a = linkedHashMap;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qys)) {
            return false;
        }
        qys qysVar = (qys) obj;
        return Intrinsics.f(this.a, qysVar.a) && this.b == qysVar.b;
    }

    public final int hashCode() {
        Map map = this.a;
        return Long.hashCode(this.b) + ((map == null ? 0 : map.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigData(config=");
        sb.append(this.a);
        sb.append(", timestamp=");
        return u.n(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
