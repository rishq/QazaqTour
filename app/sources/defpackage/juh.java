package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class juh {
    public final int a;
    public final int b;
    public final boolean c;

    public juh(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof juh)) {
            return false;
        }
        juh juhVar = (juh) obj;
        return this.a == juhVar.a && this.b == juhVar.b && this.c == juhVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BidiRun(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", isRtl=");
        return fbu.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
