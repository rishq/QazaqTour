package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m6e extends v6e implements m1d {
    public final c7e a;
    public final j8j b;
    public final double c;
    public final id20 d;
    public final id20 e;

    public m6e(c7e c7eVar, j8j j8jVar, double d, id20 id20Var, id20 id20Var2) {
        c7eVar.getClass();
        id20Var.getClass();
        this.a = c7eVar;
        this.b = j8jVar;
        this.c = d;
        this.d = id20Var;
        this.e = id20Var2;
    }

    @Override // defpackage.m1d
    public final j8j a() {
        return this.b;
    }

    @Override // defpackage.v6e, defpackage.m1d
    public final double b() {
        return this.c;
    }

    @Override // defpackage.v6e
    public final c7e c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6e)) {
            return false;
        }
        m6e m6eVar = (m6e) obj;
        return Intrinsics.f(this.a, m6eVar.a) && this.b.equals(m6eVar.b) && Double.compare(this.c, m6eVar.c) == 0 && Intrinsics.f(this.d, m6eVar.d) && this.e.equals(m6eVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + jg3.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "Accepted(inputLocation=" + this.a + ", filteredLocation=" + this.b + ", timestamp=" + this.c + ", cartesianPosition=" + this.d + ", residual=" + this.e + ")";
    }
}
