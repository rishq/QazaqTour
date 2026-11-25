package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qnd {
    public static final pnd Companion = new pnd();
    public final long a;
    public final int b;

    public /* synthetic */ qnd(int i, int i2, long j) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, ond.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qnd)) {
            return false;
        }
        qnd qndVar = (qnd) obj;
        return this.a == qndVar.a && this.b == qndVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "FocusedSegment(localMapId=", ", segmentIndex=", this.b);
        sbN.append(")");
        return sbN.toString();
    }

    public qnd(long j, int i) {
        this.a = j;
        this.b = i;
    }
}
