package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class oig implements f8j {
    public static final nig Companion = new nig();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new a7f(29))};
    public final int a;
    public final f8j b;

    public /* synthetic */ oig(int i, int i2, f8j f8jVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, mig.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = f8jVar;
    }

    @Override // defpackage.f8j
    public final double a() {
        return this.b.a();
    }

    @Override // defpackage.f8j
    public final id20 c() {
        return this.b.c();
    }

    @Override // defpackage.f8j
    public final double d() {
        return this.b.d();
    }

    @Override // defpackage.f8j
    public final j8j e() {
        return this.b.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oig)) {
            return false;
        }
        oig oigVar = (oig) obj;
        f8j f8jVar = oigVar.b;
        if (oigVar.a == this.a) {
            double dA = f8jVar.a();
            f8j f8jVar2 = this.b;
            if (dA == f8jVar2.a() && f8jVar.d() == f8jVar2.d() && f8jVar.f() == f8jVar2.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f8j
    public final double f() {
        return this.b.f();
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.a);
        f8j f8jVar = this.b;
        return b0f.v(numValueOf, Double.valueOf(f8jVar.a()), Double.valueOf(f8jVar.d()), Double.valueOf(f8jVar.f()));
    }

    public final String toString() {
        return "IndexedLocation(index=" + this.a + ", location=" + this.b + ")";
    }

    public oig(int i, f8j f8jVar) {
        f8jVar.getClass();
        this.a = i;
        this.b = f8jVar;
    }

    public oig(double d, double d2, double d3, int i) {
        this(i, new j8j(d, d2, d3));
    }
}
