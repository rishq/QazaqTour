package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ny30 implements Comparable {
    public final int b;
    public final jy30 c;

    public ny30(int i, jy30 jy30Var) {
        this.b = i;
        this.c = jy30Var;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.b, ((ny30) obj).b);
    }
}
