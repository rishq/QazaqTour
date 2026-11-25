package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cjh {
    public final String a;
    public final Map b;

    public cjh(String str, Map map) {
        str.getClass();
        map.getClass();
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cjh)) {
            return false;
        }
        cjh cjhVar = (cjh) obj;
        return Intrinsics.f(this.a, cjhVar.a) && Intrinsics.f(this.b, cjhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "@" + this.a + CoreConstants.LEFT_PARENTHESIS_CHAR + CollectionsKt.b0(ujk.o(this.b), null, null, null, x4h.p, 31) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
