package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class the implements Comparable {
    public final short b;
    public final c730 c;
    public final boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public the(int i, c730 c730Var, boolean z) {
        this.b = i;
        this.c = c730Var;
        this.d = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b - ((the) obj).b;
    }
}
