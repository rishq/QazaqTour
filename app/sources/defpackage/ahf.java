package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ahf {
    public long a;
    public boolean b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public long j;
    public long k;
    public boolean l;
    public final Object m;

    public void a(int i) {
        long j = this.k;
        if (j != -9223372036854775807L) {
            long j2 = this.a;
            long j3 = this.j;
            if (j2 == j3) {
                return;
            }
            int i2 = (int) (j2 - j3);
            ((jbz) this.m).a(j, this.l ? 1 : 0, i2, i, null);
        }
    }

    public void b(int i) {
        long j = this.k;
        if (j == -9223372036854775807L) {
            return;
        }
        boolean z = this.l;
        long j2 = this.a - this.j;
        ((xs30) this.m).c(j, z ? 1 : 0, (int) j2, i, null);
    }
}
