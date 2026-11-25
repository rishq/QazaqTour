package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nbl implements e2l {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public nbl(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nbl.class == obj.getClass()) {
            nbl nblVar = (nbl) obj;
            if (this.a == nblVar.a && this.b == nblVar.b && this.c == nblVar.c && this.d == nblVar.d && this.e == nblVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return lwi.a0(this.e) + ((lwi.a0(this.d) + ((lwi.a0(this.c) + ((lwi.a0(this.b) + ((lwi.a0(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}
