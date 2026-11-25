package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gv30 implements s340 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public gv30(long j, long j2, long j3, long j4, long j5) {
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
        if (obj != null && gv30.class == obj.getClass()) {
            gv30 gv30Var = (gv30) obj;
            if (this.a == gv30Var.a && this.b == gv30Var.b && this.c == gv30Var.c && this.d == gv30Var.d && this.e == gv30Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) + 527;
        long j2 = this.e;
        long j3 = j2 ^ (j2 >>> 32);
        long j4 = this.d;
        long j5 = j4 ^ (j4 >>> 32);
        long j6 = this.c;
        long j7 = j6 ^ (j6 >>> 32);
        long j8 = this.b;
        return (((((((i * 31) + ((int) ((j8 >>> 32) ^ j8))) * 31) + ((int) j7)) * 31) + ((int) j5)) * 31) + ((int) j3);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // defpackage.s340
    public final /* synthetic */ void a(p18 p18Var) {
    }
}
