package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nm30 {
    public final n1s a;
    public final Map b;
    public final String c;

    public nm30(n1s n1sVar, Map map, String str) {
        map.getClass();
        str.getClass();
        this.a = n1sVar;
        this.b = map;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nm30) {
            nm30 nm30Var = (nm30) obj;
            if (this.a == nm30Var.a && Intrinsics.f(this.b, nm30Var.b) && Intrinsics.f(this.c, nm30Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + yjx.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SDKCallModel(call=");
        sb.append(this.a);
        sb.append(", headers=");
        sb.append(this.b);
        sb.append(", data=");
        return u.o(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
