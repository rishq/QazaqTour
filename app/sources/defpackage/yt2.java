package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yt2 {
    public static final yt2 b = new yt2(128);
    public final int a;

    public yt2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yt2) {
            return this.a == ((yt2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ Integer.MAX_VALUE;
    }

    public final String toString() {
        return d6e.q(new StringBuilder("LogLimits{maxNumberOfAttributes="), ", maxAttributeValueLength=2147483647}", this.a);
    }
}
