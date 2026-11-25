package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k570 implements Comparable {
    public final boolean b;
    public final boolean c;

    public k570(r670 r670Var, int i) {
        this.b = 1 == (r670Var.e & 1);
        this.c = v060.b(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        k570 k570Var = (k570) obj;
        return h160.a.d(this.c, k570Var.c).d(this.b, k570Var.b).a();
    }
}
