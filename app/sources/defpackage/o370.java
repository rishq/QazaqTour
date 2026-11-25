package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o370 implements b670 {
    public final b670 a;
    public final ri40 b;

    public o370(b670 b670Var, ri40 ri40Var) {
        this.a = b670Var;
        this.b = ri40Var;
    }

    @Override // defpackage.b670
    public final int a(int i) {
        return this.a.a(i);
    }

    @Override // defpackage.b670
    public final int b(int i) {
        return this.a.b(i);
    }

    @Override // defpackage.b670
    public final r670 d() {
        return this.b.d[this.a.g()];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o370)) {
            return false;
        }
        o370 o370Var = (o370) obj;
        return this.a.equals(o370Var.a) && this.b.equals(o370Var.b);
    }

    @Override // defpackage.b670
    public final ri40 f() {
        return this.b;
    }

    @Override // defpackage.b670
    public final int g() {
        return this.a.g();
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + 527) * 31);
    }

    @Override // defpackage.b670
    public final int k() {
        return this.a.k();
    }

    @Override // defpackage.b670
    public final r670 v(int i) {
        return this.b.d[this.a.a(i)];
    }
}
