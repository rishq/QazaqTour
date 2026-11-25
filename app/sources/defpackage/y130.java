package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y130 implements Comparable {
    public final int b;
    public final u130 c;

    public y130(int i, u130 u130Var) {
        this.b = i;
        this.c = u130Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((y130) obj).b);
    }
}
