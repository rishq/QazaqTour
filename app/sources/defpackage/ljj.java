package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ljj extends yij {
    public final long b;
    public boolean c;
    public long d;

    public ljj(long j, long j2) {
        this.b = j2;
        boolean z = j <= j2;
        this.c = z;
        this.d = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // defpackage.yij
    public final long nextLong() {
        long j = this.d;
        if (j != this.b) {
            this.d = 1 + j;
            return j;
        }
        if (this.c) {
            this.c = false;
            return j;
        }
        ea20.f();
        return 0L;
    }
}
