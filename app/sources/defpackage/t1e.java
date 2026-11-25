package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t1e {
    public final float a;
    public final float b;
    public final long c;

    public t1e(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1e)) {
            return false;
        }
        t1e t1eVar = (t1e) obj;
        return Float.compare(this.a, t1eVar.a) == 0 && Float.compare(this.b, t1eVar.b) == 0 && this.c == t1eVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + h18.b(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClickInfo(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return u.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
