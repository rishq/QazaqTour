package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fb3 implements vav {
    public final hb3 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public fb3(hb3 hb3Var, long j, long j2, long j3, long j4, long j5) {
        this.a = hb3Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        xav xavVar = new xav(j, gb3.a(this.a.a(j), 0L, this.c, this.d, this.e, this.f));
        return new uav(xavVar, xavVar);
    }

    @Override // defpackage.vav
    public final boolean d() {
        return true;
    }

    @Override // defpackage.vav
    public final long g() {
        return this.b;
    }
}
