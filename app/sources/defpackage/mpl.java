package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mpl implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ ppl c;

    public mpl(ppl pplVar, int i) {
        this.c = pplVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.g(this.b);
    }
}
