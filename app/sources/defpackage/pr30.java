package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pr30 implements rs30 {
    public final qr30 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public pr30(qr30 qr30Var, long j, long j2, long j3, long j4, long j5) {
        this.a = qr30Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.b;
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return true;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        ss30 ss30Var = new ss30(j, gb3.b(this.a.j(j), 0L, this.c, this.d, this.e, this.f));
        return new qs30(ss30Var, ss30Var);
    }
}
