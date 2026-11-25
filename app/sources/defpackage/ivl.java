package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ivl extends jvl {
    public final vul a;
    public final int b;

    public ivl(vul vulVar, int i) {
        vulVar.getClass();
        this.a = vulVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ivl.class != obj.getClass()) {
            return false;
        }
        ivl ivlVar = (ivl) obj;
        return this.b == ivlVar.b && Intrinsics.f(this.a, ivlVar.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InProgress(latestEvent=");
        sb.append(this.a);
        sb.append(", direction=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
