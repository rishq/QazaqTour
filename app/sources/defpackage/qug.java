package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qug {
    public static final qug e = new qug(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public qug(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a() {
        return this.d;
    }

    public final int b() {
        return this.d - this.b;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qug)) {
            return false;
        }
        qug qugVar = (qug) obj;
        return this.a == qugVar.a && this.b == qugVar.b && this.c == qugVar.c && this.d == qugVar.d;
    }

    public final long f() {
        return (((long) this.a) << 32) | (((long) this.b) & 4294967295L);
    }

    public final int g() {
        return this.c - this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return rr4.p(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
