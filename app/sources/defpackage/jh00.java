package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jh00 implements xeh {
    public final id20 a;

    public jh00(id20 id20Var) {
        this.a = id20Var;
    }

    @Override // defpackage.xeh
    public final double[] a() {
        return this.a.c;
    }

    @Override // defpackage.xeh
    public final double b(int i) {
        return this.a.l(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jh00) && this.a.equals(((jh00) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TrailQueryPoint(position=" + this.a + ")";
    }
}
