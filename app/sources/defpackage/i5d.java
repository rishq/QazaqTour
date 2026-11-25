package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i5d {
    public boolean c;
    public int e;
    public long h;
    public final g5d i;
    public h5d a = new h5d((byte) 0);
    public h5d b = new h5d((byte) 0);
    public long d = -9223372036854775807L;
    public float f = -1.0f;
    public float g = -1.0f;

    public i5d(g5d g5dVar) {
        this.i = g5dVar;
    }

    public final long a() {
        if (!this.a.a()) {
            return -9223372036854775807L;
        }
        h5d h5dVar = this.a;
        long j = h5dVar.e;
        if (j == 0) {
            return 0L;
        }
        return h5dVar.f / j;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public final void b(long j) {
        if (j == this.d) {
            return;
        }
        this.h++;
        this.a.b(j);
        if (this.a.a()) {
            this.c = false;
        } else if (this.d != -9223372036854775807L) {
            if (this.c) {
                h5d h5dVar = this.b;
                long j2 = h5dVar.d;
                if (j2 == 0 ? false : h5dVar.g[(int) ((j2 - 1) % 15)]) {
                    this.b.c();
                    this.b.b(this.d);
                }
            } else {
                this.b.c();
                this.b.b(this.d);
            }
            this.c = true;
            this.b.b(j);
        }
        if (this.c && this.b.a()) {
            h5d h5dVar2 = this.a;
            this.a = this.b;
            this.b = h5dVar2;
            this.c = false;
        }
        this.d = j;
        this.e = this.a.a() ? 0 : this.e + 1;
        c();
    }

    public final void c() {
        float f;
        boolean zA = this.a.a();
        if (zA) {
            h5d h5dVar = this.a;
            long j = h5dVar.e;
            f = (float) (1.0E9d / (j != 0 ? h5dVar.f / j : 0L));
        } else {
            f = this.f;
        }
        float f2 = this.g;
        if (f == f2) {
            return;
        }
        if (f != -1.0f && f2 != -1.0f) {
            if (Math.abs(f - f2) < ((!zA || this.a.f < 5000000000L) ? 1.0f : 0.1f)) {
                return;
            }
        } else if (f == -1.0f && this.e < 30) {
            return;
        }
        this.g = f;
        this.i.a(f);
    }
}
