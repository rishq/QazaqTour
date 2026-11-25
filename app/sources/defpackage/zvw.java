package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zvw extends hug {
    public int b;
    public final /* synthetic */ yvw c;

    public zvw(yvw yvwVar) {
        this.c = yvwVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.c.d();
    }

    @Override // defpackage.hug
    public final int nextInt() {
        int i = this.b;
        this.b = i + 1;
        return this.c.b(i);
    }
}
