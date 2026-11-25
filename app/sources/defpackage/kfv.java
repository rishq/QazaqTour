package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kfv {
    public final fat a;
    public final int b;
    public final long c;

    public kfv(fat fatVar, int i, long j) {
        this.a = fatVar;
        this.b = i;
        this.c = j;
    }

    public final int a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kfv)) {
            return false;
        }
        kfv kfvVar = (kfv) obj;
        return this.a == kfvVar.a && this.b == kfvVar.b && this.c == kfvVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", selectableId=");
        return u.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
