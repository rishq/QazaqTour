package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d620 implements f620 {
    public final long a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final long g;
    public final boolean h;

    public d620(long j, String str, long j2, long j3, long j4, int i, long j5, boolean z) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = i;
        this.g = j5;
        this.h = z;
    }

    @Override // defpackage.f620
    public final String a() {
        return this.b;
    }

    @Override // defpackage.f620
    public final long b() {
        return this.c;
    }

    @Override // defpackage.f620
    public final long c() {
        return this.e;
    }

    @Override // defpackage.f620
    public final Boolean d() {
        return Boolean.valueOf(this.h);
    }

    @Override // defpackage.f620
    public final int e() {
        return this.f;
    }

    @Override // defpackage.f620
    public final f620 f(int i) {
        return new d620(this.a, this.b, this.c, this.d, this.e, i, this.g, this.h);
    }

    @Override // defpackage.f620
    public final long g() {
        return this.a;
    }

    @Override // defpackage.f620
    public final /* bridge */ bqj getAttributes() {
        return x9j.B(this);
    }

    @Override // defpackage.f620
    public final /* bridge */ boolean h(cr4 cr4Var) {
        return x9j.T(this, cr4Var);
    }

    @Override // defpackage.f620
    public final long i() {
        return this.d;
    }

    @Override // defpackage.f620
    public final /* bridge */ boolean j(cr4 cr4Var) {
        return x9j.V(this, cr4Var);
    }

    @Override // defpackage.f620
    public final long k() {
        return this.g;
    }
}
