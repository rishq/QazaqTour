package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wu2 {
    public static final wu2 d = new wu2(128, 128, 128);
    public final int a;
    public final int b;
    public final int c;

    public wu2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wu2)) {
            return false;
        }
        wu2 wu2Var = (wu2) obj;
        return this.a == wu2Var.a && this.b == wu2Var.b && this.c == wu2Var.c;
    }

    public final int hashCode() {
        return ((((((this.c ^ ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003)) * 1000003) ^ 128) * 1000003) ^ 128) * 1000003) ^ Integer.MAX_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanLimitsValue{maxNumberOfAttributes=");
        sb.append(this.a);
        sb.append(", maxNumberOfEvents=");
        sb.append(this.b);
        sb.append(", maxNumberOfLinks=");
        return d6e.q(sb, ", maxNumberOfAttributesPerEvent=128, maxNumberOfAttributesPerLink=128, maxAttributeValueLength=2147483647}", this.c);
    }
}
