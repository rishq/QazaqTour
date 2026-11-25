package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jcn {
    public static final i9n c = new i9n((byte) 7);
    public final long a;
    public final int b;

    public jcn(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jcn)) {
            return false;
        }
        jcn jcnVar = (jcn) obj;
        return this.a == jcnVar.a && this.b == jcnVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "NotificationSpacerModel(id=", ", dimenId=", this.b);
        sbN.append(")");
        return sbN.toString();
    }
}
