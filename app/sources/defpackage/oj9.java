package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oj9 implements m64 {
    public final ij9 b;

    public oj9(ij9 ij9Var) {
        this.b = ij9Var;
    }

    @Override // defpackage.m64
    public final void a(Throwable th) {
        this.b.dispose();
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.b + ']';
    }
}
