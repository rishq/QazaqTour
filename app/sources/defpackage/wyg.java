package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wyg {
    public final int a;
    public final int b;
    public final wyh c;

    public wyg(int i, int i2, wyh wyhVar) {
        this.a = i;
        this.b = i2;
        this.c = wyhVar;
        if (i < 0) {
            jmg.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        jmg.a("size should be > 0");
    }
}
