package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u42 {
    public int a;
    public long b;
    public Object c;
    public int d;

    public u42(jh60 jh60Var) {
        jh60Var.getClass();
    }

    public long a() {
        int i;
        long j = this.b;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        ucl uclVar = (ucl) this.c;
        long j2 = j * ((long) uclVar.g);
        int i2 = this.a;
        if (i2 != -1 && (i = this.d) != -1) {
            j2 -= (long) (i2 + i);
        }
        if (j2 <= 0) {
            return -9223372036854775807L;
        }
        return va20.V(uclVar.d, j2 - 1);
    }

    public u42(y5c y5cVar) {
        y5cVar.getClass();
    }
}
