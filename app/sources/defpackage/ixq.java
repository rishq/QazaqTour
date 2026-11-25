package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ixq {
    public final boolean a;
    public final List b;

    static {
        new ixq(false);
    }

    public ixq(boolean z) {
        y9a y9aVar = y9a.b;
        y9aVar.getClass();
        this.a = z;
        this.b = y9aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ixq)) {
            return false;
        }
        ixq ixqVar = (ixq) obj;
        return this.a == ixqVar.a && this.b.equals(ixqVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreReleaseInfo(isInvisible=");
        sb.append(this.a);
        sb.append(", poisoningFeatures=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.b, sb);
    }
}
