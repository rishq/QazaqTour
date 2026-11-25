package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k2p {
    public final u71 a;
    public final int b;
    public final int c;

    public k2p(u71 u71Var, int i, int i2) {
        this.a = u71Var;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k2p) {
            k2p k2pVar = (k2p) obj;
            if (this.a == k2pVar.a && this.b == k2pVar.b && this.c == k2pVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        return rr4.p(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
