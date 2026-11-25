package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r3u implements fhm {
    public final long b;
    public final int c;

    public r3u(long j, int i) {
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3u)) {
            return false;
        }
        r3u r3uVar = (r3u) obj;
        return this.b == r3uVar.b && this.c == r3uVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.b, "PreviewSegmentSwitch(localMapId=", ", segmentIndex=", this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
