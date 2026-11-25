package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o3y {
    public final String a;
    public final int b;
    public final int c;

    public o3y(String str, int i, int i2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3y)) {
            return false;
        }
        o3y o3yVar = (o3y) obj;
        return Intrinsics.f(this.a, o3yVar.a) && this.b == o3yVar.b && this.c == o3yVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.a);
        sb.append(", generation=");
        sb.append(this.b);
        sb.append(", systemId=");
        return rr4.p(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
